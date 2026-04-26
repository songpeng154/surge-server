package com.surge.server.modules.system.entity;

import com.surge.server.common.enums.CommonStatus;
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
        type = Dict.class
)
public class DictTable extends AbstractTypedTable<Dict> implements DictProps {
    public static final DictTable $ = new DictTable();

    public DictTable() {
        super(Dict.class);
    }

    public DictTable(AbstractTypedTable.DelayedOperation<Dict> delayedOperation) {
        super(Dict.class, delayedOperation);
    }

    public DictTable(TableImplementor<Dict> table) {
        super(table);
    }

    protected DictTable(DictTable base, String joinDisabledReason) {
        super(base, joinDisabledReason);
    }

    protected DictTable(DictTable base, BaseTableOwner baseTableOwner) {
        super(base, baseTableOwner);
    }

    /**
     * 字典 ID
     */
    @Override
    public PropExpression.Num<Long> id() {
        return __get(DictProps.ID.unwrap());
    }

    @Override
    public PropExpression.Num<Long> createBy() {
        return __get(DictProps.CREATE_BY.unwrap());
    }

    @Override
    public PropExpression.Tp<LocalDateTime> createTime() {
        return __get(DictProps.CREATE_TIME.unwrap());
    }

    @Override
    public PropExpression.Num<Long> updateBy() {
        return __get(DictProps.UPDATE_BY.unwrap());
    }

    @Override
    public PropExpression.Tp<LocalDateTime> updateTime() {
        return __get(DictProps.UPDATE_TIME.unwrap());
    }

    /**
     * 字典名称
     */
    @Override
    public PropExpression.Str name() {
        return __get(DictProps.NAME.unwrap());
    }

    /**
     * 字典编码 (核心业务键)
     */
    @Override
    public PropExpression.Str code() {
        return __get(DictProps.CODE.unwrap());
    }

    /**
     * 状态
     * 数据库默认值: 'ENABLED'
     */
    @Override
    public PropExpression.Cmp<CommonStatus> status() {
        return __get(DictProps.STATUS.unwrap());
    }

    /**
     * 描述
     */
    @Override
    public PropExpression.Str description() {
        return __get(DictProps.DESCRIPTION.unwrap());
    }

    @Override
    public Predicate dictItems(Function<DictItemTableEx, Predicate> block) {
        return exists(DictProps.DICT_ITEMS.unwrap(), block);
    }

    @Override
    public DictTableEx asTableEx() {
        return new DictTableEx(this, (String)null);
    }

    @Override
    public DictTable __disableJoin(String reason) {
        return new DictTable(this, reason);
    }

    @Override
    public DictTable __baseTableOwner(BaseTableOwner baseTableOwner) {
        return new DictTable(this, baseTableOwner);
    }

    @GeneratedBy(
            type = Dict.class
    )
    public static class Remote extends AbstractTypedTable<Dict> {
        public Remote(AbstractTypedTable.DelayedOperation delayedOperation) {
            super(Dict.class, delayedOperation);
        }

        public Remote(TableImplementor<Dict> table) {
            super(table);
        }

        public Remote(Remote base, BaseTableOwner baseTableOwner) {
            super(base, baseTableOwner);
        }

        public PropExpression.Num<Long> id() {
            return (org.babyfish.jimmer.sql.ast.PropExpression.Num<java.lang.Long>)this.<Long>get(DictProps.ID.unwrap());
        }

        @Override
        @Deprecated
        public TableEx<Dict> asTableEx() {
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
