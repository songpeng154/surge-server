package com.surge.server.modules.system.dto;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.common.enums.Gender;
import com.surge.server.infra.translation.annotation.Translator;
import com.surge.server.infra.translation.enums.TranslationType;
import com.surge.server.modules.system.entity.Role;
import com.surge.server.modules.system.entity.RoleDraft;
import com.surge.server.modules.system.entity.RoleFetcher;
import com.surge.server.modules.system.entity.User;
import com.surge.server.modules.system.entity.UserDraft;
import com.surge.server.modules.system.entity.UserFetcher;
import com.surge.server.modules.system.enums.UserStatus;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.babyfish.jimmer.View;
import org.babyfish.jimmer.client.Description;
import org.babyfish.jimmer.impl.util.DtoPropAccessor;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.meta.PropId;
import org.babyfish.jimmer.runtime.ImmutableSpi;
import org.babyfish.jimmer.sql.fetcher.DtoMetadata;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@GeneratedBy(
        file = "<system>/src/main/dto/User.dto"
)
public class UserView implements View<User> {
    public static final DtoMetadata<User, UserView> METADATA = 
        new DtoMetadata<User, UserView>(
            UserFetcher.$
                .createBy()
                .createTime()
                .updateBy()
                .updateTime()
                .account()
                .email()
                .phoneNumber()
                .status()
                .nickname()
                .avatar()
                .gender()
                .roles(TargetOf_roles.METADATA.getFetcher()),
            UserView::new
    );

    private static final DtoPropAccessor ROLES_ACCESSOR = new DtoPropAccessor(
        true,
        new int[] { UserDraft.Producer.SLOT_ROLES },
        DtoPropAccessor.<Role, TargetOf_roles>objectListGetter(TargetOf_roles::new),
        DtoPropAccessor.objectListSetter(TargetOf_roles::toEntity)
    );

    /**
     * 用户 ID
     */
    private Long id;

    private Long createBy;

    private LocalDateTime createTime;

    private Long updateBy;

    private LocalDateTime updateTime;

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
     * 昵称
     */
    private String nickname;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 性别（MALE:男 FEMALE:女 UNKNOWN:未知），默认 UNKNOWN
     */
    private Gender gender;

    /**
     * 角色列表
     */
    private List<TargetOf_roles> roles;

    /**
     * 性别名称
     */
    @Translator(
            type = TranslationType.DICT,
            dictCode = "COMMON:GENDER"
    )
    private String genderName;

    /**
     * 状态名称
     */
    @Translator(
            type = TranslationType.DICT,
            dictCode = "SYS:USER:STATUS"
    )
    private String statusName;

    /**
     * 创建人名称
     */
    @Translator(
            type = TranslationType.USER_ID_TO_NAME
    )
    private String createByName;

    public UserView() {
    }

