# 组织树 + 用户节点 — Jimmer 实现方案

## 需求分析

需要返回一个 **组织树**，每个组织节点下挂载属于该组织的 **用户列表**。

期望的数据结构大致如下：

```json
[
  {
    "id": 1,
    "name": "总公司",
    "type": "COMPANY",
    "status": "ENABLED",
    "children": [
      {
        "id": 2,
        "name": "技术部",
        "type": "DEPARTMENT",
        "status": "ENABLED",
        "users": [
          { "id": 101, "nickname": "张三", "account": "zhangsan" },
          { "id": 102, "nickname": "李四", "account": "lisi" }
        ],
        "children": []
      }
    ],
    "users": [
      { "id": 100, "nickname": "总经理", "account": "boss" }
    ]
  }
]
```

---

## 现有实体关系

当前项目中：

- `Organization` 有 `parent` (`@ManyToOne`) → 自引用实现父子关系
- `User` 有 `organization` (`@ManyToOne`) → 用户归属组织
- 但 `Organization` **缺少** `children` 和 `users` 的反向关联

---

## 实现方案

### 第一步：补全实体的反向关联

需要在 [Organization.java](file:///Users/songpeng/project/surge-server/modules/system/src/main/java/com/surge/server/modules/system/entity/Organization.java) 中添加两个反向属性：

```diff
 @Entity
 @Table(name = "sys_organization")
 public interface Organization extends BaseEntity {
     // ... 现有属性 ...

     /**
      * 父组织
      */
     @ManyToOne
     @Nullable
     Organization parent();

+    /**
+     * 子组织列表
+     */
+    @OneToMany(mappedBy = "parent")
+    List<Organization> children();
+
+    /**
+     * 组织下的用户列表
+     */
+    @OneToMany(mappedBy = "organization")
+    List<User> users();
 }
```

> [!IMPORTANT]
> `@OneToMany(mappedBy = "parent")` 是 `parent()` 的镜像，Jimmer 会自动关联。
> `@OneToMany(mappedBy = "organization")` 是 `User.organization()` 的镜像。

### 第二步：定义 DTO 视图

在 [Organization.dto](file:///Users/songpeng/project/surge-server/modules/system/src/main/dto/Organization.dto) 中新增树视图：

```dto
// 组织树 + 用户视图
OrganizationTreeView {
    #allScalars

    // 递归获取子组织（Jimmer 会自动处理递归）
    children* {
        #allScalars
        users {
            id
            account
            nickname
            avatar
            status
        }
    }

    // 当前节点的用户
    users {
        id
        account
        nickname
        avatar
        status
    }
}
```

> [!TIP]
> **关键语法**：`children*` 中的 `*` 是 Jimmer DTO 语言的**递归语法**。
> 它表示 `children` 会递归展开，每一层子节点的结构与 `*` 所在的上下文块完全一致。
> 这意味着每层子节点都会自动带上 `users`、`#allScalars` 和嵌套的 `children`。

### 第三步：Service 层实现

只需查询顶层节点（`parentId IS NULL`），Jimmer 会根据 DTO Fetcher 自动递归加载：

```java
// OrganizationService.java - 新增方法
List<OrganizationTreeView> getOrganizationTree();
```

```java
// OrganizationServiceImpl.java - 实现
@Override
public List<OrganizationTreeView> getOrganizationTree() {
    OrganizationTable table = Tables.ORGANIZATION_TABLE;
    return sql.createQuery(table)
            .where(table.parentId().isNull())    // 只查顶层节点
            .orderBy(table.id().asc())
            .select(table.fetch(OrganizationTreeView.class))  // Jimmer 自动递归
            .execute();
}
```

> [!NOTE]
> Jimmer 在检测到 DTO 中有递归 `children*` 时，会自动生成递归查询。
> 你**不需要手动写递归 SQL** 或在 Java 里手动组装树。

### 第四步：Controller 层

```java
// OrganizationController.java - 新增接口
/**
 * 获取组织树（含每个节点的用户）
 */
@GetMapping("/tree")
public R<List<OrganizationTreeView>> getOrganizationTree() {
    return R.success(organizationService.getOrganizationTree());
}
```

---

## 方案对比

| 方案 | 思路 | 优劣 |
|------|------|------|
| ✅ **方案一：DTO 递归 `children*`**（推荐） | 在 `.dto` 文件中使用 `children*` 递归语法 | 最简洁，Jimmer 原生支持，自动递归 |
| 方案二：Fetcher 手动构建 | 使用 `Fetchers.ORGANIZATION_FETCHER.allScalars().children(...)` 手动构建 | 灵活但代码量大 |
| 方案三：查全量后 Java 组装 | 一次查出所有组织和用户，Java 内存中组装树 | 性能可控但需手写组装逻辑 |

**推荐方案一**，因为它完全利用了 Jimmer 的 DTO 递归能力，代码极少。

---

## 完整变更清单

需要修改的文件：

| 文件 | 操作 |
|------|------|
| [Organization.java](file:///Users/songpeng/project/surge-server/modules/system/src/main/java/com/surge/server/modules/system/entity/Organization.java) | 添加 `children()` 和 `users()` 反向关联 |
| [Organization.dto](file:///Users/songpeng/project/surge-server/modules/system/src/main/dto/Organization.dto) | 新增 `OrganizationTreeView` |
| [OrganizationService.java](file:///Users/songpeng/project/surge-server/modules/system/src/main/java/com/surge/server/modules/system/service/organization/OrganizationService.java) | 新增 `getOrganizationTree()` 方法 |
| [OrganizationServiceImpl.java](file:///Users/songpeng/project/surge-server/modules/system/src/main/java/com/surge/server/modules/system/service/organization/OrganizationServiceImpl.java) | 实现树查询逻辑 |
| [OrganizationController.java](file:///Users/songpeng/project/surge-server/modules/system/src/main/java/com/surge/server/modules/system/controller/OrganizationController.java) | 新增 `/tree` 接口 |

---

> [!CAUTION]
> 如果组织层级很深或者用户数量很大，递归加载可能会导致 N+1 查询问题。Jimmer 默认使用 **batch 加载** 来缓解这个问题，可以在 `application.yaml` 中配置 `jimmer.default-batch-size` 来优化。
