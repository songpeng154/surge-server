package com.surge.server.modules.system.dto;

import com.surge.server.common.enums.Gender;
import com.surge.server.modules.system.entity.User;
import com.surge.server.modules.system.entity.UserProps;
import com.surge.server.modules.system.entity.UserTable;
import com.surge.server.modules.system.enums.UserStatus;
import java.lang.Class;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.babyfish.jimmer.client.Description;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.meta.ImmutableProp;
import org.babyfish.jimmer.sql.ast.query.specification.JSpecification;
import org.babyfish.jimmer.sql.ast.query.specification.PredicateApplier;
import org.babyfish.jimmer.sql.ast.query.specification.SpecificationArgs;
import org.jspecify.annotations.Nullable;

@GeneratedBy(
        file = "<system>/src/main/dto/User.dto"
)
public class UserSpec implements JSpecification<User, UserTable> {
    /**
     * 组织 ID
     */
    private Long organizationId;

    /**
     * 账号
     */
    private String account;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 手机号
     */
    private String phoneNumber;

    /**
     * 用户状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    private UserStatus status;

    /**
     * 性别（MALE:男 FEMALE:女 UNKNOWN:未知），默认 UNKNOWN
     */
    private Gender gender;

    /**
     * 昵称
     */
    private String nickname;

    public UserSpec() {
    }

    @Description("组织 ID\n")
    @Nullable
    public Long getOrganizationId() {
        return organizationId;
    }

    public void setOrganizationId(@Nullable Long organizationId) {
        this.organizationId = organizationId;
    }

    @Description("账号\n")
    @Nullable
    public String getAccount() {
        return account;
    }

    public void setAccount(@Nullable String account) {
        this.account = account;
    }

    @Description("邮箱\n")
    @Nullable
    public String getEmail() {
        return email;
    }

    public void setEmail(@Nullable String email) {
        this.email = email;
    }

    @Description("手机号\n")
    @Nullable
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(@Nullable String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Description("用户状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED\n")
    @Nullable
    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(@Nullable UserStatus status) {
        this.status = status;
    }

    @Description("性别（MALE:男 FEMALE:女 UNKNOWN:未知），默认 UNKNOWN\n")
    @Nullable
    public Gender getGender() {
        return gender;
    }

    public void setGender(@Nullable Gender gender) {
        this.gender = gender;
    }

    @Description("昵称\n")
    @Nullable
    public String getNickname() {
        return nickname;
    }

    public void setNickname(@Nullable String nickname) {
        this.nickname = nickname;
    }

    @Override
    public Class<User> entityType() {
        return User.class;
    }

    @Override
    public void applyTo(SpecificationArgs<User, UserTable> args) {
        PredicateApplier __applier = args.getApplier();
        __applier.eq(new ImmutableProp[] { UserProps.ORGANIZATION_ID.unwrap() }, this.getOrganizationId());
        __applier.eq(new ImmutableProp[] { UserProps.ACCOUNT.unwrap() }, this.getAccount());
        __applier.eq(new ImmutableProp[] { UserProps.EMAIL.unwrap() }, this.getEmail());
        __applier.eq(new ImmutableProp[] { UserProps.PHONE_NUMBER.unwrap() }, this.getPhoneNumber());
        __applier.eq(new ImmutableProp[] { UserProps.STATUS.unwrap() }, this.getStatus());
        __applier.eq(new ImmutableProp[] { UserProps.GENDER.unwrap() }, this.getGender());
        __applier.like(new ImmutableProp[] { UserProps.NICKNAME.unwrap() }, this.getNickname(), true, false, false);
    }

    @Override
    public int hashCode() {
        int hash = Objects.hashCode(organizationId);
        hash = hash * 31 + Objects.hashCode(account);
        hash = hash * 31 + Objects.hashCode(email);
        hash = hash * 31 + Objects.hashCode(phoneNumber);
        hash = hash * 31 + Objects.hashCode(status);
        hash = hash * 31 + Objects.hashCode(gender);
        hash = hash * 31 + Objects.hashCode(nickname);
        return hash;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        UserSpec other = (UserSpec) o;
        if (!Objects.equals(organizationId, other.organizationId)) {
            return false;
        }
        if (!Objects.equals(account, other.account)) {
            return false;
        }
        if (!Objects.equals(email, other.email)) {
            return false;
        }
        if (!Objects.equals(phoneNumber, other.phoneNumber)) {
            return false;
        }
        if (!Objects.equals(status, other.status)) {
            return false;
        }
        if (!Objects.equals(gender, other.gender)) {
            return false;
        }
        if (!Objects.equals(nickname, other.nickname)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("UserSpec").append('(');
        builder.append("").append("organizationId=").append(organizationId);
        builder.append(", ").append("account=").append(account);
        builder.append(", ").append("email=").append(email);
        builder.append(", ").append("phoneNumber=").append(phoneNumber);
        builder.append(", ").append("status=").append(status);
        builder.append(", ").append("gender=").append(gender);
        builder.append(", ").append("nickname=").append(nickname);
        builder.append(')');
        return builder.toString();
    }
}
