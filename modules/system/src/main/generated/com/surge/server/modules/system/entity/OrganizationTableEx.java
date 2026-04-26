package com.surge.server.modules.system.entity;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.sql.JoinType;
import org.babyfish.jimmer.sql.ast.impl.base.BaseTableOwner;
import org.babyfish.jimmer.sql.ast.impl.base.BaseTableSymbol;
import org.babyfish.jimmer.sql.ast.impl.base.BaseTableSymbols;
import org.babyfish.jimmer.sql.ast.impl.table.JWeakJoinLambdaFactory;
import org.babyfish.jimmer.sql.ast.impl.table.TableImplementor;
import org.babyfish.jimmer.sql.ast.impl.table.TableProxies;
import org.babyfish.jimmer.sql.ast.impl.table.WeakJoinHandle;
import org.babyfish.jimmer.sql.ast.impl.table.WeakJoinLambda;
import org.babyfish.jimmer.sql.ast.table.BaseTable;
import org.babyfish.jimmer.sql.ast.table.Table;
import org.babyfish.jimmer.sql.ast.table.WeakJoin;
import org.babyfish.jimmer.sql.ast.table.spi.AbstractTypedTable;
import org.babyfish.jimmer.sql.ast.table.spi.TableExProxy;
import org.babyfish.jimmer.sql.ast.table.spi.TableLike;

@GeneratedBy(
        type = Organization.class
)
public class OrganizationTableEx extends OrganizationTable implements TableExProxy<Organization, OrganizationTable> {
    public static final OrganizationTableEx $ = new OrganizationTableEx(OrganizationTable.$, (String)null);

    public OrganizationTableEx() {
        super();
    }

    public OrganizationTableEx(AbstractTypedTable.DelayedOperation<Organization> delayedOperation) {
        super(delayedOperation);
    }

    public OrganizationTableEx(TableImplementor<Organization> table) {
        super(table);
    }

    protected OrganizationTableEx(OrganizationTable base, String joinDisabledReason) {
        super(base, joinDisabledReason);
    }

    protected OrganizationTableEx(OrganizationTable base, BaseTableOwner baseTableOwner) {
        super(base, baseTableOwner);
    }

    public OrganizationTableEx parent() {
        __beforeJoin();
        if (raw != null) {
            return new OrganizationTableEx(raw.joinImplementor(OrganizationProps.PARENT.unwrap()));
        }
        return new OrganizationTableEx(joinOperation(OrganizationProps.PARENT.unwrap()));
    }

    public OrganizationTableEx parent(JoinType joinType) {
        __beforeJoin();
        if (raw != null) {
            return new OrganizationTableEx(raw.joinImplementor(OrganizationProps.PARENT.unwrap(), joinType));
        }
        return new OrganizationTableEx(joinOperation(OrganizationProps.PARENT.unwrap(), joinType));
    }

    @Override
    public OrganizationTableEx asTableEx() {
        return this;
    }

    @Override
    public OrganizationTableEx __disableJoin(String reason) {
        return new OrganizationTableEx(this, reason);
    }

    @Override
    public OrganizationTableEx __baseTableOwner(BaseTableOwner baseTableOwner) {
        return new OrganizationTableEx(this, baseTableOwner);
    }

    public <TT extends Table<?>, WJ extends WeakJoin<OrganizationTable, TT>> TT weakJoin(
            Class<WJ> weakJoinType) {
        return weakJoin(weakJoinType, JoinType.INNER);
    }

    @SuppressWarnings("all")
    public <TT extends Table<?>, WJ extends WeakJoin<OrganizationTable, TT>> TT weakJoin(
            Class<WJ> weakJoinType, JoinType joinType) {
        __beforeJoin();
        if (raw != null) {
            return (TT)TableProxies.wrap(raw.weakJoinImplementor(weakJoinType, joinType));
        }
        return (TT)TableProxies.fluent(joinOperation(weakJoinType, joinType));
    }

    public <TT extends Table<?>> TT weakJoin(Class<TT> targetTableType,
            WeakJoin<OrganizationTable, TT> weakJoinLambda) {
        return weakJoin(targetTableType, JoinType.INNER, weakJoinLambda);
    }

    @SuppressWarnings("all")
    public <TT extends Table<?>> TT weakJoin(Class<TT> targetTableType, JoinType joinType,
            WeakJoin<OrganizationTable, TT> weakJoinLambda) {
        __beforeJoin();
        if (raw != null) {
            return (TT)TableProxies.wrap(raw.weakJoinImplementor(targetTableType, joinType, weakJoinLambda));
        }
        return (TT)TableProxies.fluent(joinOperation(targetTableType, joinType, weakJoinLambda));
    }

    public <TT extends BaseTable> TT weakJoin(TT targetBaseTable,
            WeakJoin<OrganizationTable, TT> weakJoinLambda) {
        return weakJoin(targetBaseTable, JoinType.INNER, weakJoinLambda);
    }

    public <TT extends BaseTable> TT weakJoin(TT targetBaseTable, JoinType joinType,
            WeakJoin<OrganizationTable, TT> weakJoinLambda) {
        WeakJoinLambda lambda = JWeakJoinLambdaFactory.get(weakJoinLambda);
        WeakJoinHandle handle = WeakJoinHandle.of(
            lambda,
            true,
            true,
            (WeakJoin<TableLike<?>, TableLike<?>>)(WeakJoin<?, ?>) weakJoinLambda
        );
        return (TT) BaseTableSymbols.of((BaseTableSymbol) targetBaseTable, this, handle, joinType);
    }
}
