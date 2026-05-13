# 模块规范

本文档用于约束当前项目的模块边界、包结构、命名方式和跨模块依赖规则。

## 1. 模块划分原则

- 当前项目先不拆 `api/server` 子模块。
- 一个业务模块就是一个完整模块，包含 controller、service、repository、model、translator 等内容。
- 如果模块 A 需要模块 B 的能力，可以直接在 Maven 中依赖模块 B。
- 直接依赖模块不代表可以随意使用它的所有代码，跨模块只能使用对方约定好的公共语义。

## 2. 跨模块依赖规则

允许跨模块使用的内容：

- `enums`
- 手写接口模型：`model.dto`、`model.vo`
- Jimmer 生成的对外 DTO / View
- 少量稳定的 service 接口

禁止或不建议跨模块直接使用的内容：

- `controller`
- `repository`
- `translator`
- service 实现类
- 缓存常量
- 仅服务端内部使用的实现细节

如果跨模块只需要少量字段，不要直接依赖完整实体，优先新增一个专用 View。例如：认证登录使用 `UserAuthView`，而不是直接依赖完整 `User` 实体。

## 3. 包结构规范

### 3.1 Jimmer 模型

- `model.entity`：Jimmer 实体
- `src/main/dto/*.dto`：Jimmer DTO 定义文件
- `com.surge.server.modules.xxx.dto`：Jimmer 生成出来的 DTO / View / Spec

说明：

- 只要模型能稳定从实体派生，优先放到 Jimmer `.dto` 中生成。
- 不要手写和实体结构高度重复的 DTO。

### 3.2 手写接口模型

- `model.dto`：手写请求 DTO
- `model.vo`：手写响应 VO

适用场景：

- 不对应数据库实体
- 不需要 `toEntity()` / `toEntityById()`
- 纯接口入参或出参模型

例如：

- `AccountLoginDto` 应保留为手写 DTO，放在 `auth/model/dto`
- `UpdatePasswordDto` 这种手写接口模型也放在 `model/dto`

### 3.3 其他包

- `controller`：仅负责路由和参数接收，不承担业务判断
- `service`：放 service 接口和实现
- `repository`：数据访问
- `translator`：异常翻译、转换器
- `constant`：仅模块内部使用的常量
- `enums`：模块级错误码和业务枚举

## 4. Controller 规范

- 创建：`POST /`
- 更新：`PUT /{id}`
- 删除：`DELETE /{id}`
- 查询详情：`GET /{id}`

约束：

- 更新接口的资源 id 一律走路径参数，不放在 body 中
- request body 只放可编辑字段
- controller 不做 `null` 判空业务逻辑，业务异常由 service 负责

## 5. Repository 规范

- `find...`：允许返回 `null`
- `validate...Exists(...)`：只返回 `boolean`
- repository 不抛业务异常

示例：

- `findById(...)`
- `findByAccount(...)`
- `validateUserExists(...)`

## 6. Service 规范

### 6.1 命名语义

- `getDetailById(...)`：查不到要抛具体业务异常
- `find...`：允许返回 `null`
- `ensure...Exist(...)`：只做存在性校验，失败抛具体业务异常

### 6.2 查询规则

- 详情查询：`find + 判空 + 抛业务码`
- 返回集合的查询：允许返回空列表，不额外做存在性校验

### 6.3 写操作规则

- 如果后续逻辑不需要实体数据：先 `ensure...Exist(...)` 再执行写操作
- 如果后续逻辑需要实体数据：直接查询一次并判空，不要先 `ensure` 再 `find`

避免：

- 同一个方法里先 `ensure...Exist(...)` 再 `findById(...)` 做重复查询

## 7. 错误码规范

- `CommonCode`：只放通用框架级错误
- `AuthCode`：只放认证域错误
- `SystemCode`：只放系统域错误

规则：

- 具体业务模块只使用自己的错误码，不反向依赖别的业务模块错误码
- 优先使用明确业务语义的错误码，例如：
  - `USER_NOT_FOUND`
  - `ROLE_NOT_FOUND`
  - `PERMISSION_NOT_FOUND`
- 避免重复的泛化错误码

## 8. 当前推荐做法

### 8.1 system 模块

- 作为基础业务模块，允许被其他业务模块直接依赖
- 对外优先暴露：
  - `SystemCode`
  - `enums`
  - `model.dto` / `model.vo`
  - Jimmer 生成的 DTO / View
  - 少量稳定 service 接口
