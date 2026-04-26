package com.surge.server.modules.system.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.surge.server.common.enums.CommonStatus;
import com.surge.server.infra.orm.entity.BaseEntityDraft;
import com.surge.server.modules.system.enums.OrganizationType;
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
import java.util.Collections;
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
import org.babyfish.jimmer.runtime.Visibility;
import org.babyfish.jimmer.sql.ManyToOne;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@GeneratedBy(
        type = Organization.class
)
public interface OrganizationDraft extends Organization, BaseEntityDraft {
    OrganizationDraft.Producer $ = Producer.INSTANCE;

    /**
     * 组织 ID
     */
    @OldChain
    OrganizationDraft setId(long id);

    @OldChain
    OrganizationDraft setCreateBy(Long createBy);

    @OldChain
    OrganizationDraft setCreateTime(LocalDateTime createTime);

    @OldChain
    OrganizationDraft setUpdateBy(Long updateBy);

    @OldChain
    OrganizationDraft setUpdateTime(LocalDateTime updateTime);

    /**
     * 父组织 ID
     */
    @OldChain
    OrganizationDraft setParentId(Long parentId);

    /**
     * 组织名称
     */
    @OldChain
    OrganizationDraft setName(String name);

    /**
     * 组织状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    @OldChain
    OrganizationDraft setStatus(CommonStatus status);

    /**
     * 组织类型
     */
    @OldChain
    OrganizationDraft setType(OrganizationType type);

    /**
     * 逻辑删除
     */
    @OldChain
    OrganizationDraft setDeleted(boolean deleted);

    @Nullable
    OrganizationDraft parent();

    OrganizationDraft parent(boolean autoCreate);

    @OldChain
    OrganizationDraft setParent(Organization parent);

    @OldChain
    OrganizationDraft applyParent(DraftConsumer<OrganizationDraft> block);

    @OldChain
    OrganizationDraft applyParent(Organization base, DraftConsumer<OrganizationDraft> block);

    @GeneratedBy(
            type = Organization.class
    )
    class Producer {
        static final Producer INSTANCE = new Producer();

        public static final int SLOT_ID = 4;

        public static final int SLOT_CREATE_BY = 0;

        public static final int SLOT_CREATE_TIME = 1;

        public static final int SLOT_UPDATE_BY = 2;

        public static final int SLOT_UPDATE_TIME = 3;

        public static final int SLOT_PARENT_ID = 5;

        public static final int SLOT_NAME = 6;

        public static final int SLOT_STATUS = 7;

        public static final int SLOT_TYPE = 8;

        public static final int SLOT_DELETED = 9;

        public static final int SLOT_PARENT = 10;

        public static final ImmutableType TYPE = ImmutableType
            .newBuilder(
                "0.10.6",
                Organization.class,
                Collections.singleton(BaseEntityDraft.Producer.TYPE),
                (ctx, base) -> new DraftImpl(ctx, (Organization)base)
            )
            .redefine("createBy", SLOT_CREATE_BY)
            .redefine("createTime", SLOT_CREATE_TIME)
            .redefine("updateBy", SLOT_UPDATE_BY)
            .redefine("updateTime", SLOT_UPDATE_TIME)
            .id(SLOT_ID, "id", long.class)
            .add(SLOT_PARENT_ID, "parentId", ImmutablePropCategory.SCALAR, Long.class, true)
            .add(SLOT_NAME, "name", ImmutablePropCategory.SCALAR, String.class, false)
            .add(SLOT_STATUS, "status", ImmutablePropCategory.SCALAR, CommonStatus.class, false)
            .add(SLOT_TYPE, "type", ImmutablePropCategory.SCALAR, OrganizationType.class, false)
            .logicalDeleted(SLOT_DELETED, "deleted", boolean.class, false)
            .add(SLOT_PARENT, "parent", ManyToOne.class, Organization.class, true)
            .build();

        private Producer() {
        }

        public Organization produce(DraftConsumer<OrganizationDraft> block) {
            return (Organization)Internal.produce(TYPE, null, block);
        }

        public Organization produce(Organization base, DraftConsumer<OrganizationDraft> block) {
            return (Organization)Internal.produce(TYPE, base, block);
        }

