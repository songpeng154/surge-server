package com.surge.server.modules.system.entity;

import com.surge.server.common.enums.CommonStatus;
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
        type = DictItem.class
)
public class DictItemTable extends AbstractTypedTable<DictItem> implements DictItemProps {
    public static final DictItemTable $ = new DictItemTable();

    public DictItemTable() {
        super(DictItem.class);
    }

    public DictItemTable(AbstractTypedTable.DelayedOperation<DictItem> delayedOperation) {
        super(DictItem.class, delayedOperation);
    }

    public DictItemTable(TableImplementor<DictItem> table) {
        super(table);
    }

    protected DictItemTable(DictItemTable base, String joinDisabledReason) {
        super(base, joinDisabledReason);
    }

    protected DictItemTable(DictItemTable base, BaseTableOwner baseTableOwner) {
        super(base, baseTableOwner);
    }

    /**
     * 字典项 ID
     */
    @Override
    public PropExpression.Num<Long> id() {
        return __get(DictItemProps.ID.unwrap());
    }

    @Override
    public PropExpression.Num<Long> createBy() {
        return __get(DictItemProps.CREATE_BY.unwrap());
    }

    @Override
    public PropExpression.Tp<LocalDateTime> createTime() {
        return __get(DictItemProps.CREATE_TIME.unwrap());
    }

    @Override
    public PropExpression.Num<Long> updateBy() {
        return __get(DictItemProps.UPDATE_BY.unwrap());
    }

    @Override
    public PropExpression.Tp<LocalDateTime> updateTime() {
        return __get(DictItemProps.UPDATE_TIME.unwrap());
    }

    /**
     * 字典项标签
     */
    @Override
    public PropExpression.Str label() {
        return __get(DictItemProps.LABEL.unwrap());
    }

    /**
     * 字典项编码
     */
    @Override
    public PropExpression.Str value() {
        return __get(DictItemProps.VALUE.unwrap());
    }

    /**
     * 状态
     * 数据库默认值: 'ENABLED'
     */
    @Override
    public PropExpression.Cmp<CommonStatus> status() {
        return __get(DictItemProps.STATUS.unwrap());
    }

    /**
     * 描述
     */
    @Override
    public PropExpression.Str description() {
        return __get(DictItemProps.DESCRIPTION.unwrap());
    }

    /**
     * 排序号
     */
    @Override
    public PropExpression.Num<Integer> sortNum() {
        return __get(DictItemProps.SORT_NUM.unwrap());
    }

    /**
     * 主题颜色
     */
    @Override
    public PropExpression.Str themeColor() {
        return __get(DictItemProps.THEME_COLOR.unwrap());
    }

    /**
     * 主题类型
     */
    @Override
    public PropExpression.Str themeType() {
        return __get(DictItemProps.THEME_TYPE.unwrap());
    }

    /**
     * 字典
     */
    @Override
    public DictTable dict() {
        __beforeJoin();
        if (raw != null) {
            return new DictTable(raw.joinImplementor(DictItemProps.DICT.unwrap()));
        }
        return new DictTable(joinOperation(DictItemProps.DICT.unwrap()));
    }

    /**
     * 字典
     */
    @Override
    public DictTable dict(JoinType joinType) {
        __beforeJoin();
        if (raw != null) {
            return new DictTable(raw.joinImplementor(DictItemProps.DICT.unwrap(), joinType));
        }
        return new DictTable(joinOperation(DictItemProps.DICT.unwrap(), joinType));
    }

    @Override
    public PropExpression.Num<Long> dictId() {
        return __getAssociatedId(DictItemProps.DICT.unwrap());
    }

    @Override
    public DictItemTableEx asTableEx() {
        return new DictItemTableEx(this, (String)null);
    }

    @Override
    public DictItemTable __disableJoin(String reason) {
        return new DictItemTable(this, reason);
    }

    @Override
    public DictItemTable __baseTableOwner(BaseTableOwner baseTableOwner) {
        return new DictItemTable(this, baseTableOwner);
    }

    @GeneratedBy(
            type = DictItem.class
    )
    public static class Remote extends AbstractTypedTable<DictItem> {
        public Remote(AbstractTypedTable.DelayedOperation delayedOperation) {
            super(DictItem.class, delayedOperation);
        }

        public Remote(TableImplementor<DictItem> table) {
            super(table);
        }

        public Remote(Remote base, BaseTableOwner baseTableOwner) {
            super(base, baseTableOwner);
        }

        public PropExpression.Num<Long> id() {
            return (org.babyfish.jimmer.sql.ast.PropExpression.Num<java.lang.Long>)this.<Long>get(DictItemProps.ID.unwrap());
        }

        @Override
        @Deprecated
        public TableEx<DictItem> asTableEx() {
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
