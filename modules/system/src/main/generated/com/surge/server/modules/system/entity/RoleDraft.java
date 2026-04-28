package com.surge.server.modules.system.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.surge.server.common.enums.CommonStatus;
import com.surge.server.infra.orm.entity.BaseEntityDraft;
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
import org.jspecify.annotations.NonNull;

@GeneratedBy(
        type = Role.class
)
public interface RoleDraft extends Role, BaseEntityDraft {
    RoleDraft.Producer $ = Producer.INSTANCE;

    /**
     * 角色 ID
     */
    @OldChain
    RoleDraft setId(long id);

    @OldChain
    RoleDraft setCreateBy(Long createBy);

    @OldChain
    RoleDraft setCreateTime(LocalDateTime createTime);

    @OldChain
    RoleDraft setUpdateBy(Long updateBy);

    @OldChain
    RoleDraft setUpdateTime(LocalDateTime updateTime);

    /**
     * 角色名称
     */
    @OldChain
    RoleDraft setName(String name);

    /**
     * 角色标识
     */
    @OldChain
    RoleDraft setCode(String code);

    /**
     * 角色状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    @OldChain
    RoleDraft setStatus(CommonStatus status);

    /**
     * 描述
     */
    @OldChain
    RoleDraft setDescription(String description);

    /**
     * 逻辑删除
     */
    @OldChain
    RoleDraft setDeleted(boolean deleted);

    List<UserDraft> users(boolean autoCreate);

    /**
     * 用户列表
     */
    @OldChain
    RoleDraft setUsers(List<User> users);

    @OldChain
    RoleDraft addIntoUsers(DraftConsumer<UserDraft> block);

    @OldChain
    RoleDraft addIntoUsers(User base, DraftConsumer<UserDraft> block);

    List<PermissionDraft> permissions(boolean autoCreate);

    /**
     * 权限列表
     */
    @OldChain
    RoleDraft setPermissions(List<Permission> permissions);

    @OldChain
    RoleDraft addIntoPermissions(DraftConsumer<PermissionDraft> block);

    @OldChain
    RoleDraft addIntoPermissions(Permission base, DraftConsumer<PermissionDraft> block);

    @GeneratedBy(
            type = Role.class
    )
    class Producer {
        static final Producer INSTANCE = new Producer();

        public static final int SLOT_ID = 4;

        public static final int SLOT_CREATE_BY = 0;

        public static final int SLOT_CREATE_TIME = 1;

        public static final int SLOT_UPDATE_BY = 2;

        public static final int SLOT_UPDATE_TIME = 3;

        public static final int SLOT_NAME = 5;

        public static final int SLOT_CODE = 6;

        public static final int SLOT_STATUS = 7;

        public static final int SLOT_DESCRIPTION = 8;

        public static final int SLOT_DELETED = 9;

        public static final int SLOT_USERS = 10;

        public static final int SLOT_PERMISSIONS = 11;

        public static final ImmutableType TYPE = ImmutableType
            .newBuilder(
                "0.10.6",
                Role.class,
                Collections.singleton(BaseEntityDraft.Producer.TYPE),
                (ctx, base) -> new DraftImpl(ctx, (Role)base)
            )
            .redefine("createBy", SLOT_CREATE_BY)
            .redefine("createTime", SLOT_CREATE_TIME)
            .redefine("updateBy", SLOT_UPDATE_BY)
            .redefine("updateTime", SLOT_UPDATE_TIME)
            .id(SLOT_ID, "id", long.class)
            .key(SLOT_NAME, "name", String.class, false)
            .key(SLOT_CODE, "code", String.class, false)
            .add(SLOT_STATUS, "status", ImmutablePropCategory.SCALAR, CommonStatus.class, false)
            .add(SLOT_DESCRIPTION, "description", ImmutablePropCategory.SCALAR, String.class, true)
            .logicalDeleted(SLOT_DELETED, "deleted", boolean.class, false)
            .add(SLOT_USERS, "users", ManyToMany.class, User.class, false)
            .add(SLOT_PERMISSIONS, "permissions", ManyToMany.class, Permission.class, false)
            .build();

        private Producer() {
        }

