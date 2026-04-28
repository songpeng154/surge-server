package com.surge.server.modules.system.entity;

import com.surge.server.common.enums.CommonStatus;
import java.lang.Boolean;
import java.lang.Deprecated;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.time.LocalDateTime;
import java.util.function.Function;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.sql.ast.Predicate;
import org.babyfish.jimmer.sql.ast.PropExpression;
import org.babyfish.jimmer.sql.ast.impl.base.BaseTableOwner;
import org.babyfish.jimmer.sql.ast.impl.table.TableImplementor;
import org.babyfish.jimmer.sql.ast.table.TableEx;
import org.babyfish.jimmer.sql.ast.table.spi.AbstractTypedTable;

@GeneratedBy(
        type = Role.class
)
public class RoleTable extends AbstractTypedTable<Role> implements RoleProps {
    public static final RoleTable $ = new RoleTable();

    public RoleTable() {
        super(Role.class);
    }

    public RoleTable(AbstractTypedTable.DelayedOperation<Role> delayedOperation) {
        super(Role.class, delayedOperation);
    }

    public RoleTable(TableImplementor<Role> table) {
        super(table);
    }

    protected RoleTable(RoleTable base, String joinDisabledReason) {
        super(base, joinDisabledReason);
    }

    protected RoleTable(RoleTable base, BaseTableOwner baseTableOwner) {
        super(base, baseTableOwner);
    }

    /**
     * 角色 ID
     */
    @Override
    public PropExpression.Num<Long> id() {
        return __get(RoleProps.ID.unwrap());
    }

    @Override
    public PropExpression.Num<Long> createBy() {
        return __get(RoleProps.CREATE_BY.unwrap());
    }

    @Override
    public PropExpression.Tp<LocalDateTime> createTime() {
        return __get(RoleProps.CREATE_TIME.unwrap());
    }

    @Override
    public PropExpression.Num<Long> updateBy() {
        return __get(RoleProps.UPDATE_BY.unwrap());
    }

    @Override
    public PropExpression.Tp<LocalDateTime> updateTime() {
        return __get(RoleProps.UPDATE_TIME.unwrap());
    }

    /**
     * 角色名称
     */
    @Override
    public PropExpression.Str name() {
        return __get(RoleProps.NAME.unwrap());
    }

    /**
     * 角色标识
     */
    @Override
    public PropExpression.Str code() {
        return __get(RoleProps.CODE.unwrap());
    }

    /**
     * 角色状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    @Override
    public PropExpression.Cmp<CommonStatus> status() {
        return __get(RoleProps.STATUS.unwrap());
    }

    /**
     * 描述
     */
    @Override
    public PropExpression.Str description() {
        return __get(RoleProps.DESCRIPTION.unwrap());
    }

    /**
     * 逻辑删除
     */
    @Override
    public PropExpression<Boolean> deleted() {
        return __get(RoleProps.DELETED.unwrap());
    }

    @Override
    public Predicate users(Function<UserTableEx, Predicate> block) {
        return exists(RoleProps.USERS.unwrap(), block);
    }

    @Override
    public Predicate permissions(Function<PermissionTableEx, Predicate> block) {
        return exists(RoleProps.PERMISSIONS.unwrap(), block);
    }

    @Override
    public RoleTableEx asTableEx() {
        return new RoleTableEx(this, (String)null);
    }

    @Override
    public RoleTable __disableJoin(String reason) {
        return new RoleTable(this, reason);
    }

    @Override
    public RoleTable __baseTableOwner(BaseTableOwner baseTableOwner) {
        return new RoleTable(this, baseTableOwner);
    }

    @GeneratedBy(
            type = Role.class
    )
    public static class Remote extends AbstractTypedTable<Role> {
        public Remote(AbstractTypedTable.DelayedOperation delayedOperation) {
            super(Role.class, delayedOperation);
        }

        public Remote(TableImplementor<Role> table) {
            super(table);
        }

        public Remote(Remote base, BaseTableOwner baseTableOwner) {
            super(base, baseTableOwner);
        }

        public PropExpression.Num<Long> id() {
            return (org.babyfish.jimmer.sql.ast.PropExpression.Num<java.lang.Long>)this.<Long>get(RoleProps.ID.unwrap());
        }

        @Override
        @Deprecated
        public TableEx<Role> asTableEx() {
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
