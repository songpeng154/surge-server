package com.surge.server.modules.system.entity;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.modules.system.enums.OrganizationType;
import java.lang.Boolean;
import java.lang.Deprecated;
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
        type = Organization.class
)
public class OrganizationTable extends AbstractTypedTable<Organization> implements OrganizationProps {
    public static final OrganizationTable $ = new OrganizationTable();

    public OrganizationTable() {
        super(Organization.class);
    }

    public OrganizationTable(AbstractTypedTable.DelayedOperation<Organization> delayedOperation) {
        super(Organization.class, delayedOperation);
    }

    public OrganizationTable(TableImplementor<Organization> table) {
        super(table);
    }

    protected OrganizationTable(OrganizationTable base, String joinDisabledReason) {
        super(base, joinDisabledReason);
    }

    protected OrganizationTable(OrganizationTable base, BaseTableOwner baseTableOwner) {
        super(base, baseTableOwner);
    }

    /**
     * 组织 ID
     */
    @Override
    public PropExpression.Num<Long> id() {
        return __get(OrganizationProps.ID.unwrap());
    }

    @Override
    public PropExpression.Num<Long> createBy() {
        return __get(OrganizationProps.CREATE_BY.unwrap());
    }

    @Override
    public PropExpression.Tp<LocalDateTime> createTime() {
        return __get(OrganizationProps.CREATE_TIME.unwrap());
    }

    @Override
    public PropExpression.Num<Long> updateBy() {
        return __get(OrganizationProps.UPDATE_BY.unwrap());
    }

    @Override
    public PropExpression.Tp<LocalDateTime> updateTime() {
        return __get(OrganizationProps.UPDATE_TIME.unwrap());
    }

    /**
     * 组织名称
     */
    @Override
    public PropExpression.Str name() {
        return __get(OrganizationProps.NAME.unwrap());
    }

    /**
     * 组织状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    @Override
    public PropExpression.Cmp<CommonStatus> status() {
        return __get(OrganizationProps.STATUS.unwrap());
    }

    /**
     * 组织类型
     */
    @Override
    public PropExpression.Cmp<OrganizationType> type() {
        return __get(OrganizationProps.TYPE.unwrap());
    }

    /**
     * 逻辑删除
     */
    @Override
    public PropExpression<Boolean> deleted() {
        return __get(OrganizationProps.DELETED.unwrap());
    }

    @Override
    public OrganizationTable parent() {
        __beforeJoin();
        if (raw != null) {
            return new OrganizationTable(raw.joinImplementor(OrganizationProps.PARENT.unwrap()));
        }
        return new OrganizationTable(joinOperation(OrganizationProps.PARENT.unwrap()));
    }

    @Override
    public OrganizationTable parent(JoinType joinType) {
        __beforeJoin();
        if (raw != null) {
            return new OrganizationTable(raw.joinImplementor(OrganizationProps.PARENT.unwrap(), joinType));
        }
        return new OrganizationTable(joinOperation(OrganizationProps.PARENT.unwrap(), joinType));
    }

    @Override
    public PropExpression.Num<Long> parentId() {
        return __getAssociatedId(OrganizationProps.PARENT.unwrap());
    }

    @Override
    public OrganizationTableEx asTableEx() {
        return new OrganizationTableEx(this, (String)null);
    }

    @Override
    public OrganizationTable __disableJoin(String reason) {
        return new OrganizationTable(this, reason);
    }

    @Override
    public OrganizationTable __baseTableOwner(BaseTableOwner baseTableOwner) {
        return new OrganizationTable(this, baseTableOwner);
    }

    @GeneratedBy(
            type = Organization.class
    )
    public static class Remote extends AbstractTypedTable<Organization> {
        public Remote(AbstractTypedTable.DelayedOperation delayedOperation) {
            super(Organization.class, delayedOperation);
        }

        public Remote(TableImplementor<Organization> table) {
            super(table);
        }

        public Remote(Remote base, BaseTableOwner baseTableOwner) {
            super(base, baseTableOwner);
        }

        public PropExpression.Num<Long> id() {
            return (org.babyfish.jimmer.sql.ast.PropExpression.Num<java.lang.Long>)this.<Long>get(OrganizationProps.ID.unwrap());
        }

        @Override
        @Deprecated
        public TableEx<Organization> asTableEx() {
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
