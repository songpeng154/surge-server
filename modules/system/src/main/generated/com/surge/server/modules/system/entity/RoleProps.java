package com.surge.server.modules.system.entity;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.infra.orm.entity.BaseEntityProps;
import java.lang.Boolean;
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
        type = Role.class
)
@PropsFor(Role.class)
public interface RoleProps extends BaseEntityProps, Selection<Role> {
    TypedProp.Scalar<Role, Long> ID = 
        TypedProp.scalar(ImmutableType.get(Role.class).getProp("id"));

    TypedProp.Scalar<Role, Long> CREATE_BY = 
        TypedProp.scalar(ImmutableType.get(Role.class).getProp("createBy"));

    TypedProp.Scalar<Role, LocalDateTime> CREATE_TIME = 
        TypedProp.scalar(ImmutableType.get(Role.class).getProp("createTime"));

    TypedProp.Scalar<Role, Long> UPDATE_BY = 
        TypedProp.scalar(ImmutableType.get(Role.class).getProp("updateBy"));

    TypedProp.Scalar<Role, LocalDateTime> UPDATE_TIME = 
        TypedProp.scalar(ImmutableType.get(Role.class).getProp("updateTime"));

    TypedProp.Scalar<Role, String> NAME = 
        TypedProp.scalar(ImmutableType.get(Role.class).getProp("name"));

    TypedProp.Scalar<Role, String> CODE = 
        TypedProp.scalar(ImmutableType.get(Role.class).getProp("code"));

    TypedProp.Scalar<Role, CommonStatus> STATUS = 
        TypedProp.scalar(ImmutableType.get(Role.class).getProp("status"));

    TypedProp.Scalar<Role, String> DESCRIPTION = 
        TypedProp.scalar(ImmutableType.get(Role.class).getProp("description"));

    TypedProp.Scalar<Role, Boolean> DELETED = 
        TypedProp.scalar(ImmutableType.get(Role.class).getProp("deleted"));

    TypedProp.ReferenceList<Role, User> USERS = 
        TypedProp.referenceList(ImmutableType.get(Role.class).getProp("users"));

    TypedProp.ReferenceList<Role, Permission> PERMISSIONS = 
        TypedProp.referenceList(ImmutableType.get(Role.class).getProp("permissions"));

    /**
     * 角色 ID
     */
    PropExpression.Num<Long> id();

    /**
     * 角色名称
     */
    PropExpression.Str name();

    /**
     * 角色标识
     */
    PropExpression.Str code();

    /**
     * 角色状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    PropExpression.Cmp<CommonStatus> status();

    /**
     * 描述
     */
    PropExpression.Str description();

    /**
     * 逻辑删除
     */
    PropExpression<Boolean> deleted();

    Predicate users(Function<UserTableEx, Predicate> block);

    Predicate permissions(Function<PermissionTableEx, Predicate> block);
}
