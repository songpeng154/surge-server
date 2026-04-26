package com.surge.server.infra.orm.entity;

import java.lang.Long;
import java.time.LocalDateTime;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.meta.ImmutableType;
import org.babyfish.jimmer.meta.TypedProp;
import org.babyfish.jimmer.sql.ast.PropExpression;
import org.babyfish.jimmer.sql.ast.table.Props;
import org.babyfish.jimmer.sql.ast.table.PropsFor;

@GeneratedBy(
        type = BaseEntity.class
)
@PropsFor(BaseEntity.class)
public interface BaseEntityProps extends Props {
    TypedProp.Scalar<BaseEntity, Long> CREATE_BY = 
        TypedProp.scalar(ImmutableType.get(BaseEntity.class).getProp("createBy"));

    TypedProp.Scalar<BaseEntity, LocalDateTime> CREATE_TIME = 
        TypedProp.scalar(ImmutableType.get(BaseEntity.class).getProp("createTime"));

    TypedProp.Scalar<BaseEntity, Long> UPDATE_BY = 
        TypedProp.scalar(ImmutableType.get(BaseEntity.class).getProp("updateBy"));

    TypedProp.Scalar<BaseEntity, LocalDateTime> UPDATE_TIME = 
        TypedProp.scalar(ImmutableType.get(BaseEntity.class).getProp("updateTime"));

    /**
     * 创建者
     */
    PropExpression.Num<Long> createBy();

    /**
     * 创建时间
     */
    PropExpression.Tp<LocalDateTime> createTime();

    /**
     * 更新者
     */
    PropExpression.Num<Long> updateBy();

    /**
     * 更新时间
     */
    PropExpression.Tp<LocalDateTime> updateTime();
}