        public Organization produce(boolean resolveImmediately,
                DraftConsumer<OrganizationDraft> block) {
            return (Organization)Internal.produce(TYPE, null, resolveImmediately, block);
        }

        public Organization produce(Organization base, boolean resolveImmediately,
                DraftConsumer<OrganizationDraft> block) {
            return (Organization)Internal.produce(TYPE, base, resolveImmediately, block);
        }

        /**
         * Class, not interface, for free-marker
         */
        @GeneratedBy(
                type = Organization.class
        )
        @JsonPropertyOrder({"dummyPropForJacksonError__", "createBy", "createTime", "updateBy", "updateTime", "id", "parentId", "name", "status", "type", "deleted", "parent"})
        public abstract static class Implementor implements Organization, ImmutableSpi {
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
                    case SLOT_PARENT_ID:
                    		return parentId();
                    case SLOT_NAME:
                    		return name();
                    case SLOT_STATUS:
                    		return status();
                    case SLOT_TYPE:
                    		return type();
                    case SLOT_DELETED:
                    		return (Boolean)deleted();
                    case SLOT_PARENT:
                    		return parent();
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Organization\": \"" + prop + "\"");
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
                    case "parentId":
                    		return parentId();
                    case "name":
                    		return name();
                    case "status":
                    		return status();
                    case "type":
                    		return type();
                    case "deleted":
                    		return (Boolean)deleted();
                    case "parent":
                    		return parent();
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Organization\": \"" + prop + "\"");
                }
            }

            public final long getId() {
                return id();
            }

            @jakarta.annotation.Nullable
            public final Long getCreateBy() {
                return createBy();
            }

            @jakarta.annotation.Nullable
            public final LocalDateTime getCreateTime() {
                return createTime();
            }

            @jakarta.annotation.Nullable
            public final Long getUpdateBy() {
                return updateBy();
            }

            @jakarta.annotation.Nullable
            public final LocalDateTime getUpdateTime() {
                return updateTime();
            }

            @org.jetbrains.annotations.Nullable
            public final Long getParentId() {
                return parentId();
            }

            public final String getName() {
                return name();
            }

            public final CommonStatus getStatus() {
                return status();
            }

            public final OrganizationType getType() {
                return type();
            }

            public final boolean isDeleted() {
                return deleted();
            }

            @org.jetbrains.annotations.Nullable
            public final Organization getParent() {
                return parent();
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
                type = Organization.class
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

            CommonStatus __statusValue;

            OrganizationType __typeValue;

            boolean __deletedValue;

            boolean __deletedLoaded = false;

            Organization __parentValue;

            boolean __parentLoaded = false;

            Impl() {
                __visibility = Visibility.of(11);
                __visibility.show(SLOT_PARENT_ID, false);
            }

            @Override
            @JsonIgnore
            @Description("组织 ID")
            public long id() {
                if (!__idLoaded) {
                    throw new UnloadedException(Organization.class, "id");
                }
                return __idValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            public Long createBy() {
                if (!__createByLoaded) {
                    throw new UnloadedException(Organization.class, "createBy");
                }
                return __createByValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            public LocalDateTime createTime() {
                if (!__createTimeLoaded) {
                    throw new UnloadedException(Organization.class, "createTime");
                }
                return __createTimeValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            public Long updateBy() {
                if (!__updateByLoaded) {
                    throw new UnloadedException(Organization.class, "updateBy");
                }
                return __updateByValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            public LocalDateTime updateTime() {
                if (!__updateTimeLoaded) {
                    throw new UnloadedException(Organization.class, "updateTime");
                }
                return __updateTimeValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            @Description("父组织 ID")
            public Long parentId() {
                Organization __target = parent();
                return __target != null ? __target.id() : null;
            }

            @Override
            @JsonIgnore
            @Description("组织名称")
            public String name() {
                if (__nameValue == null) {
                    throw new UnloadedException(Organization.class, "name");
                }
                return __nameValue;
            }

            @Override
            @JsonIgnore
            @Description("组织状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED")
            public CommonStatus status() {
                if (__statusValue == null) {
                    throw new UnloadedException(Organization.class, "status");
                }
                return __statusValue;
            }

            @Override
            @JsonIgnore
            @Description("组织类型")
            public OrganizationType type() {
                if (__typeValue == null) {
                    throw new UnloadedException(Organization.class, "type");
                }
                return __typeValue;
            }

            @Override
            @JsonIgnore
            @Description("逻辑删除")
            public boolean deleted() {
                if (!__deletedLoaded) {
                    throw new UnloadedException(Organization.class, "deleted");
                }
                return __deletedValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            public Organization parent() {
                if (!__parentLoaded) {
                    throw new UnloadedException(Organization.class, "parent");
                }
                return __parentValue;
            }

            @Override
            public Impl clone() {
                try {
                    Impl copy = (Impl) super.clone();
                    Visibility originalVisibility = this.__visibility;
                    if (originalVisibility != null) {
                        Visibility newVisibility = Visibility.of(11);
                        for (int propId = 0; propId < 11; propId++) {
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
                    case SLOT_PARENT_ID:
                    		return __isLoaded(PropId.byIndex(SLOT_PARENT)) && (parent() == null || 
                            	((ImmutableSpi)parent()).__isLoaded(PropId.byIndex(Producer.SLOT_ID)));
                    case SLOT_NAME:
                    		return __nameValue != null;
                    case SLOT_STATUS:
                    		return __statusValue != null;
                    case SLOT_TYPE:
                    		return __typeValue != null;
                    case SLOT_DELETED:
                    		return __deletedLoaded;
                    case SLOT_PARENT:
                    		return __parentLoaded;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Organization\": \"" + prop + "\"");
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
                    case "parentId":
                    		return __isLoaded(PropId.byIndex(SLOT_PARENT)) && (parent() == null || 
                            	((ImmutableSpi)parent()).__isLoaded(PropId.byIndex(Producer.SLOT_ID)));
                    case "name":
                    		return __nameValue != null;
                    case "status":
                    		return __statusValue != null;
                    case "type":
                    		return __typeValue != null;
                    case "deleted":
                    		return __deletedLoaded;
                    case "parent":
                    		return __parentLoaded;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Organization\": \"" + prop + "\"");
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
                    case SLOT_PARENT_ID:
                    		return __visibility.visible(SLOT_PARENT_ID);
                    case SLOT_NAME:
                    		return __visibility.visible(SLOT_NAME);
                    case SLOT_STATUS:
                    		return __visibility.visible(SLOT_STATUS);
                    case SLOT_TYPE:
                    		return __visibility.visible(SLOT_TYPE);
                    case SLOT_DELETED:
                    		return __visibility.visible(SLOT_DELETED);
                    case SLOT_PARENT:
                    		return __visibility.visible(SLOT_PARENT);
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
                    case "parentId":
                    		return __visibility.visible(SLOT_PARENT_ID);
                    case "name":
                    		return __visibility.visible(SLOT_NAME);
                    case "status":
                    		return __visibility.visible(SLOT_STATUS);
                    case "type":
                    		return __visibility.visible(SLOT_TYPE);
                    case "deleted":
                    		return __visibility.visible(SLOT_DELETED);
                    case "parent":
                    		return __visibility.visible(SLOT_PARENT);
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
                if (__statusValue != null) {
                    hash = 31 * hash + __statusValue.hashCode();
                }
                if (__typeValue != null) {
                    hash = 31 * hash + __typeValue.hashCode();
                }
                if (__deletedLoaded) {
                    hash = 31 * hash + Boolean.hashCode(__deletedValue);
                }
                if (__parentLoaded && __parentValue != null) {
                    hash = 31 * hash + __parentValue.hashCode();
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
                if (__statusValue != null) {
                    hash = 31 * hash + System.identityHashCode(__statusValue);
                }
                if (__typeValue != null) {
                    hash = 31 * hash + System.identityHashCode(__typeValue);
                }
                if (__deletedLoaded) {
                    hash = 31 * hash + Boolean.hashCode(__deletedValue);
                }
                if (__parentLoaded) {
                    hash = 31 * hash + System.identityHashCode(__parentValue);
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
                if (__isVisible(PropId.byIndex(SLOT_PARENT_ID)) != __other.__isVisible(PropId.byIndex(SLOT_PARENT_ID))) {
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
                if (__isVisible(PropId.byIndex(SLOT_TYPE)) != __other.__isVisible(PropId.byIndex(SLOT_TYPE))) {
                    return false;
                }
                boolean __typeLoaded = __typeValue != null;
                if (__typeLoaded != __other.__isLoaded(PropId.byIndex(SLOT_TYPE))) {
                    return false;
                }
                if (__typeLoaded && !Objects.equals(__typeValue, __other.type())) {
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
                if (__isVisible(PropId.byIndex(SLOT_PARENT)) != __other.__isVisible(PropId.byIndex(SLOT_PARENT))) {
                    return false;
                }
                boolean __parentLoaded = this.__parentLoaded;
                if (__parentLoaded != __other.__isLoaded(PropId.byIndex(SLOT_PARENT))) {
                    return false;
                }
                if (__parentLoaded && !Objects.equals(__parentValue, __other.parent())) {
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
                if (__isVisible(PropId.byIndex(SLOT_PARENT_ID)) != __other.__isVisible(PropId.byIndex(SLOT_PARENT_ID))) {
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
                if (__isVisible(PropId.byIndex(SLOT_TYPE)) != __other.__isVisible(PropId.byIndex(SLOT_TYPE))) {
                    return false;
                }
                boolean __typeLoaded = __typeValue != null;
                if (__typeLoaded != __other.__isLoaded(PropId.byIndex(SLOT_TYPE))) {
                    return false;
                }
                if (__typeLoaded && __typeValue != __other.type()) {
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
                if (__isVisible(PropId.byIndex(SLOT_PARENT)) != __other.__isVisible(PropId.byIndex(SLOT_PARENT))) {
                    return false;
                }
                boolean __parentLoaded = this.__parentLoaded;
                if (__parentLoaded != __other.__isLoaded(PropId.byIndex(SLOT_PARENT))) {
                    return false;
                }
                if (__parentLoaded && __parentValue != __other.parent()) {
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
                type = Organization.class
        )
        private static class DraftImpl extends Implementor implements DraftSpi, OrganizationDraft {
            private DraftContext __ctx;

            private Impl __base;

            private Impl __modified;

            private boolean __resolving;

            private Organization __resolved;

            DraftImpl(DraftContext ctx, Organization base) {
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
            public OrganizationDraft setId(long id) {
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
            @Nullable
            public Long createBy() {
                return (__modified!= null ? __modified : __base).createBy();
            }

            @Override
            public OrganizationDraft setCreateBy(Long createBy) {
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
            @Nullable
            public LocalDateTime createTime() {
                return (__modified!= null ? __modified : __base).createTime();
            }

            @Override
            public OrganizationDraft setCreateTime(LocalDateTime createTime) {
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
            @Nullable
            public Long updateBy() {
                return (__modified!= null ? __modified : __base).updateBy();
            }

            @Override
            public OrganizationDraft setUpdateBy(Long updateBy) {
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
            @Nullable
            public LocalDateTime updateTime() {
                return (__modified!= null ? __modified : __base).updateTime();
            }

            @Override
            public OrganizationDraft setUpdateTime(LocalDateTime updateTime) {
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
            @Nullable
            public Long parentId() {
                Organization __target = parent();
                return __target != null ? __target.id() : null;
            }

            @Override
            public OrganizationDraft setParentId(Long parentId) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                if (parentId != null) {
                    setParent(ImmutableObjects.makeIdOnly(Organization.class, parentId));
                } else {
                    setParent(null);
                }
                return this;
            }

            @Override
            @JsonIgnore
            public String name() {
                return (__modified!= null ? __modified : __base).name();
            }

            @Override
            public OrganizationDraft setName(String name) {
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
            public CommonStatus status() {
                return (__modified!= null ? __modified : __base).status();
            }

            @Override
            public OrganizationDraft setStatus(CommonStatus status) {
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
            public OrganizationType type() {
                return (__modified!= null ? __modified : __base).type();
            }

            @Override
            public OrganizationDraft setType(OrganizationType type) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                if (type == null) {
                    throw new IllegalArgumentException(
                        "'type' cannot be null, please specify non-null value or use nullable annotation to decorate this property"
                    );
                }
                Impl __tmpModified = __modified();
                __tmpModified.__typeValue = type;
                return this;
            }

            @Override
            @JsonIgnore
            public boolean deleted() {
                return (__modified!= null ? __modified : __base).deleted();
            }

            @Override
            public OrganizationDraft setDeleted(boolean deleted) {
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
            @Nullable
            public OrganizationDraft parent() {
                return __ctx.toDraftObject((__modified!= null ? __modified : __base).parent());
            }

            @Override
            public OrganizationDraft parent(boolean autoCreate) {
                if (autoCreate && (!__isLoaded(PropId.byIndex(SLOT_PARENT)) || parent() == null)) {
                    setParent(OrganizationDraft.$.produce(null, null));
                }
                return __ctx.toDraftObject((__modified!= null ? __modified : __base).parent());
            }

            @Override
            public OrganizationDraft setParent(Organization parent) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__parentValue = parent;
                __tmpModified.__parentLoaded = true;
                return this;
            }

            @Override
            public OrganizationDraft applyParent(DraftConsumer<OrganizationDraft> block) {
                applyParent(null, block);
                return this;
            }

            @Override
            public OrganizationDraft applyParent(Organization base,
                    DraftConsumer<OrganizationDraft> block) {
                setParent(OrganizationDraft.$.produce(base, block));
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
                    case SLOT_PARENT_ID:
                    		setParentId((Long)value);break;
                    case SLOT_NAME:
                    		setName((String)value);break;
                    case SLOT_STATUS:
                    		setStatus((CommonStatus)value);break;
                    case SLOT_TYPE:
                    		setType((OrganizationType)value);break;
                    case SLOT_DELETED:
                    		if (value == null) throw new IllegalArgumentException("'deleted' cannot be null, if you want to set null, please use any annotation whose simple name is \"Nullable\" to decorate the property");
                            setDeleted((Boolean)value);
                            break;
                    case SLOT_PARENT:
                    		setParent((Organization)value);break;
                    default: throw new IllegalArgumentException("Illegal property id for \"com.surge.server.modules.system.entity.Organization\": \"" + prop + "\"");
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
                    case "parentId":
                    		setParentId((Long)value);break;
                    case "name":
                    		setName((String)value);break;
                    case "status":
                    		setStatus((CommonStatus)value);break;
                    case "type":
                    		setType((OrganizationType)value);break;
                    case "deleted":
                    		if (value == null) throw new IllegalArgumentException("'deleted' cannot be null, if you want to set null, please use any annotation whose simple name is \"Nullable\" to decorate the property");
                            setDeleted((Boolean)value);
                            break;
                    case "parent":
                    		setParent((Organization)value);break;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Organization\": \"" + prop + "\"");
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
                    __modified().__visibility = __visibility = Visibility.of(11);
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
                    case SLOT_PARENT_ID:
                    		__visibility.show(SLOT_PARENT_ID, visible);break;
                    case SLOT_NAME:
                    		__visibility.show(SLOT_NAME, visible);break;
                    case SLOT_STATUS:
                    		__visibility.show(SLOT_STATUS, visible);break;
                    case SLOT_TYPE:
                    		__visibility.show(SLOT_TYPE, visible);break;
                    case SLOT_DELETED:
                    		__visibility.show(SLOT_DELETED, visible);break;
                    case SLOT_PARENT:
                    		__visibility.show(SLOT_PARENT, visible);break;
                    default: throw new IllegalArgumentException(
                                "Illegal property id for \"com.surge.server.modules.system.entity.Organization\": \"" + 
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
                    __modified().__visibility = __visibility = Visibility.of(11);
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
                    case "parentId":
                    		__visibility.show(SLOT_PARENT_ID, visible);break;
                    case "name":
                    		__visibility.show(SLOT_NAME, visible);break;
                    case "status":
                    		__visibility.show(SLOT_STATUS, visible);break;
                    case "type":
                    		__visibility.show(SLOT_TYPE, visible);break;
                    case "deleted":
                    		__visibility.show(SLOT_DELETED, visible);break;
                    case "parent":
                    		__visibility.show(SLOT_PARENT, visible);break;
                    default: throw new IllegalArgumentException(
                                "Illegal property name for \"com.surge.server.modules.system.entity.Organization\": \"" + 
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
                    case SLOT_PARENT_ID:
                    		__unload(PropId.byIndex(SLOT_PARENT));break;
                    case SLOT_NAME:
                    		__modified().__nameValue = null;break;
                    case SLOT_STATUS:
                    		__modified().__statusValue = null;break;
                    case SLOT_TYPE:
                    		__modified().__typeValue = null;break;
                    case SLOT_DELETED:
                    		__modified().__deletedValue = false;
                    __modified().__deletedLoaded = false;break;
                    case SLOT_PARENT:
                    		__modified().__parentValue = null;
                    __modified().__parentLoaded = false;break;
                    default: throw new IllegalArgumentException("Illegal property id for \"com.surge.server.modules.system.entity.Organization\": \"" + prop + "\", it does not exist or its loaded state is not controllable");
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
                    case "parentId":
                    		__unload(PropId.byIndex(SLOT_PARENT));break;
                    case "name":
                    		__modified().__nameValue = null;break;
                    case "status":
                    		__modified().__statusValue = null;break;
                    case "type":
                    		__modified().__typeValue = null;break;
                    case "deleted":
                    		__modified().__deletedValue = false;
                    __modified().__deletedLoaded = false;break;
                    case "parent":
                    		__modified().__parentValue = null;
                    __modified().__parentLoaded = false;break;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Organization\": \"" + prop + "\", it does not exist or its loaded state is not controllable");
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
                        if (base.__isLoaded(PropId.byIndex(SLOT_PARENT))) {
                            Organization oldValue = base.parent();
                            Organization newValue = __ctx.resolveObject(oldValue);
                            if (oldValue != newValue) {
                                setParent(newValue);
                            }
                        }
                        __tmpModified = __modified;
                    }
                    else {
                        __tmpModified.__parentValue = __ctx.resolveObject(__tmpModified.__parentValue);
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
            type = Organization.class
    )
    class Builder {
        private final Producer.DraftImpl __draft;

        public Builder() {
            this(null);
        }

        public Builder(@Nullable Organization base) {
            __draft = new Producer.DraftImpl(null, base);
            __draft.__show(PropId.byIndex(Producer.SLOT_PARENT_ID), false);
            __draft.__show(PropId.byIndex(Producer.SLOT_PARENT), false);
        }

        public Builder id(@NonNull Long id) {
            if (id != null) {
                __draft.setId(id);
            }
            return this;
        }

        public Builder createBy(@Nullable Long createBy) {
            __draft.setCreateBy(createBy);
            return this;
        }

        public Builder createTime(@Nullable LocalDateTime createTime) {
            __draft.setCreateTime(createTime);
            return this;
        }

        public Builder updateBy(@Nullable Long updateBy) {
            __draft.setUpdateBy(updateBy);
            return this;
        }

        public Builder updateTime(@Nullable LocalDateTime updateTime) {
            __draft.setUpdateTime(updateTime);
            return this;
        }

        public Builder parentId(@Nullable Long parentId) {
            __draft.setParentId(parentId);
            __draft.__show(PropId.byIndex(Producer.SLOT_PARENT_ID), true);
            return this;
        }

        public Builder name(@NonNull String name) {
            if (name != null) {
                __draft.setName(name);
            }
            return this;
        }

        public Builder status(@NonNull CommonStatus status) {
            if (status != null) {
                __draft.setStatus(status);
            }
            return this;
        }

        public Builder type(@NonNull OrganizationType type) {
            if (type != null) {
                __draft.setType(type);
            }
            return this;
        }

        public Builder deleted(@NonNull Boolean deleted) {
            if (deleted != null) {
                __draft.setDeleted(deleted);
            }
            return this;
        }

        public Builder parent(@Nullable Organization parent) {
            __draft.setParent(parent);
            __draft.__show(PropId.byIndex(Producer.SLOT_PARENT), true);
            return this;
        }

        public Organization build() {
            return (Organization)__draft.__modified();
        }
    }
}
