package com.surge.server.modules.system.model.entity;

import com.surge.server.infra.orm.entity.BaseEntity;
import com.surge.server.modules.system.enums.PermissionType;
import jakarta.annotation.Nullable;
import org.babyfish.jimmer.sql.*;

import java.util.List;

@Entity
@Table(name = "sys_permission")
public interface Permission extends BaseEntity {
    
    /**
     * 权限 ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id();
    
    /**
     * 菜单名称
     */
    String name();
    
    /**
     * 父菜单 ID
     */
    @IdView
    @Nullable
    Long parentId();
    
    /**
     * 类型（DIRECTORY:目录 MENU:菜单 BUTTON:按钮）
     */
    PermissionType type();
    
    /**
     * 路由地址 或 外链地址,仅对目录和菜单有效
     */
    @Nullable
    String path();
    
    /**
     * 路径参数,仅对菜单有效
     */
    @Nullable
    String pathParams();
    
    /**
     * 权限标识，仅对按钮有效
     */
    @Nullable
    String permission();
    
    /**
     * 图标,仅对目录和菜单有效
     */
    @Nullable
    String icon();
    
    /**
     * 固定标签栏上，仅对菜单有效
     */
    @Nullable
    Boolean affixTab();
    
    /**
     * 忽略权限，没有权限或者未登录的时候可以直接访问该页面，仅对菜单有效
     */
    @Nullable
    Boolean ignoreAuth();
    
    /**
     * 是否缓存菜单，仅对菜单有效
     */
    @Nullable
    Boolean keepAlive();
    
    /**
     * 内嵌地址，仅对菜单有效
     */
    @Nullable
    String iframeSrc();
    
    /**
     * 是否自定义内嵌组件，仅对菜单有效且 iframeSrc 不为空
     */
    @Nullable
    Boolean customizeIframeComponent();
    
    /**
     * 隐藏菜单，但是可以通过路由访问
     */
    @Nullable
    Boolean hideMenu();
    
    /**
     * 禁用菜单，不能通过路由访问
     */
    @Nullable
    Boolean disabledMenu();
    
    /**
     * 排序
     */
    @Nullable
    Integer sortNum();
    
    /**
     * 是否为根页面（首页入口）
     */
    @Nullable
    Boolean rootPage();
    
    /**
     * 逻辑删除
     */
    @LogicalDeleted("true")
    boolean deleted();
    
    /**
     * 父权限
     */
    @ManyToOne
    @Nullable
    Permission parent();

    /**
     * 子权限列表
     */
    @OneToMany(mappedBy = "parent")
    List<Permission> children();
}