    public UserView(@NonNull User base) {
        this.id = base.id();
        this.createBy = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(UserDraft.Producer.SLOT_CREATE_BY)) ? base.createBy() : null;
        this.createTime = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(UserDraft.Producer.SLOT_CREATE_TIME)) ? base.createTime() : null;
        this.updateBy = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(UserDraft.Producer.SLOT_UPDATE_BY)) ? base.updateBy() : null;
        this.updateTime = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(UserDraft.Producer.SLOT_UPDATE_TIME)) ? base.updateTime() : null;
        this.account = base.account();
        this.email = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(UserDraft.Producer.SLOT_EMAIL)) ? base.email() : null;
        this.phoneNumber = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(UserDraft.Producer.SLOT_PHONE_NUMBER)) ? base.phoneNumber() : null;
        this.status = base.status();
        this.nickname = base.nickname();
        this.avatar = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(UserDraft.Producer.SLOT_AVATAR)) ? base.avatar() : null;
        this.gender = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(UserDraft.Producer.SLOT_GENDER)) ? base.gender() : null;
        this.roles = ROLES_ACCESSOR.get(base);
    }

    @Description("用户 ID\n")
    public long getId() {
        if (id == null) {
            throw new IllegalStateException("The property \"id\" is not specified");
        }
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    @Nullable
    public Long getCreateBy() {
        return createBy;
    }

    public void setCreateBy(@Nullable Long createBy) {
        this.createBy = createBy;
    }

    @Nullable
    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(@Nullable LocalDateTime createTime) {
        this.createTime = createTime;
    }

    @Nullable
    public Long getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(@Nullable Long updateBy) {
        this.updateBy = updateBy;
    }

    @Nullable
    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(@Nullable LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    @Description("账号\n")
    @NonNull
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
    @NonNull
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
    public String getNickname() {
        if (nickname == null) {
            throw new IllegalStateException("The property \"nickname\" is not specified");
        }
        return nickname;
    }

    public void setNickname(@NonNull String nickname) {
        this.nickname = nickname;
    }

    @Description("头像\n")
    @Nullable
    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(@Nullable String avatar) {
        this.avatar = avatar;
    }

    @Description("性别（MALE:男 FEMALE:女 UNKNOWN:未知），默认 UNKNOWN\n")
    @Nullable
    public Gender getGender() {
        return gender;
    }

    public void setGender(@Nullable Gender gender) {
        this.gender = gender;
    }

    @Description("角色列表\n")
    @NonNull
    public List<TargetOf_roles> getRoles() {
        if (roles == null) {
            throw new IllegalStateException("The property \"roles\" is not specified");
        }
        return roles;
    }

    public void setRoles(@NonNull List<TargetOf_roles> roles) {
        this.roles = roles;
    }

    @Description("性别名称\n")
    @Nullable
    public String getGenderName() {
        return genderName;
    }

    public void setGenderName(@Nullable String genderName) {
        this.genderName = genderName;
    }

    @Description("状态名称\n")
    @Nullable
    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(@Nullable String statusName) {
        this.statusName = statusName;
    }

    @Description("创建人名称\n")
    @Nullable
    public String getCreateByName() {
        return createByName;
    }

    public void setCreateByName(@Nullable String createByName) {
        this.createByName = createByName;
    }

    @Override
    public User toEntity() {
        return UserDraft.$.produce(__draft -> {
            __draft.setId(this.id);
            __draft.setCreateBy(this.createBy);
            __draft.setCreateTime(this.createTime);
            __draft.setUpdateBy(this.updateBy);
            __draft.setUpdateTime(this.updateTime);
            __draft.setAccount(this.account);
            __draft.setEmail(this.email);
            __draft.setPhoneNumber(this.phoneNumber);
            __draft.setStatus(this.status);
            __draft.setNickname(this.nickname);
            __draft.setAvatar(this.avatar);
            __draft.setGender(this.gender);
            ROLES_ACCESSOR.set(__draft, this.roles != null ? this.roles : Collections.emptyList());
        });
    }

    @Override
    public int hashCode() {
        int hash = Long.hashCode(id);
        hash = hash * 31 + Objects.hashCode(createBy);
        hash = hash * 31 + Objects.hashCode(createTime);
        hash = hash * 31 + Objects.hashCode(updateBy);
        hash = hash * 31 + Objects.hashCode(updateTime);
        hash = hash * 31 + Objects.hashCode(account);
        hash = hash * 31 + Objects.hashCode(email);
        hash = hash * 31 + Objects.hashCode(phoneNumber);
        hash = hash * 31 + Objects.hashCode(status);
        hash = hash * 31 + Objects.hashCode(nickname);
        hash = hash * 31 + Objects.hashCode(avatar);
        hash = hash * 31 + Objects.hashCode(gender);
        hash = hash * 31 + Objects.hashCode(roles);
        hash = hash * 31 + Objects.hashCode(genderName);
        hash = hash * 31 + Objects.hashCode(statusName);
        hash = hash * 31 + Objects.hashCode(createByName);
        return hash;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        UserView other = (UserView) o;
        if (!Objects.equals(id, other.id)) {
            return false;
        }
        if (!Objects.equals(createBy, other.createBy)) {
            return false;
        }
        if (!Objects.equals(createTime, other.createTime)) {
            return false;
        }
        if (!Objects.equals(updateBy, other.updateBy)) {
            return false;
        }
        if (!Objects.equals(updateTime, other.updateTime)) {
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
        if (!Objects.equals(nickname, other.nickname)) {
            return false;
        }
        if (!Objects.equals(avatar, other.avatar)) {
            return false;
        }
        if (!Objects.equals(gender, other.gender)) {
            return false;
        }
        if (!Objects.equals(roles, other.roles)) {
            return false;
        }
        if (!Objects.equals(genderName, other.genderName)) {
            return false;
        }
        if (!Objects.equals(statusName, other.statusName)) {
            return false;
        }
        if (!Objects.equals(createByName, other.createByName)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("UserView").append('(');
        builder.append("").append("id=").append(id);
        builder.append(", ").append("createBy=").append(createBy);
        builder.append(", ").append("createTime=").append(createTime);
        builder.append(", ").append("updateBy=").append(updateBy);
        builder.append(", ").append("updateTime=").append(updateTime);
        builder.append(", ").append("account=").append(account);
        builder.append(", ").append("email=").append(email);
        builder.append(", ").append("phoneNumber=").append(phoneNumber);
        builder.append(", ").append("status=").append(status);
        builder.append(", ").append("nickname=").append(nickname);
        builder.append(", ").append("avatar=").append(avatar);
        builder.append(", ").append("gender=").append(gender);
        builder.append(", ").append("roles=").append(roles);
        builder.append(", ").append("genderName=").append(genderName);
        builder.append(", ").append("statusName=").append(statusName);
        builder.append(", ").append("createByName=").append(createByName);
        builder.append(')');
        return builder.toString();
    }

    @GeneratedBy
    public static class TargetOf_roles implements View<Role> {
        public static final DtoMetadata<Role, TargetOf_roles> METADATA = 
            new DtoMetadata<Role, TargetOf_roles>(
                RoleFetcher.$
                    .createBy()
                    .createTime()
                    .updateBy()
                    .updateTime()
                    .name()
                    .code()
                    .status()
                    .description(),
                TargetOf_roles::new
        );

        /**
         * 角色 ID
         */
        private Long id;

        private Long createBy;

        private LocalDateTime createTime;

        private Long updateBy;

        private LocalDateTime updateTime;

        /**
         * 角色名称
         */
        private String name;

        /**
         * 角色标识
         */
        private String code;

        /**
         * 角色状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
         */
        private CommonStatus status;

        /**
         * 描述
         */
        private String description;

        public TargetOf_roles() {
        }

        public TargetOf_roles(@NonNull Role base) {
            this.id = base.id();
            this.createBy = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(RoleDraft.Producer.SLOT_CREATE_BY)) ? base.createBy() : null;
            this.createTime = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(RoleDraft.Producer.SLOT_CREATE_TIME)) ? base.createTime() : null;
            this.updateBy = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(RoleDraft.Producer.SLOT_UPDATE_BY)) ? base.updateBy() : null;
            this.updateTime = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(RoleDraft.Producer.SLOT_UPDATE_TIME)) ? base.updateTime() : null;
            this.name = base.name();
            this.code = base.code();
            this.status = base.status();
            this.description = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(RoleDraft.Producer.SLOT_DESCRIPTION)) ? base.description() : null;
        }

        @Description("角色 ID\n")
        public long getId() {
            if (id == null) {
                throw new IllegalStateException("The property \"id\" is not specified");
            }
            return id;
        }

        public void setId(long id) {
            this.id = id;
        }

        @Nullable
        public Long getCreateBy() {
            return createBy;
        }

        public void setCreateBy(@Nullable Long createBy) {
            this.createBy = createBy;
        }

        @Nullable
        public LocalDateTime getCreateTime() {
            return createTime;
        }

        public void setCreateTime(@Nullable LocalDateTime createTime) {
            this.createTime = createTime;
        }

        @Nullable
        public Long getUpdateBy() {
            return updateBy;
        }

        public void setUpdateBy(@Nullable Long updateBy) {
            this.updateBy = updateBy;
        }

        @Nullable
        public LocalDateTime getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(@Nullable LocalDateTime updateTime) {
            this.updateTime = updateTime;
        }

        @Description("角色名称\n")
        @NonNull
        public String getName() {
            if (name == null) {
                throw new IllegalStateException("The property \"name\" is not specified");
            }
            return name;
        }

        public void setName(@NonNull String name) {
            this.name = name;
        }

        @Description("角色标识\n")
        @NonNull
        public String getCode() {
            if (code == null) {
                throw new IllegalStateException("The property \"code\" is not specified");
            }
            return code;
        }

        public void setCode(@NonNull String code) {
            this.code = code;
        }

        @Description("角色状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED\n")
        @NonNull
        public CommonStatus getStatus() {
            if (status == null) {
                throw new IllegalStateException("The property \"status\" is not specified");
            }
            return status;
        }

        public void setStatus(@NonNull CommonStatus status) {
            this.status = status;
        }

        @Description("描述\n")
        @Nullable
        public String getDescription() {
            return description;
        }

        public void setDescription(@Nullable String description) {
            this.description = description;
        }

        @Override
        public Role toEntity() {
            return RoleDraft.$.produce(__draft -> {
                __draft.setId(this.id);
                __draft.setCreateBy(this.createBy);
                __draft.setCreateTime(this.createTime);
                __draft.setUpdateBy(this.updateBy);
                __draft.setUpdateTime(this.updateTime);
                __draft.setName(this.name);
                __draft.setCode(this.code);
                __draft.setStatus(this.status);
                __draft.setDescription(this.description);
            });
        }

        @Override
        public int hashCode() {
            int hash = Long.hashCode(id);
            hash = hash * 31 + Objects.hashCode(createBy);
            hash = hash * 31 + Objects.hashCode(createTime);
            hash = hash * 31 + Objects.hashCode(updateBy);
            hash = hash * 31 + Objects.hashCode(updateTime);
            hash = hash * 31 + Objects.hashCode(name);
            hash = hash * 31 + Objects.hashCode(code);
            hash = hash * 31 + Objects.hashCode(status);
            hash = hash * 31 + Objects.hashCode(description);
            return hash;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            TargetOf_roles other = (TargetOf_roles) o;
            if (!Objects.equals(id, other.id)) {
                return false;
            }
            if (!Objects.equals(createBy, other.createBy)) {
                return false;
            }
            if (!Objects.equals(createTime, other.createTime)) {
                return false;
            }
            if (!Objects.equals(updateBy, other.updateBy)) {
                return false;
            }
            if (!Objects.equals(updateTime, other.updateTime)) {
                return false;
            }
            if (!Objects.equals(name, other.name)) {
                return false;
            }
            if (!Objects.equals(code, other.code)) {
                return false;
            }
            if (!Objects.equals(status, other.status)) {
                return false;
            }
            if (!Objects.equals(description, other.description)) {
                return false;
            }
            return true;
        }

        @Override
        public String toString() {
            StringBuilder builder = new StringBuilder();
            builder.append("UserView.TargetOf_roles").append('(');
            builder.append("").append("id=").append(id);
            builder.append(", ").append("createBy=").append(createBy);
            builder.append(", ").append("createTime=").append(createTime);
            builder.append(", ").append("updateBy=").append(updateBy);
            builder.append(", ").append("updateTime=").append(updateTime);
            builder.append(", ").append("name=").append(name);
            builder.append(", ").append("code=").append(code);
            builder.append(", ").append("status=").append(status);
            builder.append(", ").append("description=").append(description);
            builder.append(')');
            return builder.toString();
        }
    }
}
