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
        type = DictItem.class
)
public class DictItemTableEx extends DictItemTable implements TableExProxy<DictItem, DictItemTable> {
    public static final DictItemTableEx $ = new DictItemTableEx(DictItemTable.$, (String)null);

    public DictItemTableEx() {
        super();
    }

    public DictItemTableEx(AbstractTypedTable.DelayedOperation<DictItem> delayedOperation) {
        super(delayedOperation);
    }

    public DictItemTableEx(TableImplementor<DictItem> table) {
        super(table);
    }

    protected DictItemTableEx(DictItemTable base, String joinDisabledReason) {
        super(base, joinDisabledReason);
    }

    protected DictItemTableEx(DictItemTable base, BaseTableOwner baseTableOwner) {
        super(base, baseTableOwner);
    }

    /**
     * 字典
     */
    public DictTableEx dict() {
        __beforeJoin();
        if (raw != null) {
            return new DictTableEx(raw.joinImplementor(DictItemProps.DICT.unwrap()));
        }
        return new DictTableEx(joinOperation(DictItemProps.DICT.unwrap()));
    }

    /**
     * 字典
     */
    public DictTableEx dict(JoinType joinType) {
        __beforeJoin();
        if (raw != null) {
            return new DictTableEx(raw.joinImplementor(DictItemProps.DICT.unwrap(), joinType));
        }
        return new DictTableEx(joinOperation(DictItemProps.DICT.unwrap(), joinType));
    }

    @Override
    public DictItemTableEx asTableEx() {
        return this;
    }

    @Override
    public DictItemTableEx __disableJoin(String reason) {
        return new DictItemTableEx(this, reason);
    }

    @Override
    public DictItemTableEx __baseTableOwner(BaseTableOwner baseTableOwner) {
        return new DictItemTableEx(this, baseTableOwner);
    }

    public <TT extends Table<?>, WJ extends WeakJoin<DictItemTable, TT>> TT weakJoin(
            Class<WJ> weakJoinType) {
        return weakJoin(weakJoinType, JoinType.INNER);
    }

    @SuppressWarnings("all")
    public <TT extends Table<?>, WJ extends WeakJoin<DictItemTable, TT>> TT weakJoin(
            Class<WJ> weakJoinType, JoinType joinType) {
        __beforeJoin();
        if (raw != null) {
            return (TT)TableProxies.wrap(raw.weakJoinImplementor(weakJoinType, joinType));
        }
        return (TT)TableProxies.fluent(joinOperation(weakJoinType, joinType));
    }

    public <TT extends Table<?>> TT weakJoin(Class<TT> targetTableType,
            WeakJoin<DictItemTable, TT> weakJoinLambda) {
        return weakJoin(targetTableType, JoinType.INNER, weakJoinLambda);
    }

    @SuppressWarnings("all")
    public <TT extends Table<?>> TT weakJoin(Class<TT> targetTableType, JoinType joinType,
            WeakJoin<DictItemTable, TT> weakJoinLambda) {
        __beforeJoin();
        if (raw != null) {
            return (TT)TableProxies.wrap(raw.weakJoinImplementor(targetTableType, joinType, weakJoinLambda));
        }
        return (TT)TableProxies.fluent(joinOperation(targetTableType, joinType, weakJoinLambda));
    }

    public <TT extends BaseTable> TT weakJoin(TT targetBaseTable,
            WeakJoin<DictItemTable, TT> weakJoinLambda) {
        return weakJoin(targetBaseTable, JoinType.INNER, weakJoinLambda);
    }

    public <TT extends BaseTable> TT weakJoin(TT targetBaseTable, JoinType joinType,
            WeakJoin<DictItemTable, TT> weakJoinLambda) {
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
