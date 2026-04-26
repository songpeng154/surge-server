package com.surge.server.modules.system.entity;

import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.function.Function;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.sql.JoinType;
import org.babyfish.jimmer.sql.ast.Predicate;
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
        type = Dict.class
)
public class DictTableEx extends DictTable implements TableExProxy<Dict, DictTable> {
    public static final DictTableEx $ = new DictTableEx(DictTable.$, (String)null);

    public DictTableEx() {
        super();
    }

    public DictTableEx(AbstractTypedTable.DelayedOperation<Dict> delayedOperation) {
        super(delayedOperation);
    }

    public DictTableEx(TableImplementor<Dict> table) {
        super(table);
    }

    protected DictTableEx(DictTable base, String joinDisabledReason) {
        super(base, joinDisabledReason);
    }

    protected DictTableEx(DictTable base, BaseTableOwner baseTableOwner) {
        super(base, baseTableOwner);
    }

    /**
     * 字典项列表
     */
    public DictItemTableEx dictItems() {
        __beforeJoin();
        if (raw != null) {
            return new DictItemTableEx(raw.joinImplementor(DictProps.DICT_ITEMS.unwrap()));
        }
        return new DictItemTableEx(joinOperation(DictProps.DICT_ITEMS.unwrap()));
    }

    /**
     * 字典项列表
     */
    public DictItemTableEx dictItems(JoinType joinType) {
        __beforeJoin();
        if (raw != null) {
            return new DictItemTableEx(raw.joinImplementor(DictProps.DICT_ITEMS.unwrap(), joinType));
        }
        return new DictItemTableEx(joinOperation(DictProps.DICT_ITEMS.unwrap(), joinType));
    }

    @Override
    public Predicate dictItems(Function<DictItemTableEx, Predicate> block) {
        return exists(DictProps.DICT_ITEMS.unwrap(), block);
    }

    @Override
    public DictTableEx asTableEx() {
        return this;
    }

    @Override
    public DictTableEx __disableJoin(String reason) {
        return new DictTableEx(this, reason);
    }

    @Override
    public DictTableEx __baseTableOwner(BaseTableOwner baseTableOwner) {
        return new DictTableEx(this, baseTableOwner);
    }

    public <TT extends Table<?>, WJ extends WeakJoin<DictTable, TT>> TT weakJoin(
            Class<WJ> weakJoinType) {
        return weakJoin(weakJoinType, JoinType.INNER);
    }

    @SuppressWarnings("all")
    public <TT extends Table<?>, WJ extends WeakJoin<DictTable, TT>> TT weakJoin(
            Class<WJ> weakJoinType, JoinType joinType) {
        __beforeJoin();
        if (raw != null) {
            return (TT)TableProxies.wrap(raw.weakJoinImplementor(weakJoinType, joinType));
        }
        return (TT)TableProxies.fluent(joinOperation(weakJoinType, joinType));
    }

    public <TT extends Table<?>> TT weakJoin(Class<TT> targetTableType,
            WeakJoin<DictTable, TT> weakJoinLambda) {
        return weakJoin(targetTableType, JoinType.INNER, weakJoinLambda);
    }

    @SuppressWarnings("all")
    public <TT extends Table<?>> TT weakJoin(Class<TT> targetTableType, JoinType joinType,
            WeakJoin<DictTable, TT> weakJoinLambda) {
        __beforeJoin();
        if (raw != null) {
            return (TT)TableProxies.wrap(raw.weakJoinImplementor(targetTableType, joinType, weakJoinLambda));
        }
        return (TT)TableProxies.fluent(joinOperation(targetTableType, joinType, weakJoinLambda));
    }

    public <TT extends BaseTable> TT weakJoin(TT targetBaseTable,
            WeakJoin<DictTable, TT> weakJoinLambda) {
        return weakJoin(targetBaseTable, JoinType.INNER, weakJoinLambda);
    }

    public <TT extends BaseTable> TT weakJoin(TT targetBaseTable, JoinType joinType,
            WeakJoin<DictTable, TT> weakJoinLambda) {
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
