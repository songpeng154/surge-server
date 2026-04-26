package com.surge.server.modules.system.entity;

import com.surge.server.infra.orm.entity.BaseEntityProps;
import com.surge.server.modules.system.enums.PermissionType;
import java.lang.Boolean;
import java.lang.Integer;
import java.lang.Long;
import java.lang.String;
import java.time.LocalDateTime;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.meta.ImmutableType;
import org.babyfish.jimmer.meta.TypedProp;
import org.babyfish.jimmer.sql.JoinType;
import org.babyfish.jimmer.sql.ast.PropExpression;
import org.babyfish.jimmer.sql.ast.Selection;
import org.babyfish.jimmer.sql.ast.table.PropsFor;

@GeneratedBy(
        type = Permission.class
)
@PropsFor(Permission.class)
public interface PermissionProps extends BaseEntityProps, Selection<Permission> {
    TypedProp.Scalar<Permission, Long> ID = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("id"));

    TypedProp.Scalar<Permission, Long> CREATE_BY = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("createBy"));

    TypedProp.Scalar<Permission, LocalDateTime> CREATE_TIME = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("createTime"));

    TypedProp.Scalar<Permission, Long> UPDATE_BY = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("updateBy"));

    TypedProp.Scalar<Permission, LocalDateTime> UPDATE_TIME = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("updateTime"));

    TypedProp.Scalar<Permission, String> NAME = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("name"));

    TypedProp.Scalar<Permission, Long> PARENT_ID = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("parentId"));

    TypedProp.Scalar<Permission, PermissionType> TYPE = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("type"));

    TypedProp.Scalar<Permission, String> PATH = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("path"));

    TypedProp.Scalar<Permission, String> PATH_PARAMS = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("pathParams"));

    TypedProp.Scalar<Permission, String> PERMISSION = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("permission"));

    TypedProp.Scalar<Permission, String> ICON = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("icon"));

    TypedProp.Scalar<Permission, Boolean> AFFIX_TAB = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("affixTab"));

    TypedProp.Scalar<Permission, Boolean> IGNORE_AUTH = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("ignoreAuth"));

    TypedProp.Scalar<Permission, Boolean> KEEP_ALIVE = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("keepAlive"));

    TypedProp.Scalar<Permission, String> IFRAME_SRC = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("iframeSrc"));

    TypedProp.Scalar<Permission, Boolean> CUSTOMIZE_IFRAME_COMPONENT = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("customizeIframeComponent"));

    TypedProp.Scalar<Permission, Boolean> HIDE_MENU = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("hideMenu"));

    TypedProp.Scalar<Permission, Boolean> DISABLED_MENU = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("disabledMenu"));

    TypedProp.Scalar<Permission, Integer> SORT_NUM = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("sortNum"));

    TypedProp.Scalar<Permission, Boolean> DELETED = 
        TypedProp.scalar(ImmutableType.get(Permission.class).getProp("deleted"));

    TypedProp.Reference<Permission, Permission> PARENT = 
        TypedProp.reference(ImmutableType.get(Permission.class).getProp("parent"));

    /**
     * 权限 ID
     */
    PropExpression.Num<Long> id();

    /**
     * 菜单名称
     */
    PropExpression.Str name();

    /**
     * 类型（DIRECTORY:目录 MENU:菜单 BUTTON:按钮）
     */
    PropExpression.Cmp<PermissionType> type();

    /**
     * 路由地址 或 外链地址,仅对目录和菜单有效
     */
    PropExpression.Str path();

    /**
     * 路径参数,仅对菜单有效
     */
    PropExpression.Str pathParams();

    /**
     * 权限标识，仅对按钮有效
     */
    PropExpression.Str permission();

    /**
     * 图标,仅对目录和菜单有效
     */
    PropExpression.Str icon();

    /**
     * 固定标签栏上，仅对菜单有效
     */
    PropExpression.Cmp<Boolean> affixTab();

    /**
     * 忽略权限，没有权限或者未登录的时候可以直接访问该页面，仅对菜单有效
     */
    PropExpression.Cmp<Boolean> ignoreAuth();

    /**
     * 是否缓存菜单，仅对菜单有效
     */
    PropExpression.Cmp<Boolean> keepAlive();

    /**
     * 内嵌地址，仅对菜单有效
     */
    PropExpression.Str iframeSrc();

    /**
     * 是否自定义内嵌组件，仅对菜单有效且 iframeSrc 不为空
     */
    PropExpression.Cmp<Boolean> customizeIframeComponent();

    /**
     * 隐藏菜单，但是可以通过路由访问
     */
    PropExpression.Cmp<Boolean> hideMenu();

    /**
     * 禁用菜单，不能通过路由访问
     */
    PropExpression.Cmp<Boolean> disabledMenu();

    /**
     * 排序
     */
    PropExpression.Num<Integer> sortNum();

    /**
     * 逻辑删除
     */
    PropExpression<Boolean> deleted();

    /**
     * 父权限
     */
    PermissionTable parent();

    /**
     * 父权限
     */
    PermissionTable parent(JoinType joinType);

    PropExpression.Num<Long> parentId();
}
