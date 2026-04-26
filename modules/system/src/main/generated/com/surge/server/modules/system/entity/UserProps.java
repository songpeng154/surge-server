package com.surge.server.modules.system.entity;

import com.surge.server.common.enums.Gender;
import com.surge.server.infra.orm.entity.BaseEntityProps;
import com.surge.server.modules.system.enums.UserStatus;
import java.lang.Boolean;
import java.lang.Long;
import java.lang.String;
import java.time.LocalDateTime;
import java.util.function.Function;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.meta.ImmutableType;
import org.babyfish.jimmer.meta.TypedProp;
import org.babyfish.jimmer.sql.JoinType;
import org.babyfish.jimmer.sql.ast.Predicate;
import org.babyfish.jimmer.sql.ast.PropExpression;
import org.babyfish.jimmer.sql.ast.Selection;
import org.babyfish.jimmer.sql.ast.table.PropsFor;

@GeneratedBy(
        type = User.class
)
@PropsFor(User.class)
public interface UserProps extends BaseEntityProps, Selection<User> {
    TypedProp.Scalar<User, Long> ID = 
        TypedProp.scalar(ImmutableType.get(User.class).getProp("id"));

    TypedProp.Scalar<User, Long> CREATE_BY = 
        TypedProp.scalar(ImmutableType.get(User.class).getProp("createBy"));

    TypedProp.Scalar<User, LocalDateTime> CREATE_TIME = 
        TypedProp.scalar(ImmutableType.get(User.class).getProp("createTime"));

    TypedProp.Scalar<User, Long> UPDATE_BY = 
        TypedProp.scalar(ImmutableType.get(User.class).getProp("updateBy"));

    TypedProp.Scalar<User, LocalDateTime> UPDATE_TIME = 
        TypedProp.scalar(ImmutableType.get(User.class).getProp("updateTime"));

    TypedProp.Scalar<User, Long> ORGANIZATION_ID = 
        TypedProp.scalar(ImmutableType.get(User.class).getProp("organizationId"));

    TypedProp.Scalar<User, String> ACCOUNT = 
        TypedProp.scalar(ImmutableType.get(User.class).getProp("account"));

    TypedProp.Scalar<User, String> EMAIL = 
        TypedProp.scalar(ImmutableType.get(User.class).getProp("email"));

    TypedProp.Scalar<User, String> PHONE_NUMBER = 
        TypedProp.scalar(ImmutableType.get(User.class).getProp("phoneNumber"));

    TypedProp.Scalar<User, String> PASSWORD = 
        TypedProp.scalar(ImmutableType.get(User.class).getProp("password"));

    TypedProp.Scalar<User, UserStatus> STATUS = 
        TypedProp.scalar(ImmutableType.get(User.class).getProp("status"));

    TypedProp.Scalar<User, String> NICKNAME = 
        TypedProp.scalar(ImmutableType.get(User.class).getProp("nickname"));

    TypedProp.Scalar<User, String> AVATAR = 
        TypedProp.scalar(ImmutableType.get(User.class).getProp("avatar"));

    TypedProp.Scalar<User, Gender> GENDER = 
        TypedProp.scalar(ImmutableType.get(User.class).getProp("gender"));

    TypedProp.Scalar<User, Boolean> DELETED = 
        TypedProp.scalar(ImmutableType.get(User.class).getProp("deleted"));

    TypedProp.Reference<User, Organization> ORGANIZATION = 
        TypedProp.reference(ImmutableType.get(User.class).getProp("organization"));

    TypedProp.ReferenceList<User, Role> ROLES = 
        TypedProp.referenceList(ImmutableType.get(User.class).getProp("roles"));

    /**
     * 用户 ID
     */
    PropExpression.Num<Long> id();

    /**
     * 账号
     */
    PropExpression.Str account();

    /**
     * 邮箱
     */
    PropExpression.Str email();

    /**
     * 手机号
     */
    PropExpression.Str phoneNumber();

    /**
     * 密码
     */
    PropExpression.Str password();

    /**
     * 用户状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    PropExpression.Cmp<UserStatus> status();

    /**
     * 昵称
     */
    PropExpression.Str nickname();

    /**
     * 头像
     */
    PropExpression.Str avatar();

    /**
     * 性别（MALE:男 FEMALE:女 UNKNOWN:未知），默认 UNKNOWN
     */
    PropExpression.Cmp<Gender> gender();

    /**
     * 逻辑删除
     */
    PropExpression<Boolean> deleted();

    /**
     * 组织
     */
    OrganizationTable organization();

    /**
     * 组织
     */
    OrganizationTable organization(JoinType joinType);

    PropExpression.Num<Long> organizationId();

    Predicate roles(Function<RoleTableEx, Predicate> block);
}
