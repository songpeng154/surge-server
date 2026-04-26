package com.surge.server.modules.system.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.surge.server.common.enums.Gender;
import com.surge.server.infra.orm.entity.BaseEntityDraft;
import com.surge.server.modules.system.enums.UserStatus;
import jakarta.annotation.Nullable;
import java.io.Serializable;
import java.lang.Boolean;
import java.lang.CloneNotSupportedException;
import java.lang.Cloneable;
import java.lang.IllegalArgumentException;
import java.lang.IllegalStateException;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.lang.System;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.babyfish.jimmer.CircularReferenceException;
import org.babyfish.jimmer.DraftConsumer;
import org.babyfish.jimmer.ImmutableObjects;
import org.babyfish.jimmer.UnloadedException;
import org.babyfish.jimmer.client.Description;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.jackson.ImmutableModuleRequiredException;
import org.babyfish.jimmer.lang.OldChain;
import org.babyfish.jimmer.meta.ImmutablePropCategory;
import org.babyfish.jimmer.meta.ImmutableType;
import org.babyfish.jimmer.meta.PropId;
import org.babyfish.jimmer.runtime.DraftContext;
import org.babyfish.jimmer.runtime.DraftSpi;
import org.babyfish.jimmer.runtime.ImmutableSpi;
import org.babyfish.jimmer.runtime.Internal;
import org.babyfish.jimmer.runtime.NonSharedList;
import org.babyfish.jimmer.runtime.Visibility;
import org.babyfish.jimmer.sql.ManyToMany;
import org.babyfish.jimmer.sql.ManyToOne;
import org.jspecify.annotations.NonNull;

@GeneratedBy(
        type = User.class
)
public interface UserDraft extends User, BaseEntityDraft {
    UserDraft.Producer $ = Producer.INSTANCE;

    /**
     * 用户 ID
     */
    @OldChain
    UserDraft setId(long id);

    @OldChain
    UserDraft setCreateBy(Long createBy);

    @OldChain
    UserDraft setCreateTime(LocalDateTime createTime);

    @OldChain
    UserDraft setUpdateBy(Long updateBy);

    @OldChain
    UserDraft setUpdateTime(LocalDateTime updateTime);

    /**
     * 组织 ID
     */
    @OldChain
    UserDraft setOrganizationId(long organizationId);

    /**
     * 账号
     */
    @OldChain
    UserDraft setAccount(String account);

    /**
     * 邮箱
     */
    @OldChain
    UserDraft setEmail(String email);

    /**
     * 手机号
     */
    @OldChain
    UserDraft setPhoneNumber(String phoneNumber);

    /**
     * 密码
     */
    @OldChain
    UserDraft setPassword(String password);

    /**
     * 用户状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    @OldChain
    UserDraft setStatus(UserStatus status);

    /**
     * 昵称
     */
    @OldChain
    UserDraft setNickname(String nickname);

    /**
     * 头像
     */
    @OldChain
    UserDraft setAvatar(String avatar);

    /**
     * 性别（MALE:男 FEMALE:女 UNKNOWN:未知），默认 UNKNOWN
     */
    @OldChain
    UserDraft setGender(Gender gender);

    /**
     * 逻辑删除
     */
    @OldChain
    UserDraft setDeleted(boolean deleted);

    OrganizationDraft organization();

    OrganizationDraft organization(boolean autoCreate);

    /**
     * 组织
     */
    @OldChain
    UserDraft setOrganization(Organization organization);

    @OldChain
    UserDraft applyOrganization(DraftConsumer<OrganizationDraft> block);

    @OldChain
    UserDraft applyOrganization(Organization base, DraftConsumer<OrganizationDraft> block);

    List<RoleDraft> roles(boolean autoCreate);

    /**
     * 角色列表
     */
    @OldChain
    UserDraft setRoles(List<Role> roles);

    @OldChain
    UserDraft addIntoRoles(DraftConsumer<RoleDraft> block);

    @OldChain
    UserDraft addIntoRoles(Role base, DraftConsumer<RoleDraft> block);

    @GeneratedBy(
            type = User.class
    )
    class Producer {
        static final Producer INSTANCE = new Producer();

        public static final int SLOT_ID = 4;

        public static final int SLOT_CREATE_BY = 0;

        public static final int SLOT_CREATE_TIME = 1;

        public static final int SLOT_UPDATE_BY = 2;

        public static final int SLOT_UPDATE_TIME = 3;

        public static final int SLOT_ORGANIZATION_ID = 5;

        public static final int SLOT_ACCOUNT = 6;

        public static final int SLOT_EMAIL = 7;

        public static final int SLOT_PHONE_NUMBER = 8;

        public static final int SLOT_PASSWORD = 9;

        public static final int SLOT_STATUS = 10;

        public static final int SLOT_NICKNAME = 11;

        public static final int SLOT_AVATAR = 12;

        public static final int SLOT_GENDER = 13;

        public static final int SLOT_DELETED = 14;

        public static final int SLOT_ORGANIZATION = 15;

        public static final int SLOT_ROLES = 16;

        public static final ImmutableType TYPE = ImmutableType
            .newBuilder(
                "0.10.6",
                User.class,
                Collections.singleton(BaseEntityDraft.Producer.TYPE),
                (ctx, base) -> new DraftImpl(ctx, (User)base)
            )
            .redefine("createBy", SLOT_CREATE_BY)
            .redefine("createTime", SLOT_CREATE_TIME)
            .redefine("updateBy", SLOT_UPDATE_BY)
            .redefine("updateTime", SLOT_UPDATE_TIME)
            .id(SLOT_ID, "id", long.class)
            .add(SLOT_ORGANIZATION_ID, "organizationId", ImmutablePropCategory.SCALAR, long.class, false)
            .key(SLOT_ACCOUNT, "account", String.class, false)
            .key(SLOT_EMAIL, "email", String.class, true)
            .key(SLOT_PHONE_NUMBER, "phoneNumber", String.class, true)
            .add(SLOT_PASSWORD, "password", ImmutablePropCategory.SCALAR, String.class, false)
            .add(SLOT_STATUS, "status", ImmutablePropCategory.SCALAR, UserStatus.class, false)
            .add(SLOT_NICKNAME, "nickname", ImmutablePropCategory.SCALAR, String.class, false)
            .add(SLOT_AVATAR, "avatar", ImmutablePropCategory.SCALAR, String.class, true)
            .add(SLOT_GENDER, "gender", ImmutablePropCategory.SCALAR, Gender.class, true)
            .logicalDeleted(SLOT_DELETED, "deleted", boolean.class, false)
            .add(SLOT_ORGANIZATION, "organization", ManyToOne.class, Organization.class, false)
            .add(SLOT_ROLES, "roles", ManyToMany.class, Role.class, false)
            .build();

        private Producer() {
        }

        public User produce(DraftConsumer<UserDraft> block) {
            return (User)Internal.produce(TYPE, null, block);
        }

        public User produce(User base, DraftConsumer<UserDraft> block) {
            return (User)Internal.produce(TYPE, base, block);
        }

        public User produce(boolean resolveImmediately, DraftConsumer<UserDraft> block) {
            return (User)Internal.produce(TYPE, null, resolveImmediately, block);
        }

        public User produce(User base, boolean resolveImmediately, DraftConsumer<UserDraft> block) {
            return (User)Internal.produce(TYPE, base, resolveImmediately, block);
        }

        /**
         * Class, not interface, for free-marker
         */
        @GeneratedBy(
                type = User.class
        )
        @JsonPropertyOrder({"dummyPropForJacksonError__", "createBy", "createTime", "updateBy", "updateTime", "id", "organizationId", "account", "email", "phoneNumber", "password", "status", "nickname", "avatar", "gender", "deleted", "organization", "roles"})
        public abstract static class Implementor implements User, ImmutableSpi {
            @Override
            public final Object __get(PropId prop) {
                int __propIndex = prop.asIndex();
                switch (__propIndex) {
                    case -1:
                    		return __get(prop.asName());
                    case SLOT_CREATE_BY:
                    		return createBy();
                    case SLOT_CREATE_TIME:
                    		return createTime();
                    case SLOT_UPDATE_BY:
                    		return updateBy();
                    case SLOT_UPDATE_TIME:
                    		return updateTime();
                    case SLOT_ID:
                    		return (Long)id();
                    case SLOT_ORGANIZATION_ID:
                    		return (Long)organizationId();
                    case SLOT_ACCOUNT:
                    		return account();
                    case SLOT_EMAIL:
                    		return email();
                    case SLOT_PHONE_NUMBER:
                    		return phoneNumber();
                    case SLOT_PASSWORD:
                    		return password();
                    case SLOT_STATUS:
                    		return status();
                    case SLOT_NICKNAME:
                    		return nickname();
                    case SLOT_AVATAR:
                    		return avatar();
                    case SLOT_GENDER:
                    		return gender();
                    case SLOT_DELETED:
                    		return (Boolean)deleted();
                    case SLOT_ORGANIZATION:
                    		return organization();
                    case SLOT_ROLES:
                    		return roles();
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.User\": \"" + prop + "\"");
                }
            }