        public Role produce(DraftConsumer<RoleDraft> block) {
            return (Role)Internal.produce(TYPE, null, block);
        }

        public Role produce(Role base, DraftConsumer<RoleDraft> block) {
            return (Role)Internal.produce(TYPE, base, block);
        }

        public Role produce(boolean resolveImmediately, DraftConsumer<RoleDraft> block) {
            return (Role)Internal.produce(TYPE, null, resolveImmediately, block);
        }

        public Role produce(Role base, boolean resolveImmediately, DraftConsumer<RoleDraft> block) {
            return (Role)Internal.produce(TYPE, base, resolveImmediately, block);
        }

        /**
         * Class, not interface, for free-marker
         */
        @GeneratedBy(
                type = Role.class
        )
        @JsonPropertyOrder({"dummyPropForJacksonError__", "createBy", "createTime", "updateBy", "updateTime", "id", "name", "code", "status", "description", "deleted", "users", "permissions"})
        public abstract static class Implementor implements Role, ImmutableSpi {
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
                    case SLOT_NAME:
                    		return name();
                    case SLOT_CODE:
                    		return code();
                    case SLOT_STATUS:
                    		return status();
                    case SLOT_DESCRIPTION:
                    		return description();
                    case SLOT_DELETED:
                    		return (Boolean)deleted();
                    case SLOT_USERS:
                    		return users();
                    case SLOT_PERMISSIONS:
                    		return permissions();
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Role\": \"" + prop + "\"");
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
                    case "name":
                    		return name();
                    case "code":
                    		return code();
                    case "status":
                    		return status();
                    case "description":
                    		return description();
                    case "deleted":
                    		return (Boolean)deleted();
                    case "users":
                    		return users();
                    case "permissions":
                    		return permissions();
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Role\": \"" + prop + "\"");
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

            public final String getName() {
                return name();
            }

            public final String getCode() {
                return code();
            }

            public final CommonStatus getStatus() {
                return status();
            }

            @Nullable
            public final String getDescription() {
                return description();
            }

            public final boolean isDeleted() {
                return deleted();
            }

            public final List<User> getUsers() {
                return users();
            }

