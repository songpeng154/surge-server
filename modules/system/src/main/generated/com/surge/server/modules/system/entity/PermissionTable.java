package com.surge.server.modules.system.entity;

import com.surge.server.modules.system.enums.PermissionType;
import java.lang.Boolean;
import java.lang.Deprecated;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.time.LocalDateTime;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.sql.JoinType;
import org.babyfish.jimmer.sql.ast.PropExpression;
import org.babyfish.jimmer.sql.ast.impl.base.BaseTableOwner;
import org.babyfish.jimmer.sql.ast.impl.table.TableImplementor;
import org.babyfish.jimmer.sql.ast.table.TableEx;
import org.babyfish.jimmer.sql.ast.table.spi.AbstractTypedTable;

@GeneratedBy(
        type = Permission.class
)
public class PermissionTable extends AbstractTypedTable<Permission> implements PermissionProps {
    public static final PermissionTable $ = new PermissionTable();

    public PermissionTable() {
        super(Permission.class);
    }

    public PermissionTable(AbstractTypedTable.DelayedOperation<Permission> delayedOperation) {
        super(Permission.class, delayedOperation);
    }

    public PermissionTable(TableImplementor<Permission> table) {
        super(table);
    }

    protected PermissionTable(PermissionTable base, String joinDisabledReason) {
        super(base, joinDisabledReason);
    }

    protected PermissionTable(PermissionTable base, BaseTableOwner baseTableOwner) {
        super(base, baseTableOwner);
    }

    /**
     * 权限 ID
     */
    @Override
    public PropExpression.Num<Long> id() {
        return __get(PermissionProps.ID.unwrap());
    }

    @Override
    public PropExpression.Num<Long> createBy() {
        return __get(PermissionProps.CREATE_BY.unwrap());
    }

    @Override
    public PropExpression.Tp<LocalDateTime> createTime() {
        return __get(PermissionProps.CREATE_TIME.unwrap());
    }

    @Override
    public PropExpression.Num<Long> updateBy() {
        return __get(PermissionProps.UPDATE_BY.unwrap());
    }

    @Override
    public PropExpression.Tp<LocalDateTime> updateTime() {
        return __get(PermissionProps.UPDATE_TIME.unwrap());
    }

    /**
     * 菜单名称
     */
    @Override
    public PropExpression.Str name() {
        return __get(PermissionProps.NAME.unwrap());
    }

    /**
     * 类型（DIRECTORY:目录 MENU:菜单 BUTTON:按钮）
     */
    @Override
    public PropExpression.Cmp<PermissionType> type() {
        return __get(PermissionProps.TYPE.unwrap());
    }

    /**
     * 路由地址 或 外链地址,仅对目录和菜单有效
     */
    @Override
    public PropExpression.Str path() {
        return __get(PermissionProps.PATH.unwrap());
    }

    /**
     * 路径参数,仅对菜单有效
     */
    @Override
    public PropExpression.Str pathParams() {
        return __get(PermissionProps.PATH_PARAMS.unwrap());
    }

    /**
     * 权限标识，仅对按钮有效
     */
    @Override
    public PropExpression.Str permission() {
        return __get(PermissionProps.PERMISSION.unwrap());
    }

    /**
     * 图标,仅对目录和菜单有效
     */
    @Override
    public PropExpression.Str icon() {
        return __get(PermissionProps.ICON.unwrap());
    }

    /**
     * 固定标签栏上，仅对菜单有效
     */
    @Override
    public PropExpression.Cmp<Boolean> affixTab() {
        return __get(PermissionProps.AFFIX_TAB.unwrap());
    }

    /**
     * 忽略权限，没有权限或者未登录的时候可以直接访问该页面，仅对菜单有效
     */
    @Override
    public PropExpression.Cmp<Boolean> ignoreAuth() {
        return __get(PermissionProps.IGNORE_AUTH.unwrap());
    }

    /**
     * 是否缓存菜单，仅对菜单有效
     */
    @Override
    public PropExpression.Cmp<Boolean> keepAlive() {
        return __get(PermissionProps.KEEP_ALIVE.unwrap());
    }

    /**
     * 内嵌地址，仅对菜单有效
     */
    @Override
    public PropExpression.Str iframeSrc() {
        return __get(PermissionProps.IFRAME_SRC.unwrap());
    }

    /**
     * 是否自定义内嵌组件，仅对菜单有效且 iframeSrc 不为空
     */
    @Override
    public PropExpression.Cmp<Boolean> customizeIframeComponent() {
        return __get(PermissionProps.CUSTOMIZE_IFRAME_COMPONENT.unwrap());
    }

    /**
     * 隐藏菜单，但是可以通过路由访问
     */
    @Override
    public PropExpression.Cmp<Boolean> hideMenu() {
        return __get(PermissionProps.HIDE_MENU.unwrap());
    }

    /**
     * 禁用菜单，不能通过路由访问
     */
    @Override
    public PropExpression.Cmp<Boolean> disabledMenu() {
        return __get(PermissionProps.DISABLED_MENU.unwrap());
    }

    /**
     * 排序
     */
    @Override
    public PropExpression.Num<Integer> sortNum() {
        return __get(PermissionProps.SORT_NUM.unwrap());
    }

    /**
     * 逻辑删除
     */
    @Override
    public PropExpression<Boolean> deleted() {
        return __get(PermissionProps.DELETED.unwrap());
    }

    /**
     * 父权限
     */
    @Override
    public PermissionTable parent() {
        __beforeJoin();
        if (raw != null) {
            return new PermissionTable(raw.joinImplementor(PermissionProps.PARENT.unwrap()));
        }
        return new PermissionTable(joinOperation(PermissionProps.PARENT.unwrap()));
    }

    /**
     * 父权限
     */
    @Override
    public PermissionTable parent(JoinType joinType) {
        __beforeJoin();
        if (raw != null) {
            return new PermissionTable(raw.joinImplementor(PermissionProps.PARENT.unwrap(), joinType));
        }
        return new PermissionTable(joinOperation(PermissionProps.PARENT.unwrap(), joinType));
    }

    @Override
    public PropExpression.Num<Long> parentId() {
        return __getAssociatedId(PermissionProps.PARENT.unwrap());
    }

    @Override
    public PermissionTableEx asTableEx() {
        return new PermissionTableEx(this, (String)null);
    }

    @Override
    public PermissionTable __disableJoin(String reason) {
        return new PermissionTable(this, reason);
    }

    @Override
    public PermissionTable __baseTableOwner(BaseTableOwner baseTableOwner) {
        return new PermissionTable(this, baseTableOwner);
    }

    @GeneratedBy(
            type = Permission.class
    )
    public static class Remote extends AbstractTypedTable<Permission> {
        public Remote(AbstractTypedTable.DelayedOperation delayedOperation) {
            super(Permission.class, delayedOperation);
        }

        public Remote(TableImplementor<Permission> table) {
            super(table);
        }

        public Remote(Remote base, BaseTableOwner baseTableOwner) {
            super(base, baseTableOwner);
        }

        public PropExpression.Num<Long> id() {
            return (org.babyfish.jimmer.sql.ast.PropExpression.Num<java.lang.Long>)this.<Long>get(PermissionProps.ID.unwrap());
        }

        @Override
        @Deprecated
        public TableEx<Permission> asTableEx() {
            throw new UnsupportedOperationException();
        }

        @Override
        public Remote __disableJoin(String reason) {
            return this;
        }

        @Override
        public Remote __baseTableOwner(BaseTableOwner baseTableOwner) {
            return new Remote(this, baseTableOwner);
        }
    }
}
