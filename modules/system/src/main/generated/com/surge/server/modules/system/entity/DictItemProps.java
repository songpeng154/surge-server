package com.surge.server.modules.system.entity;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.infra.orm.entity.BaseEntityProps;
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
        type = DictItem.class
)
@PropsFor(DictItem.class)
public interface DictItemProps extends BaseEntityProps, Selection<DictItem> {
    TypedProp.Scalar<DictItem, Long> ID = 
        TypedProp.scalar(ImmutableType.get(DictItem.class).getProp("id"));

    TypedProp.Scalar<DictItem, Long> CREATE_BY = 
        TypedProp.scalar(ImmutableType.get(DictItem.class).getProp("createBy"));

    TypedProp.Scalar<DictItem, LocalDateTime> CREATE_TIME = 
        TypedProp.scalar(ImmutableType.get(DictItem.class).getProp("createTime"));

    TypedProp.Scalar<DictItem, Long> UPDATE_BY = 
        TypedProp.scalar(ImmutableType.get(DictItem.class).getProp("updateBy"));

    TypedProp.Scalar<DictItem, LocalDateTime> UPDATE_TIME = 
        TypedProp.scalar(ImmutableType.get(DictItem.class).getProp("updateTime"));

    TypedProp.Scalar<DictItem, Long> DICT_ID = 
        TypedProp.scalar(ImmutableType.get(DictItem.class).getProp("dictId"));

    TypedProp.Scalar<DictItem, String> LABEL = 
        TypedProp.scalar(ImmutableType.get(DictItem.class).getProp("label"));

    TypedProp.Scalar<DictItem, String> VALUE = 
        TypedProp.scalar(ImmutableType.get(DictItem.class).getProp("value"));

    TypedProp.Scalar<DictItem, CommonStatus> STATUS = 
        TypedProp.scalar(ImmutableType.get(DictItem.class).getProp("status"));

    TypedProp.Scalar<DictItem, String> DESCRIPTION = 
        TypedProp.scalar(ImmutableType.get(DictItem.class).getProp("description"));

    TypedProp.Scalar<DictItem, Integer> SORT_NUM = 
        TypedProp.scalar(ImmutableType.get(DictItem.class).getProp("sortNum"));

    TypedProp.Scalar<DictItem, String> THEME_COLOR = 
        TypedProp.scalar(ImmutableType.get(DictItem.class).getProp("themeColor"));

    TypedProp.Scalar<DictItem, String> THEME_TYPE = 
        TypedProp.scalar(ImmutableType.get(DictItem.class).getProp("themeType"));

    TypedProp.Reference<DictItem, Dict> DICT = 
        TypedProp.reference(ImmutableType.get(DictItem.class).getProp("dict"));

    /**
     * 字典项 ID
     */
    PropExpression.Num<Long> id();

    /**
     * 字典项标签
     */
    PropExpression.Str label();

    /**
     * 字典项编码
     */
    PropExpression.Str value();

    /**
     * 状态
     * 数据库默认值: 'ENABLED'
     */
    PropExpression.Cmp<CommonStatus> status();

    /**
     * 描述
     */
    PropExpression.Str description();

    /**
     * 排序号
     */
    PropExpression.Num<Integer> sortNum();

    /**
     * 主题颜色
     */
    PropExpression.Str themeColor();

    /**
     * 主题类型
     */
    PropExpression.Str themeType();

    /**
     * 字典
     */
    DictTable dict();

    /**
     * 字典
     */
    DictTable dict(JoinType joinType);

    PropExpression.Num<Long> dictId();
}