            public final List<Permission> getPermissions() {
                return permissions();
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
                type = Role.class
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

            String __nameValue;

            String __codeValue;

            CommonStatus __statusValue;

            String __descriptionValue;

            boolean __descriptionLoaded = false;

            boolean __deletedValue;

            boolean __deletedLoaded = false;

            NonSharedList<User> __usersValue;

            NonSharedList<Permission> __permissionsValue;

            @Override
            @JsonIgnore
            @Description("角色 ID")
            public long id() {
                if (!__idLoaded) {
                    throw new UnloadedException(Role.class, "id");
                }
                return __idValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public Long createBy() {
                if (!__createByLoaded) {
                    throw new UnloadedException(Role.class, "createBy");
                }
                return __createByValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public LocalDateTime createTime() {
                if (!__createTimeLoaded) {
                    throw new UnloadedException(Role.class, "createTime");
                }
                return __createTimeValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public Long updateBy() {
                if (!__updateByLoaded) {
                    throw new UnloadedException(Role.class, "updateBy");
                }
                return __updateByValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public LocalDateTime updateTime() {
                if (!__updateTimeLoaded) {
                    throw new UnloadedException(Role.class, "updateTime");
                }
                return __updateTimeValue;
            }

            @Override
            @JsonIgnore
            @Description("角色名称")
            public String name() {
                if (__nameValue == null) {
                    throw new UnloadedException(Role.class, "name");
                }
                return __nameValue;
            }

            @Override
            @JsonIgnore
            @Description("角色标识")
            public String code() {
                if (__codeValue == null) {
                    throw new UnloadedException(Role.class, "code");
                }
                return __codeValue;
            }

            @Override
            @JsonIgnore
            @Description("角色状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED")
            public CommonStatus status() {
                if (__statusValue == null) {
                    throw new UnloadedException(Role.class, "status");
                }
                return __statusValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            @Description("描述")
            public String description() {
                if (!__descriptionLoaded) {
                    throw new UnloadedException(Role.class, "description");
                }
                return __descriptionValue;
            }

            @Override
            @JsonIgnore
            @Description("逻辑删除")
            public boolean deleted() {
                if (!__deletedLoaded) {
                    throw new UnloadedException(Role.class, "deleted");
                }
                return __deletedValue;
            }

            @Override
            @JsonIgnore
            @Description("用户列表")
            public List<User> users() {
                if (__usersValue == null) {
                    throw new UnloadedException(Role.class, "users");
                }
                return __usersValue;
            }

            @Override
            @JsonIgnore
            @Description("权限列表")
            public List<Permission> permissions() {
                if (__permissionsValue == null) {
                    throw new UnloadedException(Role.class, "permissions");
                }
                return __permissionsValue;
            }

            @Override
            public Impl clone() {
                try {
                    Impl copy = (Impl) super.clone();
                    Visibility originalVisibility = this.__visibility;
                    if (originalVisibility != null) {
                        Visibility newVisibility = Visibility.of(12);
                        for (int propId = 0; propId < 12; propId++) {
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
                    case SLOT_NAME:
                    		return __nameValue != null;
                    case SLOT_CODE:
                    		return __codeValue != null;
                    case SLOT_STATUS:
                    		return __statusValue != null;
                    case SLOT_DESCRIPTION:
                    		return __descriptionLoaded;
                    case SLOT_DELETED:
                    		return __deletedLoaded;
                    case SLOT_USERS:
                    		return __usersValue != null;
                    case SLOT_PERMISSIONS:
                    		return __permissionsValue != null;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Role\": \"" + prop + "\"");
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
                    case "name":
                    		return __nameValue != null;
                    case "code":
                    		return __codeValue != null;
                    case "status":
                    		return __statusValue != null;
                    case "description":
                    		return __descriptionLoaded;
                    case "deleted":
                    		return __deletedLoaded;
                    case "users":
                    		return __usersValue != null;
                    case "permissions":
                    		return __permissionsValue != null;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Role\": \"" + prop + "\"");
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
                    case SLOT_NAME:
                    		return __visibility.visible(SLOT_NAME);
                    case SLOT_CODE:
                    		return __visibility.visible(SLOT_CODE);
                    case SLOT_STATUS:
                    		return __visibility.visible(SLOT_STATUS);
                    case SLOT_DESCRIPTION:
                    		return __visibility.visible(SLOT_DESCRIPTION);
                    case SLOT_DELETED:
                    		return __visibility.visible(SLOT_DELETED);
                    case SLOT_USERS:
                    		return __visibility.visible(SLOT_USERS);
                    case SLOT_PERMISSIONS:
                    		return __visibility.visible(SLOT_PERMISSIONS);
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
                    case "name":
                    		return __visibility.visible(SLOT_NAME);
                    case "code":
                    		return __visibility.visible(SLOT_CODE);
                    case "status":
                    		return __visibility.visible(SLOT_STATUS);
                    case "description":
                    		return __visibility.visible(SLOT_DESCRIPTION);
                    case "deleted":
                    		return __visibility.visible(SLOT_DELETED);
                    case "users":
                    		return __visibility.visible(SLOT_USERS);
                    case "permissions":
                    		return __visibility.visible(SLOT_PERMISSIONS);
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
                if (__nameValue != null) {
                    hash = 31 * hash + __nameValue.hashCode();
                }
                if (__codeValue != null) {
                    hash = 31 * hash + __codeValue.hashCode();
                }
                if (__statusValue != null) {
                    hash = 31 * hash + __statusValue.hashCode();
                }
                if (__descriptionLoaded && __descriptionValue != null) {
                    hash = 31 * hash + __descriptionValue.hashCode();
                }
                if (__deletedLoaded) {
                    hash = 31 * hash + Boolean.hashCode(__deletedValue);
                }
                if (__usersValue != null) {
                    hash = 31 * hash + __usersValue.hashCode();
                }
                if (__permissionsValue != null) {
                    hash = 31 * hash + __permissionsValue.hashCode();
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
                if (__nameValue != null) {
                    hash = 31 * hash + System.identityHashCode(__nameValue);
                }
                if (__codeValue != null) {
                    hash = 31 * hash + System.identityHashCode(__codeValue);
                }
                if (__statusValue != null) {
                    hash = 31 * hash + System.identityHashCode(__statusValue);
                }
                if (__descriptionLoaded) {
                    hash = 31 * hash + System.identityHashCode(__descriptionValue);
                }
                if (__deletedLoaded) {
                    hash = 31 * hash + Boolean.hashCode(__deletedValue);
                }
                if (__usersValue != null) {
                    hash = 31 * hash + System.identityHashCode(__usersValue);
                }
                if (__permissionsValue != null) {
                    hash = 31 * hash + System.identityHashCode(__permissionsValue);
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
                if (__isVisible(PropId.byIndex(SLOT_NAME)) != __other.__isVisible(PropId.byIndex(SLOT_NAME))) {
                    return false;
                }
                boolean __nameLoaded = __nameValue != null;
                if (__nameLoaded != __other.__isLoaded(PropId.byIndex(SLOT_NAME))) {
                    return false;
                }
                if (__nameLoaded && !Objects.equals(__nameValue, __other.name())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_CODE)) != __other.__isVisible(PropId.byIndex(SLOT_CODE))) {
                    return false;
                }
                boolean __codeLoaded = __codeValue != null;
                if (__codeLoaded != __other.__isLoaded(PropId.byIndex(SLOT_CODE))) {
                    return false;
                }
                if (__codeLoaded && !Objects.equals(__codeValue, __other.code())) {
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
                if (__isVisible(PropId.byIndex(SLOT_DESCRIPTION)) != __other.__isVisible(PropId.byIndex(SLOT_DESCRIPTION))) {
                    return false;
                }
                boolean __descriptionLoaded = this.__descriptionLoaded;
                if (__descriptionLoaded != __other.__isLoaded(PropId.byIndex(SLOT_DESCRIPTION))) {
                    return false;
                }
                if (__descriptionLoaded && !Objects.equals(__descriptionValue, __other.description())) {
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
                if (__isVisible(PropId.byIndex(SLOT_USERS)) != __other.__isVisible(PropId.byIndex(SLOT_USERS))) {
                    return false;
                }
                boolean __usersLoaded = __usersValue != null;
                if (__usersLoaded != __other.__isLoaded(PropId.byIndex(SLOT_USERS))) {
                    return false;
                }
                if (__usersLoaded && !Objects.equals(__usersValue, __other.users())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_PERMISSIONS)) != __other.__isVisible(PropId.byIndex(SLOT_PERMISSIONS))) {
                    return false;
                }
                boolean __permissionsLoaded = __permissionsValue != null;
                if (__permissionsLoaded != __other.__isLoaded(PropId.byIndex(SLOT_PERMISSIONS))) {
                    return false;
                }
                if (__permissionsLoaded && !Objects.equals(__permissionsValue, __other.permissions())) {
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
                if (__isVisible(PropId.byIndex(SLOT_NAME)) != __other.__isVisible(PropId.byIndex(SLOT_NAME))) {
                    return false;
                }
                boolean __nameLoaded = __nameValue != null;
                if (__nameLoaded != __other.__isLoaded(PropId.byIndex(SLOT_NAME))) {
                    return false;
                }
                if (__nameLoaded && __nameValue != __other.name()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_CODE)) != __other.__isVisible(PropId.byIndex(SLOT_CODE))) {
                    return false;
                }
                boolean __codeLoaded = __codeValue != null;
                if (__codeLoaded != __other.__isLoaded(PropId.byIndex(SLOT_CODE))) {
                    return false;
                }
                if (__codeLoaded && __codeValue != __other.code()) {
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
                if (__isVisible(PropId.byIndex(SLOT_DESCRIPTION)) != __other.__isVisible(PropId.byIndex(SLOT_DESCRIPTION))) {
                    return false;
                }
                boolean __descriptionLoaded = this.__descriptionLoaded;
                if (__descriptionLoaded != __other.__isLoaded(PropId.byIndex(SLOT_DESCRIPTION))) {
                    return false;
                }
                if (__descriptionLoaded && __descriptionValue != __other.description()) {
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
                if (__isVisible(PropId.byIndex(SLOT_USERS)) != __other.__isVisible(PropId.byIndex(SLOT_USERS))) {
                    return false;
                }
                boolean __usersLoaded = __usersValue != null;
                if (__usersLoaded != __other.__isLoaded(PropId.byIndex(SLOT_USERS))) {
                    return false;
                }
                if (__usersLoaded && __usersValue != __other.users()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_PERMISSIONS)) != __other.__isVisible(PropId.byIndex(SLOT_PERMISSIONS))) {
                    return false;
                }
                boolean __permissionsLoaded = __permissionsValue != null;
                if (__permissionsLoaded != __other.__isLoaded(PropId.byIndex(SLOT_PERMISSIONS))) {
                    return false;
                }
                if (__permissionsLoaded && __permissionsValue != __other.permissions()) {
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
                type = Role.class
        )
        private static class DraftImpl extends Implementor implements DraftSpi, RoleDraft {
            private DraftContext __ctx;

            private Impl __base;

            private Impl __modified;

            private boolean __resolving;

            private Role __resolved;

            DraftImpl(DraftContext ctx, Role base) {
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
            public RoleDraft setId(long id) {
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
            public RoleDraft setCreateBy(Long createBy) {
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
            public RoleDraft setCreateTime(LocalDateTime createTime) {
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
            public RoleDraft setUpdateBy(Long updateBy) {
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
            public RoleDraft setUpdateTime(LocalDateTime updateTime) {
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
            public String name() {
                return (__modified!= null ? __modified : __base).name();
            }

            @Override
            public RoleDraft setName(String name) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                if (name == null) {
                    throw new IllegalArgumentException(
                        "'name' cannot be null, please specify non-null value or use nullable annotation to decorate this property"
                    );
                }
                Impl __tmpModified = __modified();
                __tmpModified.__nameValue = name;
                return this;
            }

            @Override
            @JsonIgnore
            public String code() {
                return (__modified!= null ? __modified : __base).code();
            }

            @Override
            public RoleDraft setCode(String code) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                if (code == null) {
                    throw new IllegalArgumentException(
                        "'code' cannot be null, please specify non-null value or use nullable annotation to decorate this property"
                    );
                }
                Impl __tmpModified = __modified();
                __tmpModified.__codeValue = code;
                return this;
            }

            @Override
            @JsonIgnore
            public CommonStatus status() {
                return (__modified!= null ? __modified : __base).status();
            }

            @Override
            public RoleDraft setStatus(CommonStatus status) {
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
            @org.jspecify.annotations.Nullable
            public String description() {
                return (__modified!= null ? __modified : __base).description();
            }

            @Override
            public RoleDraft setDescription(String description) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__descriptionValue = description;
                __tmpModified.__descriptionLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            public boolean deleted() {
                return (__modified!= null ? __modified : __base).deleted();
            }

            @Override
            public RoleDraft setDeleted(boolean deleted) {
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
            public List<User> users() {
                return __ctx.toDraftList((__modified!= null ? __modified : __base).users(), User.class, true);
            }

            @Override
            public List<UserDraft> users(boolean autoCreate) {
                if (autoCreate && (!__isLoaded(PropId.byIndex(SLOT_USERS)))) {
                    setUsers(new ArrayList<>());
                }
                return __ctx.toDraftList((__modified!= null ? __modified : __base).users(), User.class, true);
            }

            @Override
            public RoleDraft setUsers(List<User> users) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                if (users == null) {
                    throw new IllegalArgumentException(
                        "'users' cannot be null, please specify non-null value or use nullable annotation to decorate this property"
                    );
                }
                Impl __tmpModified = __modified();
                __tmpModified.__usersValue = NonSharedList.of(__tmpModified.__usersValue, users);
                return this;
            }

            @Override
            public RoleDraft addIntoUsers(DraftConsumer<UserDraft> block) {
                addIntoUsers(null, block);
                return this;
            }

            @Override
            public RoleDraft addIntoUsers(User base, DraftConsumer<UserDraft> block) {
                users(true).add((UserDraft)UserDraft.$.produce(base, block));
                return this;
            }

            @Override
            @JsonIgnore
            public List<Permission> permissions() {
                return __ctx.toDraftList((__modified!= null ? __modified : __base).permissions(), Permission.class, true);
            }

            @Override
            public List<PermissionDraft> permissions(boolean autoCreate) {
                if (autoCreate && (!__isLoaded(PropId.byIndex(SLOT_PERMISSIONS)))) {
                    setPermissions(new ArrayList<>());
                }
                return __ctx.toDraftList((__modified!= null ? __modified : __base).permissions(), Permission.class, true);
            }

            @Override
            public RoleDraft setPermissions(List<Permission> permissions) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                if (permissions == null) {
                    throw new IllegalArgumentException(
                        "'permissions' cannot be null, please specify non-null value or use nullable annotation to decorate this property"
                    );
                }
                Impl __tmpModified = __modified();
                __tmpModified.__permissionsValue = NonSharedList.of(__tmpModified.__permissionsValue, permissions);
                return this;
            }

            @Override
            public RoleDraft addIntoPermissions(DraftConsumer<PermissionDraft> block) {
                addIntoPermissions(null, block);
                return this;
            }

            @Override
            public RoleDraft addIntoPermissions(Permission base,
                    DraftConsumer<PermissionDraft> block) {
                permissions(true).add((PermissionDraft)PermissionDraft.$.produce(base, block));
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
                    case SLOT_NAME:
                    		setName((String)value);break;
                    case SLOT_CODE:
                    		setCode((String)value);break;
                    case SLOT_STATUS:
                    		setStatus((CommonStatus)value);break;
                    case SLOT_DESCRIPTION:
                    		setDescription((String)value);break;
                    case SLOT_DELETED:
                    		if (value == null) throw new IllegalArgumentException("'deleted' cannot be null, if you want to set null, please use any annotation whose simple name is \"Nullable\" to decorate the property");
                            setDeleted((Boolean)value);
                            break;
                    case SLOT_USERS:
                    		setUsers((List<User>)value);break;
                    case SLOT_PERMISSIONS:
                    		setPermissions((List<Permission>)value);break;
                    default: throw new IllegalArgumentException("Illegal property id for \"com.surge.server.modules.system.entity.Role\": \"" + prop + "\"");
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
                    case "name":
                    		setName((String)value);break;
                    case "code":
                    		setCode((String)value);break;
                    case "status":
                    		setStatus((CommonStatus)value);break;
                    case "description":
                    		setDescription((String)value);break;
                    case "deleted":
                    		if (value == null) throw new IllegalArgumentException("'deleted' cannot be null, if you want to set null, please use any annotation whose simple name is \"Nullable\" to decorate the property");
                            setDeleted((Boolean)value);
                            break;
                    case "users":
                    		setUsers((List<User>)value);break;
                    case "permissions":
                    		setPermissions((List<Permission>)value);break;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Role\": \"" + prop + "\"");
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
                    __modified().__visibility = __visibility = Visibility.of(12);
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
                    case SLOT_NAME:
                    		__visibility.show(SLOT_NAME, visible);break;
                    case SLOT_CODE:
                    		__visibility.show(SLOT_CODE, visible);break;
                    case SLOT_STATUS:
                    		__visibility.show(SLOT_STATUS, visible);break;
                    case SLOT_DESCRIPTION:
                    		__visibility.show(SLOT_DESCRIPTION, visible);break;
                    case SLOT_DELETED:
                    		__visibility.show(SLOT_DELETED, visible);break;
                    case SLOT_USERS:
                    		__visibility.show(SLOT_USERS, visible);break;
                    case SLOT_PERMISSIONS:
                    		__visibility.show(SLOT_PERMISSIONS, visible);break;
                    default: throw new IllegalArgumentException(
                                "Illegal property id for \"com.surge.server.modules.system.entity.Role\": \"" + 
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
                    __modified().__visibility = __visibility = Visibility.of(12);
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
                    case "name":
                    		__visibility.show(SLOT_NAME, visible);break;
                    case "code":
                    		__visibility.show(SLOT_CODE, visible);break;
                    case "status":
                    		__visibility.show(SLOT_STATUS, visible);break;
                    case "description":
                    		__visibility.show(SLOT_DESCRIPTION, visible);break;
                    case "deleted":
                    		__visibility.show(SLOT_DELETED, visible);break;
                    case "users":
                    		__visibility.show(SLOT_USERS, visible);break;
                    case "permissions":
                    		__visibility.show(SLOT_PERMISSIONS, visible);break;
                    default: throw new IllegalArgumentException(
                                "Illegal property name for \"com.surge.server.modules.system.entity.Role\": \"" + 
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
                    case SLOT_NAME:
                    		__modified().__nameValue = null;break;
                    case SLOT_CODE:
                    		__modified().__codeValue = null;break;
                    case SLOT_STATUS:
                    		__modified().__statusValue = null;break;
                    case SLOT_DESCRIPTION:
                    		__modified().__descriptionValue = null;
                    __modified().__descriptionLoaded = false;break;
                    case SLOT_DELETED:
                    		__modified().__deletedValue = false;
                    __modified().__deletedLoaded = false;break;
                    case SLOT_USERS:
                    		__modified().__usersValue = null;break;
                    case SLOT_PERMISSIONS:
                    		__modified().__permissionsValue = null;break;
                    default: throw new IllegalArgumentException("Illegal property id for \"com.surge.server.modules.system.entity.Role\": \"" + prop + "\", it does not exist or its loaded state is not controllable");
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
                    case "name":
                    		__modified().__nameValue = null;break;
                    case "code":
                    		__modified().__codeValue = null;break;
                    case "status":
                    		__modified().__statusValue = null;break;
                    case "description":
                    		__modified().__descriptionValue = null;
                    __modified().__descriptionLoaded = false;break;
                    case "deleted":
                    		__modified().__deletedValue = false;
                    __modified().__deletedLoaded = false;break;
                    case "users":
                    		__modified().__usersValue = null;break;
                    case "permissions":
                    		__modified().__permissionsValue = null;break;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Role\": \"" + prop + "\", it does not exist or its loaded state is not controllable");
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
                        if (base.__isLoaded(PropId.byIndex(SLOT_USERS))) {
                            List<User> oldValue = base.users();
                            List<User> newValue = __ctx.resolveList(oldValue);
                            if (oldValue != newValue) {
                                setUsers(newValue);
                            }
                        }
                        if (base.__isLoaded(PropId.byIndex(SLOT_PERMISSIONS))) {
                            List<Permission> oldValue = base.permissions();
                            List<Permission> newValue = __ctx.resolveList(oldValue);
                            if (oldValue != newValue) {
                                setPermissions(newValue);
                            }
                        }
                        __tmpModified = __modified;
                    }
                    else {
                        __tmpModified.__usersValue = NonSharedList.of(__tmpModified.__usersValue, __ctx.resolveList(__tmpModified.__usersValue));
                        __tmpModified.__permissionsValue = NonSharedList.of(__tmpModified.__permissionsValue, __ctx.resolveList(__tmpModified.__permissionsValue));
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
            type = Role.class
    )
    class Builder {
        private final Producer.DraftImpl __draft;

        public Builder() {
            this(null);
        }

        public Builder(@org.jspecify.annotations.Nullable Role base) {
            __draft = new Producer.DraftImpl(null, base);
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

        public Builder name(@NonNull String name) {
            if (name != null) {
                __draft.setName(name);
            }
            return this;
        }

        public Builder code(@NonNull String code) {
            if (code != null) {
                __draft.setCode(code);
            }
            return this;
        }

        public Builder status(@NonNull CommonStatus status) {
            if (status != null) {
                __draft.setStatus(status);
            }
            return this;
        }

        public Builder description(@org.jspecify.annotations.Nullable String description) {
            __draft.setDescription(description);
            return this;
        }

        public Builder deleted(@NonNull Boolean deleted) {
            if (deleted != null) {
                __draft.setDeleted(deleted);
            }
            return this;
        }

        public Builder users(@NonNull List<User> users) {
            if (users != null) {
                __draft.setUsers(users);
            }
            return this;
        }

        public Builder permissions(@NonNull List<Permission> permissions) {
            if (permissions != null) {
                __draft.setPermissions(permissions);
            }
            return this;
        }

        public Role build() {
            return (Role)__draft.__modified();
        }
    }
}
