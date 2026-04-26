package com.surge.server.modules.system.entity;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.infra.orm.entity.BaseEntityProps;
import com.surge.server.modules.system.enums.OrganizationType;
import java.lang.Boolean;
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
        type = Organization.class
)
@PropsFor(Organization.class)
public interface OrganizationProps extends BaseEntityProps, Selection<Organization> {
    TypedProp.Scalar<Organization, Long> ID = 
        TypedProp.scalar(ImmutableType.get(Organization.class).getProp("id"));

    TypedProp.Scalar<Organization, Long> CREATE_BY = 
        TypedProp.scalar(ImmutableType.get(Organization.class).getProp("createBy"));

    TypedProp.Scalar<Organization, LocalDateTime> CREATE_TIME = 
        TypedProp.scalar(ImmutableType.get(Organization.class).getProp("createTime"));

    TypedProp.Scalar<Organization, Long> UPDATE_BY = 
        TypedProp.scalar(ImmutableType.get(Organization.class).getProp("updateBy"));

    TypedProp.Scalar<Organization, LocalDateTime> UPDATE_TIME = 
        TypedProp.scalar(ImmutableType.get(Organization.class).getProp("updateTime"));

    TypedProp.Scalar<Organization, Long> PARENT_ID = 
        TypedProp.scalar(ImmutableType.get(Organization.class).getProp("parentId"));

    TypedProp.Scalar<Organization, String> NAME = 
        TypedProp.scalar(ImmutableType.get(Organization.class).getProp("name"));

    TypedProp.Scalar<Organization, CommonStatus> STATUS = 
        TypedProp.scalar(ImmutableType.get(Organization.class).getProp("status"));

    TypedProp.Scalar<Organization, OrganizationType> TYPE = 
        TypedProp.scalar(ImmutableType.get(Organization.class).getProp("type"));

    TypedProp.Scalar<Organization, Boolean> DELETED = 
        TypedProp.scalar(ImmutableType.get(Organization.class).getProp("deleted"));

    TypedProp.Reference<Organization, Organization> PARENT = 
        TypedProp.reference(ImmutableType.get(Organization.class).getProp("parent"));

    /**
     * 组织 ID
     */
    PropExpression.Num<Long> id();

    /**
     * 组织名称
     */
    PropExpression.Str name();

    /**
     * 组织状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    PropExpression.Cmp<CommonStatus> status();

    /**
     * 组织类型
     */
    PropExpression.Cmp<OrganizationType> type();

    /**
     * 逻辑删除
     */
    PropExpression<Boolean> deleted();

    OrganizationTable parent();

    OrganizationTable parent(JoinType joinType);

    PropExpression.Num<Long> parentId();
}
