package com.surge.server.modules.system.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.surge.server.common.constant.RegexConstant;
import com.surge.server.common.enums.Gender;
import com.surge.server.modules.system.entity.Organization;
import com.surge.server.modules.system.entity.Role;
import com.surge.server.modules.system.entity.User;
import com.surge.server.modules.system.entity.UserDraft;
import com.surge.server.modules.system.entity.UserFetcher;
import com.surge.server.modules.system.entity.UserProps;
import com.surge.server.modules.system.enums.UserStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.babyfish.jimmer.Input;
import org.babyfish.jimmer.client.Description;
import org.babyfish.jimmer.impl.util.DtoPropAccessor;
import org.babyfish.jimmer.internal.FixedInputField;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.meta.PropId;
import org.babyfish.jimmer.runtime.ImmutableSpi;
import org.babyfish.jimmer.sql.fetcher.DtoMetadata;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@GeneratedBy(
        file = "<system>/src/main/dto/User.dto"
)
@JsonDeserialize(
        builder = UserSaveDto.Builder.class
)
public class UserSaveDto implements Input<User> {
    public static final DtoMetadata<User, UserSaveDto> METADATA = 
        new DtoMetadata<User, UserSaveDto>(
            UserFetcher.$
                .account()
                .email()
                .phoneNumber()
                .password()
                .gender()
                .avatar()
                .status()
                .nickname()
                .roles()
                .organization(),
            UserSaveDto::new
    );

    private static final DtoPropAccessor ROLE_IDS_ACCESSOR = new DtoPropAccessor(
        false,
        new int[] { UserDraft.Producer.SLOT_ROLES },
        DtoPropAccessor.idListGetter(Role.class, UserProps.ROLES.unwrap().getAssociatedIdConverter(false)),
        DtoPropAccessor.idListSetter(Role.class, UserProps.ROLES.unwrap().getAssociatedIdConverter(false))
    );

    private static final DtoPropAccessor ORGANIZATION_ID_ACCESSOR = new DtoPropAccessor(
        true,
        new int[] { UserDraft.Producer.SLOT_ORGANIZATION },
        DtoPropAccessor.idReferenceGetter(Organization.class, UserProps.ORGANIZATION.unwrap().getAssociatedIdConverter(false)),
        DtoPropAccessor.idReferenceSetter(Organization.class, UserProps.ORGANIZATION.unwrap().getAssociatedIdConverter(false))
    );

    /**
     * 账号
     */
    @FixedInputField
    @NotNull
    @Pattern(
            regexp = RegexConstant.ACCOUNT_REGEX,
            message = "账号必须是8-16位的数字或字母组合"
    )
    private String account;

    /**
     * 邮箱
     */
    @Email
    private String email;

    /**
     * 手机号
     */
    @Pattern(
            regexp = RegexConstant.PHONE_REGEX,
            message = "手机号码格式错误"
    )
    private String phoneNumber;

    /**
     * 密码
     */
    @FixedInputField
    @NotNull
    private String password;

    /**
     * 性别（MALE:男 FEMALE:女 UNKNOWN:未知），默认 UNKNOWN
     */
    private Gender gender;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 用户状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    @FixedInputField
    @NotNull
    private UserStatus status;

    /**
     * 昵称
     */
    @FixedInputField
    @NotNull
    @Pattern(
            regexp = RegexConstant.NICKNAME_REGEX,
            message = "昵称必须是2-8位的数字或字母组合"
    )
    private String nickname;

    /**
     * 角色 ID 列表
     */
    private List<Long> roleIds;

    /**
     * 组织 ID
     */
    @FixedInputField
    private Long organizationId;

    public UserSaveDto() {
    }