            @Override
            public final Object __get(String prop) {
                switch (prop) {
                    case "createBy":
                    		return createBy();
                    case "createTime":
                    		return createTime();
                    case "updateBy":
                    		return updateBy();
                    case "updateTime":
                    		return updateTime();
                    case "id":
                    		return (Long)id();
                    case "organizationId":
                    		return (Long)organizationId();
                    case "account":
                    		return account();
                    case "email":
                    		return email();
                    case "phoneNumber":
                    		return phoneNumber();
                    case "password":
                    		return password();
                    case "status":
                    		return status();
                    case "nickname":
                    		return nickname();
                    case "avatar":
                    		return avatar();
                    case "gender":
                    		return gender();
                    case "deleted":
                    		return (Boolean)deleted();
                    case "organization":
                    		return organization();
                    case "roles":
                    		return roles();
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.User\": \"" + prop + "\"");
                }
            }

            public final long getId() {
                return id();
            }

            @Nullable
            public final Long getCreateBy() {
                return createBy();
            }

            @Nullable
            public final LocalDateTime getCreateTime() {
                return createTime();
            }

            @Nullable
            public final Long getUpdateBy() {
                return updateBy();
            }

            @Nullable
            public final LocalDateTime getUpdateTime() {
                return updateTime();
            }

            public final long getOrganizationId() {
                return organizationId();
            }

            public final String getAccount() {
                return account();
            }

            @Nullable
            public final String getEmail() {
                return email();
            }

            @Nullable
            public final String getPhoneNumber() {
                return phoneNumber();
            }

            public final String getPassword() {
                return password();
            }

            public final UserStatus getStatus() {
                return status();
            }

            public final String getNickname() {
                return nickname();
            }

            @Nullable
            public final String getAvatar() {
                return avatar();
            }

            @Nullable
            public final Gender getGender() {
                return gender();
            }

            public final boolean isDeleted() {
                return deleted();
            }

            public final Organization getOrganization() {
                return organization();
            }

            public final List<Role> getRoles() {
                return roles();
            }

            @Override
            public final ImmutableType __type() {
                return TYPE;
            }

