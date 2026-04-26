package com.surge.server.modules.system.entity;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.infra.orm.entity.BaseEntityProps;
import java.lang.Long;
import java.lang.String;
import java.time.LocalDateTime;
import java.util.function.Function;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.meta.ImmutableType;
import org.babyfish.jimmer.meta.TypedProp;
import org.babyfish.jimmer.sql.ast.Predicate;
import org.babyfish.jimmer.sql.ast.PropExpression;
import org.babyfish.jimmer.sql.ast.Selection;
import org.babyfish.jimmer.sql.ast.table.PropsFor;

@GeneratedBy(
        type = Dict.class
)
@PropsFor(Dict.class)
public interface DictProps extends BaseEntityProps, Selection<Dict> {
    TypedProp.Scalar<Dict, Long> ID = 
        TypedProp.scalar(ImmutableType.get(Dict.class).getProp("id"));

    TypedProp.Scalar<Dict, Long> CREATE_BY = 
        TypedProp.scalar(ImmutableType.get(Dict.class).getProp("createBy"));

    TypedProp.Scalar<Dict, LocalDateTime> CREATE_TIME = 
        TypedProp.scalar(ImmutableType.get(Dict.class).getProp("createTime"));

    TypedProp.Scalar<Dict, Long> UPDATE_BY = 
        TypedProp.scalar(ImmutableType.get(Dict.class).getProp("updateBy"));

    TypedProp.Scalar<Dict, LocalDateTime> UPDATE_TIME = 
        TypedProp.scalar(ImmutableType.get(Dict.class).getProp("updateTime"));

    TypedProp.Scalar<Dict, String> NAME = 
        TypedProp.scalar(ImmutableType.get(Dict.class).getProp("name"));

    TypedProp.Scalar<Dict, String> CODE = 
        TypedProp.scalar(ImmutableType.get(Dict.class).getProp("code"));

    TypedProp.Scalar<Dict, CommonStatus> STATUS = 
        TypedProp.scalar(ImmutableType.get(Dict.class).getProp("status"));

    TypedProp.Scalar<Dict, String> DESCRIPTION = 
        TypedProp.scalar(ImmutableType.get(Dict.class).getProp("description"));

    TypedProp.ReferenceList<Dict, DictItem> DICT_ITEMS = 
        TypedProp.referenceList(ImmutableType.get(Dict.class).getProp("dictItems"));

    /**
     * 字典 ID
     */
    PropExpression.Num<Long> id();

    /**
     * 字典名称
     */
    PropExpression.Str name();

    /**
     * 字典编码 (核心业务键)
     */
    PropExpression.Str code();

    /**
     * 状态
     * 数据库默认值: 'ENABLED'
     */
    PropExpression.Cmp<CommonStatus> status();

    /**
     * 描述
     */
    PropExpression.Str description();

    Predicate dictItems(Function<DictItemTableEx, Predicate> block);
}