    public UserSaveDto(@NonNull User base) {
        this.account = base.account();
        this.email = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(UserDraft.Producer.SLOT_EMAIL)) ? base.email() : null;
        this.phoneNumber = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(UserDraft.Producer.SLOT_PHONE_NUMBER)) ? base.phoneNumber() : null;
        this.password = base.password();
        this.gender = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(UserDraft.Producer.SLOT_GENDER)) ? base.gender() : null;
        this.avatar = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(UserDraft.Producer.SLOT_AVATAR)) ? base.avatar() : null;
        this.status = base.status();
        this.nickname = base.nickname();
        this.roleIds = ROLE_IDS_ACCESSOR.get(base);
        this.organizationId = ORGANIZATION_ID_ACCESSOR.get(base);
    }

    @Description("账号\n")
    @NonNull
    @NotNull
    @Pattern(
            regexp = RegexConstant.ACCOUNT_REGEX,
            message = "账号必须是8-16位的数字或字母组合"
    )
    public String getAccount() {
        if (account == null) {
            throw new IllegalStateException("The property \"account\" is not specified");
        }
        return account;
    }

    public void setAccount(@NonNull String account) {
        this.account = account;
    }

    @Description("邮箱\n")
    @Nullable
    @Email
    public String getEmail() {
        return email;
    }

    public void setEmail(@Nullable String email) {
        this.email = email;
    }

    @Description("手机号\n")
    @Nullable
    @Pattern(
            regexp = RegexConstant.PHONE_REGEX,
            message = "手机号码格式错误"
    )
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(@Nullable String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Description("密码\n")
    @NonNull
    @NotNull
    public String getPassword() {
        if (password == null) {
            throw new IllegalStateException("The property \"password\" is not specified");
        }
        return password;
    }

    public void setPassword(@NonNull String password) {
        this.password = password;
    }

    @Description("性别（MALE:男 FEMALE:女 UNKNOWN:未知），默认 UNKNOWN\n")
    @Nullable
    public Gender getGender() {
        return gender;
    }

    public void setGender(@Nullable Gender gender) {
        this.gender = gender;
    }

    @Description("头像\n")
    @Nullable
    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(@Nullable String avatar) {
        this.avatar = avatar;
    }

    @Description("用户状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED\n")
    @NonNull
    @NotNull
    public UserStatus getStatus() {
        if (status == null) {
            throw new IllegalStateException("The property \"status\" is not specified");
        }
        return status;
    }

    public void setStatus(@NonNull UserStatus status) {
        this.status = status;
    }

    @Description("昵称\n")
    @NonNull
    @NotNull
    @Pattern(
            regexp = RegexConstant.NICKNAME_REGEX,
            message = "昵称必须是2-8位的数字或字母组合"
    )
    public String getNickname() {
        if (nickname == null) {
            throw new IllegalStateException("The property \"nickname\" is not specified");
        }
        return nickname;
    }

    public void setNickname(@NonNull String nickname) {
        this.nickname = nickname;
    }

    @Description("角色 ID 列表\n")
    @Nullable
    public List<Long> getRoleIds() {
        return roleIds;
    }

    public void setRoleIds(@Nullable List<Long> roleIds) {
        this.roleIds = roleIds;
    }

    @Description("组织 ID\n")
    public long getOrganizationId() {
        if (organizationId == null) {
            throw new IllegalStateException("The property \"organizationId\" is not specified");
        }
        return organizationId;
    }

    public void setOrganizationId(long organizationId) {
        this.organizationId = organizationId;
    }

    @Override
    public User toEntity() {
        return toEntityById(null);
    }

    public User toEntityById(@Nullable Long id) {
        return UserDraft.$.produce(__draft -> {
            __draft.setAccount(this.account);
            __draft.setEmail(this.email);
            __draft.setPhoneNumber(this.phoneNumber);
            __draft.setPassword(this.password);
            __draft.setGender(this.gender);
            __draft.setAvatar(this.avatar);
            __draft.setStatus(this.status);
            __draft.setNickname(this.nickname);
            ROLE_IDS_ACCESSOR.set(__draft, this.roleIds != null ? this.roleIds : Collections.emptyList());
            ORGANIZATION_ID_ACCESSOR.set(__draft, this.organizationId);
            if (id != null) {
                __draft.setId(id);
            }
        });
    }

    @Override
    public int hashCode() {
        int hash = Objects.hashCode(account);
        hash = hash * 31 + Objects.hashCode(email);
        hash = hash * 31 + Objects.hashCode(phoneNumber);
        hash = hash * 31 + Objects.hashCode(password);
        hash = hash * 31 + Objects.hashCode(gender);
        hash = hash * 31 + Objects.hashCode(avatar);
        hash = hash * 31 + Objects.hashCode(status);
        hash = hash * 31 + Objects.hashCode(nickname);
        hash = hash * 31 + Objects.hashCode(roleIds);
        hash = hash * 31 + Long.hashCode(organizationId);
        return hash;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        UserSaveDto other = (UserSaveDto) o;
        if (!Objects.equals(account, other.account)) {
            return false;
        }
        if (!Objects.equals(email, other.email)) {
            return false;
        }
        if (!Objects.equals(phoneNumber, other.phoneNumber)) {
            return false;
        }
        if (!Objects.equals(password, other.password)) {
            return false;
        }
        if (!Objects.equals(gender, other.gender)) {
            return false;
        }
        if (!Objects.equals(avatar, other.avatar)) {
            return false;
        }
        if (!Objects.equals(status, other.status)) {
            return false;
        }
        if (!Objects.equals(nickname, other.nickname)) {
            return false;
        }
        if (!Objects.equals(roleIds, other.roleIds)) {
            return false;
        }
        if (!Objects.equals(organizationId, other.organizationId)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("UserSaveDto").append('(');
        builder.append("").append("account=").append(account);
        builder.append(", ").append("email=").append(email);
        builder.append(", ").append("phoneNumber=").append(phoneNumber);
        builder.append(", ").append("password=").append(password);
        builder.append(", ").append("gender=").append(gender);
        builder.append(", ").append("avatar=").append(avatar);
        builder.append(", ").append("status=").append(status);
        builder.append(", ").append("nickname=").append(nickname);
        builder.append(", ").append("roleIds=").append(roleIds);
        builder.append(", ").append("organizationId=").append(organizationId);
        builder.append(')');
        return builder.toString();
    }

    @JsonPOJOBuilder(
            withPrefix = ""
    )
    public static class Builder {
        private String account;

        private String email;

        private String phoneNumber;

        private String password;

        private Gender gender;

        private String avatar;

        private UserStatus status;

        private String nickname;

        private List<Long> roleIds;

        private Long organizationId;

        public Builder account(String account) {
            this.account = Objects.requireNonNull(account, "The property \"account\" cannot be null");
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder phoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public Builder password(String password) {
            this.password = Objects.requireNonNull(password, "The property \"password\" cannot be null");
            return this;
        }

        public Builder gender(Gender gender) {
            this.gender = gender;
            return this;
        }

        public Builder avatar(String avatar) {
            this.avatar = avatar;
            return this;
        }

        public Builder status(UserStatus status) {
            this.status = Objects.requireNonNull(status, "The property \"status\" cannot be null");
            return this;
        }

        public Builder nickname(String nickname) {
            this.nickname = Objects.requireNonNull(nickname, "The property \"nickname\" cannot be null");
            return this;
        }

        public Builder roleIds(List<Long> roleIds) {
            this.roleIds = roleIds;
            return this;
        }

        public Builder organizationId(long organizationId) {
            this.organizationId = Objects.requireNonNull(organizationId, "The property \"organizationId\" cannot be null");
            return this;
        }

        public UserSaveDto build() {
            UserSaveDto _input = new UserSaveDto();
            if (account == null) {
                throw Input.unknownNonNullProperty(UserSaveDto.class, "account");
            }
            _input.setAccount(account);
            _input.setEmail(email);
            _input.setPhoneNumber(phoneNumber);
            if (password == null) {
                throw Input.unknownNonNullProperty(UserSaveDto.class, "password");
            }
            _input.setPassword(password);
            _input.setGender(gender);
            _input.setAvatar(avatar);
            if (status == null) {
                throw Input.unknownNonNullProperty(UserSaveDto.class, "status");
            }
            _input.setStatus(status);
            if (nickname == null) {
                throw Input.unknownNonNullProperty(UserSaveDto.class, "nickname");
            }
            _input.setNickname(nickname);
            _input.setRoleIds(roleIds);
            if (organizationId == null) {
                throw Input.unknownNonNullProperty(UserSaveDto.class, "organizationId");
            }
            _input.setOrganizationId(organizationId);
            return _input;
        }
    }
}