            public final int getDummyPropForJacksonError__() {
                throw new ImmutableModuleRequiredException();
            }
        }

        @GeneratedBy(
                type = User.class
        )
        private static class Impl extends Implementor implements Cloneable, Serializable {
            private Visibility __visibility;

            long __idValue;

            boolean __idLoaded = false;

            Long __createByValue;

            boolean __createByLoaded = false;

            LocalDateTime __createTimeValue;

            boolean __createTimeLoaded = false;

            Long __updateByValue;

            boolean __updateByLoaded = false;

            LocalDateTime __updateTimeValue;

            boolean __updateTimeLoaded = false;

            String __accountValue;

            String __emailValue;

            boolean __emailLoaded = false;

            String __phoneNumberValue;

            boolean __phoneNumberLoaded = false;

            String __passwordValue;

            UserStatus __statusValue;

            String __nicknameValue;

            String __avatarValue;

            boolean __avatarLoaded = false;

            Gender __genderValue;

            boolean __genderLoaded = false;

            boolean __deletedValue;

            boolean __deletedLoaded = false;

            Organization __organizationValue;

            NonSharedList<Role> __rolesValue;

            Impl() {
                __visibility = Visibility.of(17);
                __visibility.show(SLOT_ORGANIZATION_ID, false);
            }

            @Override
            @JsonIgnore
            @Description("用户 ID")
            public long id() {
                if (!__idLoaded) {
                    throw new UnloadedException(User.class, "id");
                }
                return __idValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public Long createBy() {
                if (!__createByLoaded) {
                    throw new UnloadedException(User.class, "createBy");
                }
                return __createByValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public LocalDateTime createTime() {
                if (!__createTimeLoaded) {
                    throw new UnloadedException(User.class, "createTime");
                }
                return __createTimeValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public Long updateBy() {
                if (!__updateByLoaded) {
                    throw new UnloadedException(User.class, "updateBy");
                }
                return __updateByValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public LocalDateTime updateTime() {
                if (!__updateTimeLoaded) {
                    throw new UnloadedException(User.class, "updateTime");
                }
                return __updateTimeValue;
            }

            @Override
            @JsonIgnore
            @Description("组织 ID")
            public long organizationId() {
                Organization __target = organization();
                return __target.id();
            }

            @Override
            @JsonIgnore
            @Description("账号")
            public String account() {
                if (__accountValue == null) {
                    throw new UnloadedException(User.class, "account");
                }
                return __accountValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            @Description("邮箱")
            public String email() {
                if (!__emailLoaded) {
                    throw new UnloadedException(User.class, "email");
                }
                return __emailValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            @Description("手机号")
            public String phoneNumber() {
                if (!__phoneNumberLoaded) {
                    throw new UnloadedException(User.class, "phoneNumber");
                }
                return __phoneNumberValue;
            }

            @Override
            @JsonIgnore
            @Description("密码")
            public String password() {
                if (__passwordValue == null) {
                    throw new UnloadedException(User.class, "password");
                }
                return __passwordValue;
            }

            @Override
            @JsonIgnore
            @Description("用户状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED")
            public UserStatus status() {
                if (__statusValue == null) {
                    throw new UnloadedException(User.class, "status");
                }
                return __statusValue;
            }

            @Override
            @JsonIgnore
            @Description("昵称")
            public String nickname() {
                if (__nicknameValue == null) {
                    throw new UnloadedException(User.class, "nickname");
                }
                return __nicknameValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            @Description("头像")
            public String avatar() {
                if (!__avatarLoaded) {
                    throw new UnloadedException(User.class, "avatar");
                }
                return __avatarValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            @Description("性别（MALE:男 FEMALE:女 UNKNOWN:未知），默认 UNKNOWN")
            public Gender gender() {
                if (!__genderLoaded) {
                    throw new UnloadedException(User.class, "gender");
                }
                return __genderValue;
            }

            @Override
            @JsonIgnore
            @Description("逻辑删除")
            public boolean deleted() {
                if (!__deletedLoaded) {
                    throw new UnloadedException(User.class, "deleted");
                }
                return __deletedValue;
            }

            @Override
            @JsonIgnore
            @Description("组织")
            public Organization organization() {
                if (__organizationValue == null) {
                    throw new UnloadedException(User.class, "organization");
                }
                return __organizationValue;
            }

            @Override
            @JsonIgnore
            @Description("角色列表")
            public List<Role> roles() {
                if (__rolesValue == null) {
                    throw new UnloadedException(User.class, "roles");
                }
                return __rolesValue;
            }

            @Override
            public Impl clone() {
                try {
                    Impl copy = (Impl) super.clone();
                    Visibility originalVisibility = this.__visibility;
                    if (originalVisibility != null) {
                        Visibility newVisibility = Visibility.of(17);
                        for (int propId = 0; propId < 17; propId++) {
                            newVisibility.show(propId, originalVisibility.visible(propId));
                        }
                        copy.__visibility = newVisibility;
                    } else {
                        copy.__visibility = null;
                    }
                    return copy;
                } catch(CloneNotSupportedException ex) {
                    throw new AssertionError(ex);
                }
            }

            @Override
            public boolean __isLoaded(PropId prop) {
                int __propIndex = prop.asIndex();
                switch (__propIndex) {
                    case -1:
                    		return __isLoaded(prop.asName());
                    case SLOT_CREATE_BY:
                    		return __createByLoaded;
                    case SLOT_CREATE_TIME:
                    		return __createTimeLoaded;
                    case SLOT_UPDATE_BY:
                    		return __updateByLoaded;
                    case SLOT_UPDATE_TIME:
                    		return __updateTimeLoaded;
                    case SLOT_ID:
                    		return __idLoaded;
                    case SLOT_ORGANIZATION_ID:
                    		return __isLoaded(PropId.byIndex(SLOT_ORGANIZATION)) && (organization() == null || 
                            	((ImmutableSpi)organization()).__isLoaded(PropId.byIndex(OrganizationDraft.Producer.SLOT_ID)));
                    case SLOT_ACCOUNT:
                    		return __accountValue != null;
                    case SLOT_EMAIL:
                    		return __emailLoaded;
                    case SLOT_PHONE_NUMBER:
                    		return __phoneNumberLoaded;
                    case SLOT_PASSWORD:
                    		return __passwordValue != null;
                    case SLOT_STATUS:
                    		return __statusValue != null;
                    case SLOT_NICKNAME:
                    		return __nicknameValue != null;
                    case SLOT_AVATAR:
                    		return __avatarLoaded;
                    case SLOT_GENDER:
                    		return __genderLoaded;
                    case SLOT_DELETED:
                    		return __deletedLoaded;
                    case SLOT_ORGANIZATION:
                    		return __organizationValue != null;
                    case SLOT_ROLES:
                    		return __rolesValue != null;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.User\": \"" + prop + "\"");
                }
            }

            @Override
            public boolean __isLoaded(String prop) {
                switch (prop) {
                    case "createBy":
                    		return __createByLoaded;
                    case "createTime":
                    		return __createTimeLoaded;
                    case "updateBy":
                    		return __updateByLoaded;
                    case "updateTime":
                    		return __updateTimeLoaded;
                    case "id":
                    		return __idLoaded;
                    case "organizationId":
                    		return __isLoaded(PropId.byIndex(SLOT_ORGANIZATION)) && (organization() == null || 
                            	((ImmutableSpi)organization()).__isLoaded(PropId.byIndex(OrganizationDraft.Producer.SLOT_ID)));
                    case "account":
                    		return __accountValue != null;
                    case "email":
                    		return __emailLoaded;
                    case "phoneNumber":
                    		return __phoneNumberLoaded;
                    case "password":
                    		return __passwordValue != null;
                    case "status":
                    		return __statusValue != null;
                    case "nickname":
                    		return __nicknameValue != null;
                    case "avatar":
                    		return __avatarLoaded;
                    case "gender":
                    		return __genderLoaded;
                    case "deleted":
                    		return __deletedLoaded;
                    case "organization":
                    		return __organizationValue != null;
                    case "roles":
                    		return __rolesValue != null;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.User\": \"" + prop + "\"");
                }
            }

            @Override
            public boolean __isVisible(PropId prop) {
                if (__visibility == null) {
                    return true;
                }
                int __propIndex = prop.asIndex();
                switch (__propIndex) {
                    case -1:
                    		return __isVisible(prop.asName());
                    case SLOT_CREATE_BY:
                    		return __visibility.visible(SLOT_CREATE_BY);
                    case SLOT_CREATE_TIME:
                    		return __visibility.visible(SLOT_CREATE_TIME);
                    case SLOT_UPDATE_BY:
                    		return __visibility.visible(SLOT_UPDATE_BY);
                    case SLOT_UPDATE_TIME:
                    		return __visibility.visible(SLOT_UPDATE_TIME);
                    case SLOT_ID:
                    		return __visibility.visible(SLOT_ID);
                    case SLOT_ORGANIZATION_ID:
                    		return __visibility.visible(SLOT_ORGANIZATION_ID);
                    case SLOT_ACCOUNT:
                    		return __visibility.visible(SLOT_ACCOUNT);
                    case SLOT_EMAIL:
                    		return __visibility.visible(SLOT_EMAIL);
                    case SLOT_PHONE_NUMBER:
                    		return __visibility.visible(SLOT_PHONE_NUMBER);
                    case SLOT_PASSWORD:
                    		return __visibility.visible(SLOT_PASSWORD);
                    case SLOT_STATUS:
                    		return __visibility.visible(SLOT_STATUS);
                    case SLOT_NICKNAME:
                    		return __visibility.visible(SLOT_NICKNAME);
                    case SLOT_AVATAR:
                    		return __visibility.visible(SLOT_AVATAR);
                    case SLOT_GENDER:
                    		return __visibility.visible(SLOT_GENDER);
                    case SLOT_DELETED:
                    		return __visibility.visible(SLOT_DELETED);
                    case SLOT_ORGANIZATION:
                    		return __visibility.visible(SLOT_ORGANIZATION);
                    case SLOT_ROLES:
                    		return __visibility.visible(SLOT_ROLES);
                    default: return true;
                }
            }

            @Override
            public boolean __isVisible(String prop) {
                if (__visibility == null) {
                    return true;
                }
                switch (prop) {
                    case "createBy":
                    		return __visibility.visible(SLOT_CREATE_BY);
                    case "createTime":
                    		return __visibility.visible(SLOT_CREATE_TIME);
                    case "updateBy":
                    		return __visibility.visible(SLOT_UPDATE_BY);
                    case "updateTime":
                    		return __visibility.visible(SLOT_UPDATE_TIME);
                    case "id":
                    		return __visibility.visible(SLOT_ID);
                    case "organizationId":
                    		return __visibility.visible(SLOT_ORGANIZATION_ID);
                    case "account":
                    		return __visibility.visible(SLOT_ACCOUNT);
                    case "email":
                    		return __visibility.visible(SLOT_EMAIL);
                    case "phoneNumber":
                    		return __visibility.visible(SLOT_PHONE_NUMBER);
                    case "password":
                    		return __visibility.visible(SLOT_PASSWORD);
                    case "status":
                    		return __visibility.visible(SLOT_STATUS);
                    case "nickname":
                    		return __visibility.visible(SLOT_NICKNAME);
                    case "avatar":
                    		return __visibility.visible(SLOT_AVATAR);
                    case "gender":
                    		return __visibility.visible(SLOT_GENDER);
                    case "deleted":
                    		return __visibility.visible(SLOT_DELETED);
                    case "organization":
                    		return __visibility.visible(SLOT_ORGANIZATION);
                    case "roles":
                    		return __visibility.visible(SLOT_ROLES);
                    default: return true;
                }
            }

            @Override
            public int hashCode() {
                int hash = __visibility != null ? __visibility.hashCode() : 0;
                if (__idLoaded) {
                    hash = 31 * hash + Long.hashCode(__idValue);
                    // If entity-id is loaded, return directly
                    return hash;
                }
                if (__createByLoaded && __createByValue != null) {
                    hash = 31 * hash + __createByValue.hashCode();
                }
                if (__createTimeLoaded && __createTimeValue != null) {
                    hash = 31 * hash + __createTimeValue.hashCode();
                }
                if (__updateByLoaded && __updateByValue != null) {
                    hash = 31 * hash + __updateByValue.hashCode();
                }
                if (__updateTimeLoaded && __updateTimeValue != null) {
                    hash = 31 * hash + __updateTimeValue.hashCode();
                }
                if (__accountValue != null) {
                    hash = 31 * hash + __accountValue.hashCode();
                }
                if (__emailLoaded && __emailValue != null) {
                    hash = 31 * hash + __emailValue.hashCode();
                }
                if (__phoneNumberLoaded && __phoneNumberValue != null) {
                    hash = 31 * hash + __phoneNumberValue.hashCode();
                }
                if (__passwordValue != null) {
                    hash = 31 * hash + __passwordValue.hashCode();
                }
                if (__statusValue != null) {
                    hash = 31 * hash + __statusValue.hashCode();
                }
                if (__nicknameValue != null) {
                    hash = 31 * hash + __nicknameValue.hashCode();
                }
                if (__avatarLoaded && __avatarValue != null) {
                    hash = 31 * hash + __avatarValue.hashCode();
                }
                if (__genderLoaded && __genderValue != null) {
                    hash = 31 * hash + __genderValue.hashCode();
                }
                if (__deletedLoaded) {
                    hash = 31 * hash + Boolean.hashCode(__deletedValue);
                }
                if (__organizationValue != null) {
                    hash = 31 * hash + __organizationValue.hashCode();
                }
                if (__rolesValue != null) {
                    hash = 31 * hash + __rolesValue.hashCode();
                }
                return hash;
            }

            private int __shallowHashCode() {
                int hash = __visibility != null ? __visibility.hashCode() : 0;
                if (__idLoaded) {
                    hash = 31 * hash + Long.hashCode(__idValue);
                }
                if (__createByLoaded) {
                    hash = 31 * hash + System.identityHashCode(__createByValue);
                }
                if (__createTimeLoaded) {
                    hash = 31 * hash + System.identityHashCode(__createTimeValue);
                }
                if (__updateByLoaded) {
                    hash = 31 * hash + System.identityHashCode(__updateByValue);
                }
                if (__updateTimeLoaded) {
                    hash = 31 * hash + System.identityHashCode(__updateTimeValue);
                }
                if (__accountValue != null) {
                    hash = 31 * hash + System.identityHashCode(__accountValue);
                }
                if (__emailLoaded) {
                    hash = 31 * hash + System.identityHashCode(__emailValue);
                }
                if (__phoneNumberLoaded) {
                    hash = 31 * hash + System.identityHashCode(__phoneNumberValue);
                }
                if (__passwordValue != null) {
                    hash = 31 * hash + System.identityHashCode(__passwordValue);
                }
                if (__statusValue != null) {
                    hash = 31 * hash + System.identityHashCode(__statusValue);
                }
                if (__nicknameValue != null) {
                    hash = 31 * hash + System.identityHashCode(__nicknameValue);
                }
                if (__avatarLoaded) {
                    hash = 31 * hash + System.identityHashCode(__avatarValue);
                }
                if (__genderLoaded) {
                    hash = 31 * hash + System.identityHashCode(__genderValue);
                }
                if (__deletedLoaded) {
                    hash = 31 * hash + Boolean.hashCode(__deletedValue);
                }
                if (__organizationValue != null) {
                    hash = 31 * hash + System.identityHashCode(__organizationValue);
                }
                if (__rolesValue != null) {
                    hash = 31 * hash + System.identityHashCode(__rolesValue);
                }
                return hash;
            }

            @Override
            public int __hashCode(boolean shallow) {
                return shallow ? __shallowHashCode() : hashCode();
            }

            @Override
            public boolean equals(Object obj) {
                if (obj == null || !(obj instanceof Implementor)) {
                    return false;
                }
                Implementor __other = (Implementor)obj;
                if (__isVisible(PropId.byIndex(SLOT_ID)) != __other.__isVisible(PropId.byIndex(SLOT_ID))) {
                    return false;
                }
                boolean __idLoaded = this.__idLoaded;
                if (__idLoaded != __other.__isLoaded(PropId.byIndex(SLOT_ID))) {
                    return false;
                }
                if (__idLoaded) {
                    // If entity-id is loaded, return directly
                    return __idValue == __other.id();
                }
                if (__isVisible(PropId.byIndex(SLOT_CREATE_BY)) != __other.__isVisible(PropId.byIndex(SLOT_CREATE_BY))) {
                    return false;
                }
                boolean __createByLoaded = this.__createByLoaded;
                if (__createByLoaded != __other.__isLoaded(PropId.byIndex(SLOT_CREATE_BY))) {
                    return false;
                }
                if (__createByLoaded && !Objects.equals(__createByValue, __other.createBy())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_CREATE_TIME)) != __other.__isVisible(PropId.byIndex(SLOT_CREATE_TIME))) {
                    return false;
                }
                boolean __createTimeLoaded = this.__createTimeLoaded;
                if (__createTimeLoaded != __other.__isLoaded(PropId.byIndex(SLOT_CREATE_TIME))) {
                    return false;
                }
                if (__createTimeLoaded && !Objects.equals(__createTimeValue, __other.createTime())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_UPDATE_BY)) != __other.__isVisible(PropId.byIndex(SLOT_UPDATE_BY))) {
                    return false;
                }
                boolean __updateByLoaded = this.__updateByLoaded;
                if (__updateByLoaded != __other.__isLoaded(PropId.byIndex(SLOT_UPDATE_BY))) {
                    return false;
                }
                if (__updateByLoaded && !Objects.equals(__updateByValue, __other.updateBy())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_UPDATE_TIME)) != __other.__isVisible(PropId.byIndex(SLOT_UPDATE_TIME))) {
                    return false;
                }
                boolean __updateTimeLoaded = this.__updateTimeLoaded;
                if (__updateTimeLoaded != __other.__isLoaded(PropId.byIndex(SLOT_UPDATE_TIME))) {
                    return false;
                }
                if (__updateTimeLoaded && !Objects.equals(__updateTimeValue, __other.updateTime())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_ORGANIZATION_ID)) != __other.__isVisible(PropId.byIndex(SLOT_ORGANIZATION_ID))) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_ACCOUNT)) != __other.__isVisible(PropId.byIndex(SLOT_ACCOUNT))) {
                    return false;
                }
                boolean __accountLoaded = __accountValue != null;
                if (__accountLoaded != __other.__isLoaded(PropId.byIndex(SLOT_ACCOUNT))) {
                    return false;
                }
                if (__accountLoaded && !Objects.equals(__accountValue, __other.account())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_EMAIL)) != __other.__isVisible(PropId.byIndex(SLOT_EMAIL))) {
                    return false;
                }
                boolean __emailLoaded = this.__emailLoaded;
                if (__emailLoaded != __other.__isLoaded(PropId.byIndex(SLOT_EMAIL))) {
                    return false;
                }
                if (__emailLoaded && !Objects.equals(__emailValue, __other.email())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_PHONE_NUMBER)) != __other.__isVisible(PropId.byIndex(SLOT_PHONE_NUMBER))) {
                    return false;
                }
                boolean __phoneNumberLoaded = this.__phoneNumberLoaded;
                if (__phoneNumberLoaded != __other.__isLoaded(PropId.byIndex(SLOT_PHONE_NUMBER))) {
                    return false;
                }
                if (__phoneNumberLoaded && !Objects.equals(__phoneNumberValue, __other.phoneNumber())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_PASSWORD)) != __other.__isVisible(PropId.byIndex(SLOT_PASSWORD))) {
                    return false;
                }
                boolean __passwordLoaded = __passwordValue != null;
                if (__passwordLoaded != __other.__isLoaded(PropId.byIndex(SLOT_PASSWORD))) {
                    return false;
                }
                if (__passwordLoaded && !Objects.equals(__passwordValue, __other.password())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_STATUS)) != __other.__isVisible(PropId.byIndex(SLOT_STATUS))) {
                    return false;
                }
                boolean __statusLoaded = __statusValue != null;
                if (__statusLoaded != __other.__isLoaded(PropId.byIndex(SLOT_STATUS))) {
                    return false;
                }
                if (__statusLoaded && !Objects.equals(__statusValue, __other.status())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_NICKNAME)) != __other.__isVisible(PropId.byIndex(SLOT_NICKNAME))) {
                    return false;
                }
                boolean __nicknameLoaded = __nicknameValue != null;
                if (__nicknameLoaded != __other.__isLoaded(PropId.byIndex(SLOT_NICKNAME))) {
                    return false;
                }
                if (__nicknameLoaded && !Objects.equals(__nicknameValue, __other.nickname())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_AVATAR)) != __other.__isVisible(PropId.byIndex(SLOT_AVATAR))) {
                    return false;
                }
                boolean __avatarLoaded = this.__avatarLoaded;
                if (__avatarLoaded != __other.__isLoaded(PropId.byIndex(SLOT_AVATAR))) {
                    return false;
                }
                if (__avatarLoaded && !Objects.equals(__avatarValue, __other.avatar())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_GENDER)) != __other.__isVisible(PropId.byIndex(SLOT_GENDER))) {
                    return false;
                }
                boolean __genderLoaded = this.__genderLoaded;
                if (__genderLoaded != __other.__isLoaded(PropId.byIndex(SLOT_GENDER))) {
                    return false;
                }
                if (__genderLoaded && !Objects.equals(__genderValue, __other.gender())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_DELETED)) != __other.__isVisible(PropId.byIndex(SLOT_DELETED))) {
                    return false;
                }
                boolean __deletedLoaded = this.__deletedLoaded;
                if (__deletedLoaded != __other.__isLoaded(PropId.byIndex(SLOT_DELETED))) {
                    return false;
                }
                if (__deletedLoaded && __deletedValue != __other.deleted()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_ORGANIZATION)) != __other.__isVisible(PropId.byIndex(SLOT_ORGANIZATION))) {
                    return false;
                }
                boolean __organizationLoaded = __organizationValue != null;
                if (__organizationLoaded != __other.__isLoaded(PropId.byIndex(SLOT_ORGANIZATION))) {
                    return false;
                }
                if (__organizationLoaded && !Objects.equals(__organizationValue, __other.organization())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_ROLES)) != __other.__isVisible(PropId.byIndex(SLOT_ROLES))) {
                    return false;
                }
                boolean __rolesLoaded = __rolesValue != null;
                if (__rolesLoaded != __other.__isLoaded(PropId.byIndex(SLOT_ROLES))) {
                    return false;
                }
                if (__rolesLoaded && !Objects.equals(__rolesValue, __other.roles())) {
                    return false;
                }
                return true;
            }

            private boolean __shallowEquals(Object obj) {
                if (obj == null || !(obj instanceof Implementor)) {
                    return false;
                }
                Implementor __other = (Implementor)obj;
                if (__isVisible(PropId.byIndex(SLOT_ID)) != __other.__isVisible(PropId.byIndex(SLOT_ID))) {
                    return false;
                }
                boolean __idLoaded = this.__idLoaded;
                if (__idLoaded != __other.__isLoaded(PropId.byIndex(SLOT_ID))) {
                    return false;
                }
                if (__idLoaded && __idValue != __other.id()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_CREATE_BY)) != __other.__isVisible(PropId.byIndex(SLOT_CREATE_BY))) {
                    return false;
                }
                boolean __createByLoaded = this.__createByLoaded;
                if (__createByLoaded != __other.__isLoaded(PropId.byIndex(SLOT_CREATE_BY))) {
                    return false;
                }
                if (__createByLoaded && __createByValue != __other.createBy()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_CREATE_TIME)) != __other.__isVisible(PropId.byIndex(SLOT_CREATE_TIME))) {
                    return false;
                }
                boolean __createTimeLoaded = this.__createTimeLoaded;
                if (__createTimeLoaded != __other.__isLoaded(PropId.byIndex(SLOT_CREATE_TIME))) {
                    return false;
                }
                if (__createTimeLoaded && __createTimeValue != __other.createTime()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_UPDATE_BY)) != __other.__isVisible(PropId.byIndex(SLOT_UPDATE_BY))) {
                    return false;
                }
                boolean __updateByLoaded = this.__updateByLoaded;
                if (__updateByLoaded != __other.__isLoaded(PropId.byIndex(SLOT_UPDATE_BY))) {
                    return false;
                }
                if (__updateByLoaded && __updateByValue != __other.updateBy()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_UPDATE_TIME)) != __other.__isVisible(PropId.byIndex(SLOT_UPDATE_TIME))) {
                    return false;
                }
                boolean __updateTimeLoaded = this.__updateTimeLoaded;
                if (__updateTimeLoaded != __other.__isLoaded(PropId.byIndex(SLOT_UPDATE_TIME))) {
                    return false;
                }
                if (__updateTimeLoaded && __updateTimeValue != __other.updateTime()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_ORGANIZATION_ID)) != __other.__isVisible(PropId.byIndex(SLOT_ORGANIZATION_ID))) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_ACCOUNT)) != __other.__isVisible(PropId.byIndex(SLOT_ACCOUNT))) {
                    return false;
                }
                boolean __accountLoaded = __accountValue != null;
                if (__accountLoaded != __other.__isLoaded(PropId.byIndex(SLOT_ACCOUNT))) {
                    return false;
                }
                if (__accountLoaded && __accountValue != __other.account()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_EMAIL)) != __other.__isVisible(PropId.byIndex(SLOT_EMAIL))) {
                    return false;
                }
                boolean __emailLoaded = this.__emailLoaded;
                if (__emailLoaded != __other.__isLoaded(PropId.byIndex(SLOT_EMAIL))) {
                    return false;
                }
                if (__emailLoaded && __emailValue != __other.email()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_PHONE_NUMBER)) != __other.__isVisible(PropId.byIndex(SLOT_PHONE_NUMBER))) {
                    return false;
                }
                boolean __phoneNumberLoaded = this.__phoneNumberLoaded;
                if (__phoneNumberLoaded != __other.__isLoaded(PropId.byIndex(SLOT_PHONE_NUMBER))) {
                    return false;
                }
                if (__phoneNumberLoaded && __phoneNumberValue != __other.phoneNumber()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_PASSWORD)) != __other.__isVisible(PropId.byIndex(SLOT_PASSWORD))) {
                    return false;
                }
                boolean __passwordLoaded = __passwordValue != null;
                if (__passwordLoaded != __other.__isLoaded(PropId.byIndex(SLOT_PASSWORD))) {
                    return false;
                }
                if (__passwordLoaded && __passwordValue != __other.password()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_STATUS)) != __other.__isVisible(PropId.byIndex(SLOT_STATUS))) {
                    return false;
                }
                boolean __statusLoaded = __statusValue != null;
                if (__statusLoaded != __other.__isLoaded(PropId.byIndex(SLOT_STATUS))) {
                    return false;
                }
                if (__statusLoaded && __statusValue != __other.status()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_NICKNAME)) != __other.__isVisible(PropId.byIndex(SLOT_NICKNAME))) {
                    return false;
                }
                boolean __nicknameLoaded = __nicknameValue != null;
                if (__nicknameLoaded != __other.__isLoaded(PropId.byIndex(SLOT_NICKNAME))) {
                    return false;
                }
                if (__nicknameLoaded && __nicknameValue != __other.nickname()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_AVATAR)) != __other.__isVisible(PropId.byIndex(SLOT_AVATAR))) {
                    return false;
                }
                boolean __avatarLoaded = this.__avatarLoaded;
                if (__avatarLoaded != __other.__isLoaded(PropId.byIndex(SLOT_AVATAR))) {
                    return false;
                }
                if (__avatarLoaded && __avatarValue != __other.avatar()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_GENDER)) != __other.__isVisible(PropId.byIndex(SLOT_GENDER))) {
                    return false;
                }
                boolean __genderLoaded = this.__genderLoaded;
                if (__genderLoaded != __other.__isLoaded(PropId.byIndex(SLOT_GENDER))) {
                    return false;
                }
                if (__genderLoaded && __genderValue != __other.gender()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_DELETED)) != __other.__isVisible(PropId.byIndex(SLOT_DELETED))) {
                    return false;
                }
                boolean __deletedLoaded = this.__deletedLoaded;
                if (__deletedLoaded != __other.__isLoaded(PropId.byIndex(SLOT_DELETED))) {
                    return false;
                }
                if (__deletedLoaded && __deletedValue != __other.deleted()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_ORGANIZATION)) != __other.__isVisible(PropId.byIndex(SLOT_ORGANIZATION))) {
                    return false;
                }
                boolean __organizationLoaded = __organizationValue != null;
                if (__organizationLoaded != __other.__isLoaded(PropId.byIndex(SLOT_ORGANIZATION))) {
                    return false;
                }
                if (__organizationLoaded && __organizationValue != __other.organization()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_ROLES)) != __other.__isVisible(PropId.byIndex(SLOT_ROLES))) {
                    return false;
                }
                boolean __rolesLoaded = __rolesValue != null;
                if (__rolesLoaded != __other.__isLoaded(PropId.byIndex(SLOT_ROLES))) {
                    return false;
                }
                if (__rolesLoaded && __rolesValue != __other.roles()) {
                    return false;
                }
                return true;
            }

            @Override
            public boolean __equals(Object obj, boolean shallow) {
                return shallow ? __shallowEquals(obj) : equals(obj);
            }

            @Override
            public String toString() {
                return ImmutableObjects.toString(this);
            }
        }

        @GeneratedBy(
                type = User.class
        )
        private static class DraftImpl extends Implementor implements DraftSpi, UserDraft {
            private DraftContext __ctx;

            private Impl __base;

            private Impl __modified;

            private boolean __resolving;

            private User __resolved;

            DraftImpl(DraftContext ctx, User base) {
                __ctx = ctx;
                if (base != null) {
                    __base = (Impl)base;
                }
                else {
                    __modified = new Impl();
                }
            }

            @Override
            public boolean __isLoaded(PropId prop) {
                return (__modified!= null ? __modified : __base).__isLoaded(prop);
            }

            @Override
            public boolean __isLoaded(String prop) {
                return (__modified!= null ? __modified : __base).__isLoaded(prop);
            }

            @Override
            public boolean __isVisible(PropId prop) {
                return (__modified!= null ? __modified : __base).__isVisible(prop);
            }

            @Override
            public boolean __isVisible(String prop) {
                return (__modified!= null ? __modified : __base).__isVisible(prop);
            }

            @Override
            public int hashCode() {
                return (__modified!= null ? __modified : __base).hashCode();
            }

            @Override
            public int __hashCode(boolean shallow) {
                return (__modified!= null ? __modified : __base).__hashCode(shallow);
            }

            @Override
            public boolean equals(Object obj) {
                return (__modified!= null ? __modified : __base).equals(obj);
            }

            @Override
            public boolean __equals(Object obj, boolean shallow) {
                return (__modified!= null ? __modified : __base).__equals(obj, shallow);
            }

            @Override
            public String toString() {
                return ImmutableObjects.toString(this);
            }

            @Override
            @JsonIgnore
            public long id() {
                return (__modified!= null ? __modified : __base).id();
            }

            @Override
            public UserDraft setId(long id) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__idValue = id;
                __tmpModified.__idLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public Long createBy() {
                return (__modified!= null ? __modified : __base).createBy();
            }

            @Override
            public UserDraft setCreateBy(Long createBy) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__createByValue = createBy;
                __tmpModified.__createByLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public LocalDateTime createTime() {
                return (__modified!= null ? __modified : __base).createTime();
            }

            @Override
            public UserDraft setCreateTime(LocalDateTime createTime) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__createTimeValue = createTime;
                __tmpModified.__createTimeLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public Long updateBy() {
                return (__modified!= null ? __modified : __base).updateBy();
            }

            @Override
            public UserDraft setUpdateBy(Long updateBy) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__updateByValue = updateBy;
                __tmpModified.__updateByLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public LocalDateTime updateTime() {
                return (__modified!= null ? __modified : __base).updateTime();
            }

            @Override
            public UserDraft setUpdateTime(LocalDateTime updateTime) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__updateTimeValue = updateTime;
                __tmpModified.__updateTimeLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            public long organizationId() {
                Organization __target = organization();
                return __target.id();
            }

            @Override
            public UserDraft setOrganizationId(long organizationId) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                setOrganization(ImmutableObjects.makeIdOnly(Organization.class, organizationId));
                return this;
            }

            @Override
            @JsonIgnore
            public String account() {
                return (__modified!= null ? __modified : __base).account();
            }

            @Override
            public UserDraft setAccount(String account) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                if (account == null) {
                    throw new IllegalArgumentException(
                        "'account' cannot be null, please specify non-null value or use nullable annotation to decorate this property"
                    );
                }
                Impl __tmpModified = __modified();
                __tmpModified.__accountValue = account;
                return this;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public String email() {
                return (__modified!= null ? __modified : __base).email();
            }

            @Override
            public UserDraft setEmail(String email) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__emailValue = email;
                __tmpModified.__emailLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public String phoneNumber() {
                return (__modified!= null ? __modified : __base).phoneNumber();
            }

            @Override
            public UserDraft setPhoneNumber(String phoneNumber) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__phoneNumberValue = phoneNumber;
                __tmpModified.__phoneNumberLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            public String password() {
                return (__modified!= null ? __modified : __base).password();
            }

            @Override
            public UserDraft setPassword(String password) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                if (password == null) {
                    throw new IllegalArgumentException(
                        "'password' cannot be null, please specify non-null value or use nullable annotation to decorate this property"
                    );
                }
                Impl __tmpModified = __modified();
                __tmpModified.__passwordValue = password;
                return this;
            }

            @Override
            @JsonIgnore
            public UserStatus status() {
                return (__modified!= null ? __modified : __base).status();
            }

            @Override
            public UserDraft setStatus(UserStatus status) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                if (status == null) {
                    throw new IllegalArgumentException(
                        "'status' cannot be null, please specify non-null value or use nullable annotation to decorate this property"
                    );
                }
                Impl __tmpModified = __modified();
                __tmpModified.__statusValue = status;
                return this;
            }

            @Override
            @JsonIgnore
            public String nickname() {
                return (__modified!= null ? __modified : __base).nickname();
            }

            @Override
            public UserDraft setNickname(String nickname) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                if (nickname == null) {
                    throw new IllegalArgumentException(
                        "'nickname' cannot be null, please specify non-null value or use nullable annotation to decorate this property"
                    );
                }
                Impl __tmpModified = __modified();
                __tmpModified.__nicknameValue = nickname;
                return this;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public String avatar() {
                return (__modified!= null ? __modified : __base).avatar();
            }

            @Override
            public UserDraft setAvatar(String avatar) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__avatarValue = avatar;
                __tmpModified.__avatarLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public Gender gender() {
                return (__modified!= null ? __modified : __base).gender();
            }

            @Override
            public UserDraft setGender(Gender gender) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__genderValue = gender;
                __tmpModified.__genderLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            public boolean deleted() {
                return (__modified!= null ? __modified : __base).deleted();
            }

            @Override
            public UserDraft setDeleted(boolean deleted) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__deletedValue = deleted;
                __tmpModified.__deletedLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            public OrganizationDraft organization() {
                return __ctx.toDraftObject((__modified!= null ? __modified : __base).organization());
            }

            @Override
            public OrganizationDraft organization(boolean autoCreate) {
                if (autoCreate && (!__isLoaded(PropId.byIndex(SLOT_ORGANIZATION)))) {
                    setOrganization(OrganizationDraft.$.produce(null, null));
                }
                return __ctx.toDraftObject((__modified!= null ? __modified : __base).organization());
            }

            @Override
            public UserDraft setOrganization(Organization organization) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                if (organization == null) {
                    throw new IllegalArgumentException(
                        "'organization' cannot be null, please specify non-null value or use nullable annotation to decorate this property"
                    );
                }
                Impl __tmpModified = __modified();
                __tmpModified.__organizationValue = organization;
                return this;
            }

            @Override
            public UserDraft applyOrganization(DraftConsumer<OrganizationDraft> block) {
                applyOrganization(null, block);
                return this;
            }

            @Override
            public UserDraft applyOrganization(Organization base,
                    DraftConsumer<OrganizationDraft> block) {
                setOrganization(OrganizationDraft.$.produce(base, block));
                return this;
            }

            @Override
            @JsonIgnore
            public List<Role> roles() {
                return __ctx.toDraftList((__modified!= null ? __modified : __base).roles(), Role.class, true);
            }

            @Override
            public List<RoleDraft> roles(boolean autoCreate) {
                if (autoCreate && (!__isLoaded(PropId.byIndex(SLOT_ROLES)))) {
                    setRoles(new ArrayList<>());
                }
                return __ctx.toDraftList((__modified!= null ? __modified : __base).roles(), Role.class, true);
            }

            @Override
            public UserDraft setRoles(List<Role> roles) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                if (roles == null) {
                    throw new IllegalArgumentException(
                        "'roles' cannot be null, please specify non-null value or use nullable annotation to decorate this property"
                    );
                }
                Impl __tmpModified = __modified();
                __tmpModified.__rolesValue = NonSharedList.of(__tmpModified.__rolesValue, roles);
                return this;
            }

            @Override
            public UserDraft addIntoRoles(DraftConsumer<RoleDraft> block) {
                addIntoRoles(null, block);
                return this;
            }

            @Override
            public UserDraft addIntoRoles(Role base, DraftConsumer<RoleDraft> block) {
                roles(true).add((RoleDraft)RoleDraft.$.produce(base, block));
                return this;
            }

            @SuppressWarnings("all")
            @Override
            public void __set(PropId prop, Object value) {
                int __propIndex = prop.asIndex();
                switch (__propIndex) {
                    case -1:
                    		__set(prop.asName(), value);
                    return;
                    case SLOT_CREATE_BY:
                    		setCreateBy((Long)value);break;
                    case SLOT_CREATE_TIME:
                    		setCreateTime((LocalDateTime)value);break;
                    case SLOT_UPDATE_BY:
                    		setUpdateBy((Long)value);break;
                    case SLOT_UPDATE_TIME:
                    		setUpdateTime((LocalDateTime)value);break;
                    case SLOT_ID:
                    		if (value == null) throw new IllegalArgumentException("'id' cannot be null, if you want to set null, please use any annotation whose simple name is \"Nullable\" to decorate the property");
                            setId((Long)value);
                            break;
                    case SLOT_ORGANIZATION_ID:
                    		if (value == null) throw new IllegalArgumentException("'organizationId' cannot be null, if you want to set null, please use any annotation whose simple name is \"Nullable\" to decorate the property");
                            setOrganizationId((Long)value);
                            break;
                    case SLOT_ACCOUNT:
                    		setAccount((String)value);break;
                    case SLOT_EMAIL:
                    		setEmail((String)value);break;
                    case SLOT_PHONE_NUMBER:
                    		setPhoneNumber((String)value);break;
                    case SLOT_PASSWORD:
                    		setPassword((String)value);break;
                    case SLOT_STATUS:
                    		setStatus((UserStatus)value);break;
                    case SLOT_NICKNAME:
                    		setNickname((String)value);break;
                    case SLOT_AVATAR:
                    		setAvatar((String)value);break;
                    case SLOT_GENDER:
                    		setGender((Gender)value);break;
                    case SLOT_DELETED:
                    		if (value == null) throw new IllegalArgumentException("'deleted' cannot be null, if you want to set null, please use any annotation whose simple name is \"Nullable\" to decorate the property");
                            setDeleted((Boolean)value);
                            break;
                    case SLOT_ORGANIZATION:
                    		setOrganization((Organization)value);break;
                    case SLOT_ROLES:
                    		setRoles((List<Role>)value);break;
                    default: throw new IllegalArgumentException("Illegal property id for \"com.surge.server.modules.system.entity.User\": \"" + prop + "\"");
                }
            }

            @SuppressWarnings("all")
            @Override
            public void __set(String prop, Object value) {
                switch (prop) {
                    case "createBy":
                    		setCreateBy((Long)value);break;
                    case "createTime":
                    		setCreateTime((LocalDateTime)value);break;
                    case "updateBy":
                    		setUpdateBy((Long)value);break;
                    case "updateTime":
                    		setUpdateTime((LocalDateTime)value);break;
                    case "id":
                    		if (value == null) throw new IllegalArgumentException("'id' cannot be null, if you want to set null, please use any annotation whose simple name is \"Nullable\" to decorate the property");
                            setId((Long)value);
                            break;
                    case "organizationId":
                    		if (value == null) throw new IllegalArgumentException("'organizationId' cannot be null, if you want to set null, please use any annotation whose simple name is \"Nullable\" to decorate the property");
                            setOrganizationId((Long)value);
                            break;
                    case "account":
                    		setAccount((String)value);break;
                    case "email":
                    		setEmail((String)value);break;
                    case "phoneNumber":
                    		setPhoneNumber((String)value);break;
                    case "password":
                    		setPassword((String)value);break;
                    case "status":
                    		setStatus((UserStatus)value);break;
                    case "nickname":
                    		setNickname((String)value);break;
                    case "avatar":
                    		setAvatar((String)value);break;
                    case "gender":
                    		setGender((Gender)value);break;
                    case "deleted":
                    		if (value == null) throw new IllegalArgumentException("'deleted' cannot be null, if you want to set null, please use any annotation whose simple name is \"Nullable\" to decorate the property");
                            setDeleted((Boolean)value);
                            break;
                    case "organization":
                    		setOrganization((Organization)value);break;
                    case "roles":
                    		setRoles((List<Role>)value);break;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.User\": \"" + prop + "\"");
                }
            }

            @Override
            public void __show(PropId prop, boolean visible) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Visibility __visibility = (__modified!= null ? __modified : __base).__visibility;
                if (__visibility == null) {
                    if (visible) {
                        return;
                    }
                    __modified().__visibility = __visibility = Visibility.of(17);
                }
                int __propIndex = prop.asIndex();
                switch (__propIndex) {
                    case -1:
                    		__show(prop.asName(), visible);
                    return;
                    case SLOT_CREATE_BY:
                    		__visibility.show(SLOT_CREATE_BY, visible);break;
                    case SLOT_CREATE_TIME:
                    		__visibility.show(SLOT_CREATE_TIME, visible);break;
                    case SLOT_UPDATE_BY:
                    		__visibility.show(SLOT_UPDATE_BY, visible);break;
                    case SLOT_UPDATE_TIME:
                    		__visibility.show(SLOT_UPDATE_TIME, visible);break;
                    case SLOT_ID:
                    		__visibility.show(SLOT_ID, visible);break;
                    case SLOT_ORGANIZATION_ID:
                    		__visibility.show(SLOT_ORGANIZATION_ID, visible);break;
                    case SLOT_ACCOUNT:
                    		__visibility.show(SLOT_ACCOUNT, visible);break;
                    case SLOT_EMAIL:
                    		__visibility.show(SLOT_EMAIL, visible);break;
                    case SLOT_PHONE_NUMBER:
                    		__visibility.show(SLOT_PHONE_NUMBER, visible);break;
                    case SLOT_PASSWORD:
                    		__visibility.show(SLOT_PASSWORD, visible);break;
                    case SLOT_STATUS:
                    		__visibility.show(SLOT_STATUS, visible);break;
                    case SLOT_NICKNAME:
                    		__visibility.show(SLOT_NICKNAME, visible);break;
                    case SLOT_AVATAR:
                    		__visibility.show(SLOT_AVATAR, visible);break;
                    case SLOT_GENDER:
                    		__visibility.show(SLOT_GENDER, visible);break;
                    case SLOT_DELETED:
                    		__visibility.show(SLOT_DELETED, visible);break;
                    case SLOT_ORGANIZATION:
                    		__visibility.show(SLOT_ORGANIZATION, visible);break;
                    case SLOT_ROLES:
                    		__visibility.show(SLOT_ROLES, visible);break;
                    default: throw new IllegalArgumentException(
                                "Illegal property id for \"com.surge.server.modules.system.entity.User\": \"" + 
                                prop + 
                                "\",it does not exists"
                            );
                }
            }

            @Override
            public void __show(String prop, boolean visible) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Visibility __visibility = (__modified!= null ? __modified : __base).__visibility;
                if (__visibility == null) {
                    if (visible) {
                        return;
                    }
                    __modified().__visibility = __visibility = Visibility.of(17);
                }
                switch (prop) {
                    case "createBy":
                    		__visibility.show(SLOT_CREATE_BY, visible);break;
                    case "createTime":
                    		__visibility.show(SLOT_CREATE_TIME, visible);break;
                    case "updateBy":
                    		__visibility.show(SLOT_UPDATE_BY, visible);break;
                    case "updateTime":
                    		__visibility.show(SLOT_UPDATE_TIME, visible);break;
                    case "id":
                    		__visibility.show(SLOT_ID, visible);break;
                    case "organizationId":
                    		__visibility.show(SLOT_ORGANIZATION_ID, visible);break;
                    case "account":
                    		__visibility.show(SLOT_ACCOUNT, visible);break;
                    case "email":
                    		__visibility.show(SLOT_EMAIL, visible);break;
                    case "phoneNumber":
                    		__visibility.show(SLOT_PHONE_NUMBER, visible);break;
                    case "password":
                    		__visibility.show(SLOT_PASSWORD, visible);break;
                    case "status":
                    		__visibility.show(SLOT_STATUS, visible);break;
                    case "nickname":
                    		__visibility.show(SLOT_NICKNAME, visible);break;
                    case "avatar":
                    		__visibility.show(SLOT_AVATAR, visible);break;
                    case "gender":
                    		__visibility.show(SLOT_GENDER, visible);break;
                    case "deleted":
                    		__visibility.show(SLOT_DELETED, visible);break;
                    case "organization":
                    		__visibility.show(SLOT_ORGANIZATION, visible);break;
                    case "roles":
                    		__visibility.show(SLOT_ROLES, visible);break;
                    default: throw new IllegalArgumentException(
                                "Illegal property name for \"com.surge.server.modules.system.entity.User\": \"" + 
                                prop + 
                                "\",it does not exists"
                            );
                }
            }

            @Override
            public void __unload(PropId prop) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                int __propIndex = prop.asIndex();
                switch (__propIndex) {
                    case -1:
                    		__unload(prop.asName());
                    return;
                    case SLOT_CREATE_BY:
                    		__modified().__createByValue = null;
                    __modified().__createByLoaded = false;break;
                    case SLOT_CREATE_TIME:
                    		__modified().__createTimeValue = null;
                    __modified().__createTimeLoaded = false;break;
                    case SLOT_UPDATE_BY:
                    		__modified().__updateByValue = null;
                    __modified().__updateByLoaded = false;break;
                    case SLOT_UPDATE_TIME:
                    		__modified().__updateTimeValue = null;
                    __modified().__updateTimeLoaded = false;break;
                    case SLOT_ID:
                    		__modified().__idValue = 0;
                    __modified().__idLoaded = false;break;
                    case SLOT_ORGANIZATION_ID:
                    		__unload(PropId.byIndex(SLOT_ORGANIZATION));break;
                    case SLOT_ACCOUNT:
                    		__modified().__accountValue = null;break;
                    case SLOT_EMAIL:
                    		__modified().__emailValue = null;
                    __modified().__emailLoaded = false;break;
                    case SLOT_PHONE_NUMBER:
                    		__modified().__phoneNumberValue = null;
                    __modified().__phoneNumberLoaded = false;break;
                    case SLOT_PASSWORD:
                    		__modified().__passwordValue = null;break;
                    case SLOT_STATUS:
                    		__modified().__statusValue = null;break;
                    case SLOT_NICKNAME:
                    		__modified().__nicknameValue = null;break;
                    case SLOT_AVATAR:
                    		__modified().__avatarValue = null;
                    __modified().__avatarLoaded = false;break;
                    case SLOT_GENDER:
                    		__modified().__genderValue = null;
                    __modified().__genderLoaded = false;break;
                    case SLOT_DELETED:
                    		__modified().__deletedValue = false;
                    __modified().__deletedLoaded = false;break;
                    case SLOT_ORGANIZATION:
                    		__modified().__organizationValue = null;break;
                    case SLOT_ROLES:
                    		__modified().__rolesValue = null;break;
                    default: throw new IllegalArgumentException("Illegal property id for \"com.surge.server.modules.system.entity.User\": \"" + prop + "\", it does not exist or its loaded state is not controllable");
                }
            }

            @Override
            public void __unload(String prop) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                switch (prop) {
                    case "createBy":
                    		__modified().__createByValue = null;
                    __modified().__createByLoaded = false;break;
                    case "createTime":
                    		__modified().__createTimeValue = null;
                    __modified().__createTimeLoaded = false;break;
                    case "updateBy":
                    		__modified().__updateByValue = null;
                    __modified().__updateByLoaded = false;break;
                    case "updateTime":
                    		__modified().__updateTimeValue = null;
                    __modified().__updateTimeLoaded = false;break;
                    case "id":
                    		__modified().__idValue = 0;
                    __modified().__idLoaded = false;break;
                    case "organizationId":
                    		__unload(PropId.byIndex(SLOT_ORGANIZATION));break;
                    case "account":
                    		__modified().__accountValue = null;break;
                    case "email":
                    		__modified().__emailValue = null;
                    __modified().__emailLoaded = false;break;
                    case "phoneNumber":
                    		__modified().__phoneNumberValue = null;
                    __modified().__phoneNumberLoaded = false;break;
                    case "password":
                    		__modified().__passwordValue = null;break;
                    case "status":
                    		__modified().__statusValue = null;break;
                    case "nickname":
                    		__modified().__nicknameValue = null;break;
                    case "avatar":
                    		__modified().__avatarValue = null;
                    __modified().__avatarLoaded = false;break;
                    case "gender":
                    		__modified().__genderValue = null;
                    __modified().__genderLoaded = false;break;
                    case "deleted":
                    		__modified().__deletedValue = false;
                    __modified().__deletedLoaded = false;break;
                    case "organization":
                    		__modified().__organizationValue = null;break;
                    case "roles":
                    		__modified().__rolesValue = null;break;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.User\": \"" + prop + "\", it does not exist or its loaded state is not controllable");
                }
            }

            @Override
            public DraftContext __draftContext() {
                return __ctx;
            }

            @Override
            public Object __resolve() {
                if (__resolved != null) {
                    return __resolved;
                }
                if (__resolving) {
                    throw new CircularReferenceException();
                }
                __resolving = true;
                try {
                    Implementor base = __base;
                    Impl __tmpModified = __modified;
                    if (__tmpModified == null) {
                        if (base.__isLoaded(PropId.byIndex(SLOT_ORGANIZATION))) {
                            Organization oldValue = base.organization();
                            Organization newValue = __ctx.resolveObject(oldValue);
                            if (oldValue != newValue) {
                                setOrganization(newValue);
                            }
                        }
                        if (base.__isLoaded(PropId.byIndex(SLOT_ROLES))) {
                            List<Role> oldValue = base.roles();
                            List<Role> newValue = __ctx.resolveList(oldValue);
                            if (oldValue != newValue) {
                                setRoles(newValue);
                            }
                        }
                        __tmpModified = __modified;
                    }
                    else {
                        __tmpModified.__organizationValue = __ctx.resolveObject(__tmpModified.__organizationValue);
                        __tmpModified.__rolesValue = NonSharedList.of(__tmpModified.__rolesValue, __ctx.resolveList(__tmpModified.__rolesValue));
                    }
                    if (__base != null && __tmpModified == null) {
                        this.__resolved = base;
                        return base;
                    }
                    this.__resolved = __tmpModified;
                    return __tmpModified;
                }
                finally {
                    __resolving = false;
                }
            }

            @Override
            public boolean __isResolved() {
                return __resolved != null;
            }

            Impl __modified() {
                Impl __tmpModified = __modified;
                if (__tmpModified == null) {
                    __tmpModified = __base.clone();
                    __modified = __tmpModified;
                }
                return __tmpModified;
            }
        }
    }

    @GeneratedBy(
            type = User.class
    )
    class Builder {
        private final Producer.DraftImpl __draft;

        public Builder() {
            this(null);
        }

        public Builder(@org.jspecify.annotations.Nullable User base) {
            __draft = new Producer.DraftImpl(null, base);
            __draft.__show(PropId.byIndex(Producer.SLOT_ORGANIZATION_ID), false);
            __draft.__show(PropId.byIndex(Producer.SLOT_ORGANIZATION), false);
        }

        public Builder id(@NonNull Long id) {
            if (id != null) {
                __draft.setId(id);
            }
            return this;
        }

        public Builder createBy(@org.jspecify.annotations.Nullable Long createBy) {
            __draft.setCreateBy(createBy);
            return this;
        }

        public Builder createTime(@org.jspecify.annotations.Nullable LocalDateTime createTime) {
            __draft.setCreateTime(createTime);
            return this;
        }

        public Builder updateBy(@org.jspecify.annotations.Nullable Long updateBy) {
            __draft.setUpdateBy(updateBy);
            return this;
        }

        public Builder updateTime(@org.jspecify.annotations.Nullable LocalDateTime updateTime) {
            __draft.setUpdateTime(updateTime);
            return this;
        }

        public Builder organizationId(@NonNull Long organizationId) {
            if (organizationId != null) {
                __draft.setOrganizationId(organizationId);
                __draft.__show(PropId.byIndex(Producer.SLOT_ORGANIZATION_ID), true);
            }
            return this;
        }

        public Builder account(@NonNull String account) {
            if (account != null) {
                __draft.setAccount(account);
            }
            return this;
        }

        public Builder email(@org.jspecify.annotations.Nullable String email) {
            __draft.setEmail(email);
            return this;
        }

        public Builder phoneNumber(@org.jspecify.annotations.Nullable String phoneNumber) {
            __draft.setPhoneNumber(phoneNumber);
            return this;
        }

        public Builder password(@NonNull String password) {
            if (password != null) {
                __draft.setPassword(password);
            }
            return this;
        }

        public Builder status(@NonNull UserStatus status) {
            if (status != null) {
                __draft.setStatus(status);
            }
            return this;
        }

        public Builder nickname(@NonNull String nickname) {
            if (nickname != null) {
                __draft.setNickname(nickname);
            }
            return this;
        }

        public Builder avatar(@org.jspecify.annotations.Nullable String avatar) {
            __draft.setAvatar(avatar);
            return this;
        }

        public Builder gender(@org.jspecify.annotations.Nullable Gender gender) {
            __draft.setGender(gender);
            return this;
        }

        public Builder deleted(@NonNull Boolean deleted) {
            if (deleted != null) {
                __draft.setDeleted(deleted);
            }
            return this;
        }

        public Builder organization(@NonNull Organization organization) {
            if (organization != null) {
                __draft.setOrganization(organization);
                __draft.__show(PropId.byIndex(Producer.SLOT_ORGANIZATION), true);
            }
            return this;
        }

        public Builder roles(@NonNull List<Role> roles) {
            if (roles != null) {
                __draft.setRoles(roles);
            }
            return this;
        }

        public User build() {
            return (User)__draft.__modified();
        }
    }
}
