package com.surge.server.modules.system.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.surge.server.infra.orm.entity.BaseEntityDraft;
import com.surge.server.modules.system.enums.PermissionType;
import java.io.Serializable;
import java.lang.Boolean;
import java.lang.CloneNotSupportedException;
import java.lang.Cloneable;
import java.lang.IllegalArgumentException;
import java.lang.IllegalStateException;
import java.lang.Integer;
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
        type = Permission.class
)
public interface PermissionDraft extends Permission, BaseEntityDraft {
    PermissionDraft.Producer $ = Producer.INSTANCE;

    /**
     * 权限 ID
     */
    @OldChain
    PermissionDraft setId(long id);

    @OldChain
    PermissionDraft setCreateBy(Long createBy);

    @OldChain
    PermissionDraft setCreateTime(LocalDateTime createTime);

    @OldChain
    PermissionDraft setUpdateBy(Long updateBy);

    @OldChain
    PermissionDraft setUpdateTime(LocalDateTime updateTime);

    /**
     * 菜单名称
     */
    @OldChain
    PermissionDraft setName(String name);

    /**
     * 父菜单 ID
     */
    @OldChain
    PermissionDraft setParentId(Long parentId);

    /**
     * 类型（DIRECTORY:目录 MENU:菜单 BUTTON:按钮）
     */
    @OldChain
    PermissionDraft setType(PermissionType type);

    /**
     * 路由地址 或 外链地址,仅对目录和菜单有效
     */
    @OldChain
    PermissionDraft setPath(String path);

    /**
     * 路径参数,仅对菜单有效
     */
    @OldChain
    PermissionDraft setPathParams(String pathParams);

    /**
     * 权限标识，仅对按钮有效
     */
    @OldChain
    PermissionDraft setPermission(String permission);

    /**
     * 图标,仅对目录和菜单有效
     */
    @OldChain
    PermissionDraft setIcon(String icon);

    /**
     * 固定标签栏上，仅对菜单有效
     */
    @OldChain
    PermissionDraft setAffixTab(Boolean affixTab);

    /**
     * 忽略权限，没有权限或者未登录的时候可以直接访问该页面，仅对菜单有效
     */
    @OldChain
    PermissionDraft setIgnoreAuth(Boolean ignoreAuth);

    /**
     * 是否缓存菜单，仅对菜单有效
     */
    @OldChain
    PermissionDraft setKeepAlive(Boolean keepAlive);

    /**
     * 内嵌地址，仅对菜单有效
     */
    @OldChain
    PermissionDraft setIframeSrc(String iframeSrc);

    /**
     * 是否自定义内嵌组件，仅对菜单有效且 iframeSrc 不为空
     */
    @OldChain
    PermissionDraft setCustomizeIframeComponent(Boolean customizeIframeComponent);

    /**
     * 隐藏菜单，但是可以通过路由访问
     */
    @OldChain
    PermissionDraft setHideMenu(Boolean hideMenu);

    /**
     * 禁用菜单，不能通过路由访问
     */
    @OldChain
    PermissionDraft setDisabledMenu(Boolean disabledMenu);

    /**
     * 排序
     */
    @OldChain
    PermissionDraft setSortNum(Integer sortNum);

    /**
     * 逻辑删除
     */
    @OldChain
    PermissionDraft setDeleted(boolean deleted);

    @Nullable
    PermissionDraft parent();

    PermissionDraft parent(boolean autoCreate);

    /**
     * 父权限
     */
    @OldChain
    PermissionDraft setParent(Permission parent);

    @OldChain
    PermissionDraft applyParent(DraftConsumer<PermissionDraft> block);

    @OldChain
    PermissionDraft applyParent(Permission base, DraftConsumer<PermissionDraft> block);

    @GeneratedBy(
            type = Permission.class
    )
    class Producer {
        static final Producer INSTANCE = new Producer();

        public static final int SLOT_ID = 4;

        public static final int SLOT_CREATE_BY = 0;

        public static final int SLOT_CREATE_TIME = 1;

        public static final int SLOT_UPDATE_BY = 2;

        public static final int SLOT_UPDATE_TIME = 3;

        public static final int SLOT_NAME = 5;

        public static final int SLOT_PARENT_ID = 6;

        public static final int SLOT_TYPE = 7;

        public static final int SLOT_PATH = 8;

        public static final int SLOT_PATH_PARAMS = 9;

        public static final int SLOT_PERMISSION = 10;

        public static final int SLOT_ICON = 11;

        public static final int SLOT_AFFIX_TAB = 12;

        public static final int SLOT_IGNORE_AUTH = 13;

        public static final int SLOT_KEEP_ALIVE = 14;

        public static final int SLOT_IFRAME_SRC = 15;

        public static final int SLOT_CUSTOMIZE_IFRAME_COMPONENT = 16;

        public static final int SLOT_HIDE_MENU = 17;

        public static final int SLOT_DISABLED_MENU = 18;

        public static final int SLOT_SORT_NUM = 19;

        public static final int SLOT_DELETED = 20;

        public static final int SLOT_PARENT = 21;

        public static final ImmutableType TYPE = ImmutableType
            .newBuilder(
                "0.10.6",
                Permission.class,
                Collections.singleton(BaseEntityDraft.Producer.TYPE),
                (ctx, base) -> new DraftImpl(ctx, (Permission)base)
            )
            .redefine("createBy", SLOT_CREATE_BY)
            .redefine("createTime", SLOT_CREATE_TIME)
            .redefine("updateBy", SLOT_UPDATE_BY)
            .redefine("updateTime", SLOT_UPDATE_TIME)
            .id(SLOT_ID, "id", long.class)
            .add(SLOT_NAME, "name", ImmutablePropCategory.SCALAR, String.class, false)
            .add(SLOT_PARENT_ID, "parentId", ImmutablePropCategory.SCALAR, Long.class, true)
            .add(SLOT_TYPE, "type", ImmutablePropCategory.SCALAR, PermissionType.class, false)
            .add(SLOT_PATH, "path", ImmutablePropCategory.SCALAR, String.class, true)
            .add(SLOT_PATH_PARAMS, "pathParams", ImmutablePropCategory.SCALAR, String.class, true)
            .add(SLOT_PERMISSION, "permission", ImmutablePropCategory.SCALAR, String.class, true)
            .add(SLOT_ICON, "icon", ImmutablePropCategory.SCALAR, String.class, true)
            .add(SLOT_AFFIX_TAB, "affixTab", ImmutablePropCategory.SCALAR, Boolean.class, true)
            .add(SLOT_IGNORE_AUTH, "ignoreAuth", ImmutablePropCategory.SCALAR, Boolean.class, true)
            .add(SLOT_KEEP_ALIVE, "keepAlive", ImmutablePropCategory.SCALAR, Boolean.class, true)
            .add(SLOT_IFRAME_SRC, "iframeSrc", ImmutablePropCategory.SCALAR, String.class, true)
            .add(SLOT_CUSTOMIZE_IFRAME_COMPONENT, "customizeIframeComponent", ImmutablePropCategory.SCALAR, Boolean.class, true)
            .add(SLOT_HIDE_MENU, "hideMenu", ImmutablePropCategory.SCALAR, Boolean.class, true)
            .add(SLOT_DISABLED_MENU, "disabledMenu", ImmutablePropCategory.SCALAR, Boolean.class, true)
            .add(SLOT_SORT_NUM, "sortNum", ImmutablePropCategory.SCALAR, Integer.class, true)
            .logicalDeleted(SLOT_DELETED, "deleted", boolean.class, false)
            .add(SLOT_PARENT, "parent", ManyToOne.class, Permission.class, true)
            .build();

        private Producer() {
        }

        public Permission produce(DraftConsumer<PermissionDraft> block) {
            return (Permission)Internal.produce(TYPE, null, block);
        }

        public Permission produce(Permission base, DraftConsumer<PermissionDraft> block) {
            return (Permission)Internal.produce(TYPE, base, block);
        }

        public Permission produce(boolean resolveImmediately,
                DraftConsumer<PermissionDraft> block) {
            return (Permission)Internal.produce(TYPE, null, resolveImmediately, block);
        }

        public Permission produce(Permission base, boolean resolveImmediately,
                DraftConsumer<PermissionDraft> block) {
            return (Permission)Internal.produce(TYPE, base, resolveImmediately, block);
        }

        /**
         * Class, not interface, for free-marker
         */
        @GeneratedBy(
                type = Permission.class
        )
        @JsonPropertyOrder({"dummyPropForJacksonError__", "createBy", "createTime", "updateBy", "updateTime", "id", "name", "parentId", "type", "path", "pathParams", "permission", "icon", "affixTab", "ignoreAuth", "keepAlive", "iframeSrc", "customizeIframeComponent", "hideMenu", "disabledMenu", "sortNum", "deleted", "parent"})
        public abstract static class Implementor implements Permission, ImmutableSpi {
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
                    case SLOT_PARENT_ID:
                    		return parentId();
                    case SLOT_TYPE:
                    		return type();
                    case SLOT_PATH:
                    		return path();
                    case SLOT_PATH_PARAMS:
                    		return pathParams();
                    case SLOT_PERMISSION:
                    		return permission();
                    case SLOT_ICON:
                    		return icon();
                    case SLOT_AFFIX_TAB:
                    		return affixTab();
                    case SLOT_IGNORE_AUTH:
                    		return ignoreAuth();
                    case SLOT_KEEP_ALIVE:
                    		return keepAlive();
                    case SLOT_IFRAME_SRC:
                    		return iframeSrc();
                    case SLOT_CUSTOMIZE_IFRAME_COMPONENT:
                    		return customizeIframeComponent();
                    case SLOT_HIDE_MENU:
                    		return hideMenu();
                    case SLOT_DISABLED_MENU:
                    		return disabledMenu();
                    case SLOT_SORT_NUM:
                    		return sortNum();
                    case SLOT_DELETED:
                    		return (Boolean)deleted();
                    case SLOT_PARENT:
                    		return parent();
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Permission\": \"" + prop + "\"");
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
                    case "parentId":
                    		return parentId();
                    case "type":
                    		return type();
                    case "path":
                    		return path();
                    case "pathParams":
                    		return pathParams();
                    case "permission":
                    		return permission();
                    case "icon":
                    		return icon();
                    case "affixTab":
                    		return affixTab();
                    case "ignoreAuth":
                    		return ignoreAuth();
                    case "keepAlive":
                    		return keepAlive();
                    case "iframeSrc":
                    		return iframeSrc();
                    case "customizeIframeComponent":
                    		return customizeIframeComponent();
                    case "hideMenu":
                    		return hideMenu();
                    case "disabledMenu":
                    		return disabledMenu();
                    case "sortNum":
                    		return sortNum();
                    case "deleted":
                    		return (Boolean)deleted();
                    case "parent":
                    		return parent();
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Permission\": \"" + prop + "\"");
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

            public final String getName() {
                return name();
            }

            @jakarta.annotation.Nullable
            public final Long getParentId() {
                return parentId();
            }

            public final PermissionType getType() {
                return type();
            }

            @jakarta.annotation.Nullable
            public final String getPath() {
                return path();
            }

            @jakarta.annotation.Nullable
            public final String getPathParams() {
                return pathParams();
            }

            @jakarta.annotation.Nullable
            public final String getPermission() {
                return permission();
            }

            @jakarta.annotation.Nullable
            public final String getIcon() {
                return icon();
            }

            @jakarta.annotation.Nullable
            public final Boolean getAffixTab() {
                return affixTab();
            }

            @jakarta.annotation.Nullable
            public final Boolean getIgnoreAuth() {
                return ignoreAuth();
            }

            @jakarta.annotation.Nullable
            public final Boolean getKeepAlive() {
                return keepAlive();
            }

            @jakarta.annotation.Nullable
            public final String getIframeSrc() {
                return iframeSrc();
            }

            @jakarta.annotation.Nullable
            public final Boolean getCustomizeIframeComponent() {
                return customizeIframeComponent();
            }

            @jakarta.annotation.Nullable
            public final Boolean getHideMenu() {
                return hideMenu();
            }

            @jakarta.annotation.Nullable
            public final Boolean getDisabledMenu() {
                return disabledMenu();
            }

            @jakarta.annotation.Nullable
            public final Integer getSortNum() {
                return sortNum();
            }

            public final boolean isDeleted() {
                return deleted();
            }

            @jakarta.annotation.Nullable
            public final Permission getParent() {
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
                type = Permission.class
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

            PermissionType __typeValue;

            String __pathValue;

            boolean __pathLoaded = false;

            String __pathParamsValue;

            boolean __pathParamsLoaded = false;

            String __permissionValue;

            boolean __permissionLoaded = false;

            String __iconValue;

            boolean __iconLoaded = false;

            Boolean __affixTabValue;

            boolean __affixTabLoaded = false;

            Boolean __ignoreAuthValue;

            boolean __ignoreAuthLoaded = false;

            Boolean __keepAliveValue;

            boolean __keepAliveLoaded = false;

            String __iframeSrcValue;

            boolean __iframeSrcLoaded = false;

            Boolean __customizeIframeComponentValue;

            boolean __customizeIframeComponentLoaded = false;

            Boolean __hideMenuValue;

            boolean __hideMenuLoaded = false;

            Boolean __disabledMenuValue;

            boolean __disabledMenuLoaded = false;

            Integer __sortNumValue;

            boolean __sortNumLoaded = false;

            boolean __deletedValue;

            boolean __deletedLoaded = false;

            Permission __parentValue;

            boolean __parentLoaded = false;

            Impl() {
                __visibility = Visibility.of(22);
                __visibility.show(SLOT_PARENT_ID, false);
            }

            @Override
            @JsonIgnore
            @Description("权限 ID")
            public long id() {
                if (!__idLoaded) {
                    throw new UnloadedException(Permission.class, "id");
                }
                return __idValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            public Long createBy() {
                if (!__createByLoaded) {
                    throw new UnloadedException(Permission.class, "createBy");
                }
                return __createByValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            public LocalDateTime createTime() {
                if (!__createTimeLoaded) {
                    throw new UnloadedException(Permission.class, "createTime");
                }
                return __createTimeValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            public Long updateBy() {
                if (!__updateByLoaded) {
                    throw new UnloadedException(Permission.class, "updateBy");
                }
                return __updateByValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            public LocalDateTime updateTime() {
                if (!__updateTimeLoaded) {
                    throw new UnloadedException(Permission.class, "updateTime");
                }
                return __updateTimeValue;
            }

            @Override
            @JsonIgnore
            @Description("菜单名称")
            public String name() {
                if (__nameValue == null) {
                    throw new UnloadedException(Permission.class, "name");
                }
                return __nameValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            @Description("父菜单 ID")
            public Long parentId() {
                Permission __target = parent();
                return __target != null ? __target.id() : null;
            }

            @Override
            @JsonIgnore
            @Description("类型（DIRECTORY:目录 MENU:菜单 BUTTON:按钮）")
            public PermissionType type() {
                if (__typeValue == null) {
                    throw new UnloadedException(Permission.class, "type");
                }
                return __typeValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            @Description("路由地址 或 外链地址,仅对目录和菜单有效")
            public String path() {
                if (!__pathLoaded) {
                    throw new UnloadedException(Permission.class, "path");
                }
                return __pathValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            @Description("路径参数,仅对菜单有效")
            public String pathParams() {
                if (!__pathParamsLoaded) {
                    throw new UnloadedException(Permission.class, "pathParams");
                }
                return __pathParamsValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            @Description("权限标识，仅对按钮有效")
            public String permission() {
                if (!__permissionLoaded) {
                    throw new UnloadedException(Permission.class, "permission");
                }
                return __permissionValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            @Description("图标,仅对目录和菜单有效")
            public String icon() {
                if (!__iconLoaded) {
                    throw new UnloadedException(Permission.class, "icon");
                }
                return __iconValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            @Description("固定标签栏上，仅对菜单有效")
            public Boolean affixTab() {
                if (!__affixTabLoaded) {
                    throw new UnloadedException(Permission.class, "affixTab");
                }
                return __affixTabValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            @Description("忽略权限，没有权限或者未登录的时候可以直接访问该页面，仅对菜单有效")
            public Boolean ignoreAuth() {
                if (!__ignoreAuthLoaded) {
                    throw new UnloadedException(Permission.class, "ignoreAuth");
                }
                return __ignoreAuthValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            @Description("是否缓存菜单，仅对菜单有效")
            public Boolean keepAlive() {
                if (!__keepAliveLoaded) {
                    throw new UnloadedException(Permission.class, "keepAlive");
                }
                return __keepAliveValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            @Description("内嵌地址，仅对菜单有效")
            public String iframeSrc() {
                if (!__iframeSrcLoaded) {
                    throw new UnloadedException(Permission.class, "iframeSrc");
                }
                return __iframeSrcValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            @Description("是否自定义内嵌组件，仅对菜单有效且 iframeSrc 不为空")
            public Boolean customizeIframeComponent() {
                if (!__customizeIframeComponentLoaded) {
                    throw new UnloadedException(Permission.class, "customizeIframeComponent");
                }
                return __customizeIframeComponentValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            @Description("隐藏菜单，但是可以通过路由访问")
            public Boolean hideMenu() {
                if (!__hideMenuLoaded) {
                    throw new UnloadedException(Permission.class, "hideMenu");
                }
                return __hideMenuValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            @Description("禁用菜单，不能通过路由访问")
            public Boolean disabledMenu() {
                if (!__disabledMenuLoaded) {
                    throw new UnloadedException(Permission.class, "disabledMenu");
                }
                return __disabledMenuValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            @Description("排序")
            public Integer sortNum() {
                if (!__sortNumLoaded) {
                    throw new UnloadedException(Permission.class, "sortNum");
                }
                return __sortNumValue;
            }

            @Override
            @JsonIgnore
            @Description("逻辑删除")
            public boolean deleted() {
                if (!__deletedLoaded) {
                    throw new UnloadedException(Permission.class, "deleted");
                }
                return __deletedValue;
            }

            @Override
            @JsonIgnore
            @Nullable
            @Description("父权限")
            public Permission parent() {
                if (!__parentLoaded) {
                    throw new UnloadedException(Permission.class, "parent");
                }
                return __parentValue;
            }

            @Override
            public Impl clone() {
                try {
                    Impl copy = (Impl) super.clone();
                    Visibility originalVisibility = this.__visibility;
                    if (originalVisibility != null) {
                        Visibility newVisibility = Visibility.of(22);
                        for (int propId = 0; propId < 22; propId++) {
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
                    case SLOT_PARENT_ID:
                    		return __isLoaded(PropId.byIndex(SLOT_PARENT)) && (parent() == null || 
                            	((ImmutableSpi)parent()).__isLoaded(PropId.byIndex(Producer.SLOT_ID)));
                    case SLOT_TYPE:
                    		return __typeValue != null;
                    case SLOT_PATH:
                    		return __pathLoaded;
                    case SLOT_PATH_PARAMS:
                    		return __pathParamsLoaded;
                    case SLOT_PERMISSION:
                    		return __permissionLoaded;
                    case SLOT_ICON:
                    		return __iconLoaded;
                    case SLOT_AFFIX_TAB:
                    		return __affixTabLoaded;
                    case SLOT_IGNORE_AUTH:
                    		return __ignoreAuthLoaded;
                    case SLOT_KEEP_ALIVE:
                    		return __keepAliveLoaded;
                    case SLOT_IFRAME_SRC:
                    		return __iframeSrcLoaded;
                    case SLOT_CUSTOMIZE_IFRAME_COMPONENT:
                    		return __customizeIframeComponentLoaded;
                    case SLOT_HIDE_MENU:
                    		return __hideMenuLoaded;
                    case SLOT_DISABLED_MENU:
                    		return __disabledMenuLoaded;
                    case SLOT_SORT_NUM:
                    		return __sortNumLoaded;
                    case SLOT_DELETED:
                    		return __deletedLoaded;
                    case SLOT_PARENT:
                    		return __parentLoaded;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Permission\": \"" + prop + "\"");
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
                    case "parentId":
                    		return __isLoaded(PropId.byIndex(SLOT_PARENT)) && (parent() == null || 
                            	((ImmutableSpi)parent()).__isLoaded(PropId.byIndex(Producer.SLOT_ID)));
                    case "type":
                    		return __typeValue != null;
                    case "path":
                    		return __pathLoaded;
                    case "pathParams":
                    		return __pathParamsLoaded;
                    case "permission":
                    		return __permissionLoaded;
                    case "icon":
                    		return __iconLoaded;
                    case "affixTab":
                    		return __affixTabLoaded;
                    case "ignoreAuth":
                    		return __ignoreAuthLoaded;
                    case "keepAlive":
                    		return __keepAliveLoaded;
                    case "iframeSrc":
                    		return __iframeSrcLoaded;
                    case "customizeIframeComponent":
                    		return __customizeIframeComponentLoaded;
                    case "hideMenu":
                    		return __hideMenuLoaded;
                    case "disabledMenu":
                    		return __disabledMenuLoaded;
                    case "sortNum":
                    		return __sortNumLoaded;
                    case "deleted":
                    		return __deletedLoaded;
                    case "parent":
                    		return __parentLoaded;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Permission\": \"" + prop + "\"");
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
                    case SLOT_PARENT_ID:
                    		return __visibility.visible(SLOT_PARENT_ID);
                    case SLOT_TYPE:
                    		return __visibility.visible(SLOT_TYPE);
                    case SLOT_PATH:
                    		return __visibility.visible(SLOT_PATH);
                    case SLOT_PATH_PARAMS:
                    		return __visibility.visible(SLOT_PATH_PARAMS);
                    case SLOT_PERMISSION:
                    		return __visibility.visible(SLOT_PERMISSION);
                    case SLOT_ICON:
                    		return __visibility.visible(SLOT_ICON);
                    case SLOT_AFFIX_TAB:
                    		return __visibility.visible(SLOT_AFFIX_TAB);
                    case SLOT_IGNORE_AUTH:
                    		return __visibility.visible(SLOT_IGNORE_AUTH);
                    case SLOT_KEEP_ALIVE:
                    		return __visibility.visible(SLOT_KEEP_ALIVE);
                    case SLOT_IFRAME_SRC:
                    		return __visibility.visible(SLOT_IFRAME_SRC);
                    case SLOT_CUSTOMIZE_IFRAME_COMPONENT:
                    		return __visibility.visible(SLOT_CUSTOMIZE_IFRAME_COMPONENT);
                    case SLOT_HIDE_MENU:
                    		return __visibility.visible(SLOT_HIDE_MENU);
                    case SLOT_DISABLED_MENU:
                    		return __visibility.visible(SLOT_DISABLED_MENU);
                    case SLOT_SORT_NUM:
                    		return __visibility.visible(SLOT_SORT_NUM);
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
                    case "name":
                    		return __visibility.visible(SLOT_NAME);
                    case "parentId":
                    		return __visibility.visible(SLOT_PARENT_ID);
                    case "type":
                    		return __visibility.visible(SLOT_TYPE);
                    case "path":
                    		return __visibility.visible(SLOT_PATH);
                    case "pathParams":
                    		return __visibility.visible(SLOT_PATH_PARAMS);
                    case "permission":
                    		return __visibility.visible(SLOT_PERMISSION);
                    case "icon":
                    		return __visibility.visible(SLOT_ICON);
                    case "affixTab":
                    		return __visibility.visible(SLOT_AFFIX_TAB);
                    case "ignoreAuth":
                    		return __visibility.visible(SLOT_IGNORE_AUTH);
                    case "keepAlive":
                    		return __visibility.visible(SLOT_KEEP_ALIVE);
                    case "iframeSrc":
                    		return __visibility.visible(SLOT_IFRAME_SRC);
                    case "customizeIframeComponent":
                    		return __visibility.visible(SLOT_CUSTOMIZE_IFRAME_COMPONENT);
                    case "hideMenu":
                    		return __visibility.visible(SLOT_HIDE_MENU);
                    case "disabledMenu":
                    		return __visibility.visible(SLOT_DISABLED_MENU);
                    case "sortNum":
                    		return __visibility.visible(SLOT_SORT_NUM);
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
                if (__typeValue != null) {
                    hash = 31 * hash + __typeValue.hashCode();
                }
                if (__pathLoaded && __pathValue != null) {
                    hash = 31 * hash + __pathValue.hashCode();
                }
                if (__pathParamsLoaded && __pathParamsValue != null) {
                    hash = 31 * hash + __pathParamsValue.hashCode();
                }
                if (__permissionLoaded && __permissionValue != null) {
                    hash = 31 * hash + __permissionValue.hashCode();
                }
                if (__iconLoaded && __iconValue != null) {
                    hash = 31 * hash + __iconValue.hashCode();
                }
                if (__affixTabLoaded && __affixTabValue != null) {
                    hash = 31 * hash + __affixTabValue.hashCode();
                }
                if (__ignoreAuthLoaded && __ignoreAuthValue != null) {
                    hash = 31 * hash + __ignoreAuthValue.hashCode();
                }
                if (__keepAliveLoaded && __keepAliveValue != null) {
                    hash = 31 * hash + __keepAliveValue.hashCode();
                }
                if (__iframeSrcLoaded && __iframeSrcValue != null) {
                    hash = 31 * hash + __iframeSrcValue.hashCode();
                }
                if (__customizeIframeComponentLoaded && __customizeIframeComponentValue != null) {
                    hash = 31 * hash + __customizeIframeComponentValue.hashCode();
                }
                if (__hideMenuLoaded && __hideMenuValue != null) {
                    hash = 31 * hash + __hideMenuValue.hashCode();
                }
                if (__disabledMenuLoaded && __disabledMenuValue != null) {
                    hash = 31 * hash + __disabledMenuValue.hashCode();
                }
                if (__sortNumLoaded && __sortNumValue != null) {
                    hash = 31 * hash + __sortNumValue.hashCode();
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
                if (__typeValue != null) {
                    hash = 31 * hash + System.identityHashCode(__typeValue);
                }
                if (__pathLoaded) {
                    hash = 31 * hash + System.identityHashCode(__pathValue);
                }
                if (__pathParamsLoaded) {
                    hash = 31 * hash + System.identityHashCode(__pathParamsValue);
                }
                if (__permissionLoaded) {
                    hash = 31 * hash + System.identityHashCode(__permissionValue);
                }
                if (__iconLoaded) {
                    hash = 31 * hash + System.identityHashCode(__iconValue);
                }
                if (__affixTabLoaded) {
                    hash = 31 * hash + System.identityHashCode(__affixTabValue);
                }
                if (__ignoreAuthLoaded) {
                    hash = 31 * hash + System.identityHashCode(__ignoreAuthValue);
                }
                if (__keepAliveLoaded) {
                    hash = 31 * hash + System.identityHashCode(__keepAliveValue);
                }
                if (__iframeSrcLoaded) {
                    hash = 31 * hash + System.identityHashCode(__iframeSrcValue);
                }
                if (__customizeIframeComponentLoaded) {
                    hash = 31 * hash + System.identityHashCode(__customizeIframeComponentValue);
                }
                if (__hideMenuLoaded) {
                    hash = 31 * hash + System.identityHashCode(__hideMenuValue);
                }
                if (__disabledMenuLoaded) {
                    hash = 31 * hash + System.identityHashCode(__disabledMenuValue);
                }
                if (__sortNumLoaded) {
                    hash = 31 * hash + System.identityHashCode(__sortNumValue);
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
                if (__isVisible(PropId.byIndex(SLOT_PARENT_ID)) != __other.__isVisible(PropId.byIndex(SLOT_PARENT_ID))) {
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
                if (__isVisible(PropId.byIndex(SLOT_PATH)) != __other.__isVisible(PropId.byIndex(SLOT_PATH))) {
                    return false;
                }
                boolean __pathLoaded = this.__pathLoaded;
                if (__pathLoaded != __other.__isLoaded(PropId.byIndex(SLOT_PATH))) {
                    return false;
                }
                if (__pathLoaded && !Objects.equals(__pathValue, __other.path())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_PATH_PARAMS)) != __other.__isVisible(PropId.byIndex(SLOT_PATH_PARAMS))) {
                    return false;
                }
                boolean __pathParamsLoaded = this.__pathParamsLoaded;
                if (__pathParamsLoaded != __other.__isLoaded(PropId.byIndex(SLOT_PATH_PARAMS))) {
                    return false;
                }
                if (__pathParamsLoaded && !Objects.equals(__pathParamsValue, __other.pathParams())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_PERMISSION)) != __other.__isVisible(PropId.byIndex(SLOT_PERMISSION))) {
                    return false;
                }
                boolean __permissionLoaded = this.__permissionLoaded;
                if (__permissionLoaded != __other.__isLoaded(PropId.byIndex(SLOT_PERMISSION))) {
                    return false;
                }
                if (__permissionLoaded && !Objects.equals(__permissionValue, __other.permission())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_ICON)) != __other.__isVisible(PropId.byIndex(SLOT_ICON))) {
                    return false;
                }
                boolean __iconLoaded = this.__iconLoaded;
                if (__iconLoaded != __other.__isLoaded(PropId.byIndex(SLOT_ICON))) {
                    return false;
                }
                if (__iconLoaded && !Objects.equals(__iconValue, __other.icon())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_AFFIX_TAB)) != __other.__isVisible(PropId.byIndex(SLOT_AFFIX_TAB))) {
                    return false;
                }
                boolean __affixTabLoaded = this.__affixTabLoaded;
                if (__affixTabLoaded != __other.__isLoaded(PropId.byIndex(SLOT_AFFIX_TAB))) {
                    return false;
                }
                if (__affixTabLoaded && !Objects.equals(__affixTabValue, __other.affixTab())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_IGNORE_AUTH)) != __other.__isVisible(PropId.byIndex(SLOT_IGNORE_AUTH))) {
                    return false;
                }
                boolean __ignoreAuthLoaded = this.__ignoreAuthLoaded;
                if (__ignoreAuthLoaded != __other.__isLoaded(PropId.byIndex(SLOT_IGNORE_AUTH))) {
                    return false;
                }
                if (__ignoreAuthLoaded && !Objects.equals(__ignoreAuthValue, __other.ignoreAuth())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_KEEP_ALIVE)) != __other.__isVisible(PropId.byIndex(SLOT_KEEP_ALIVE))) {
                    return false;
                }
                boolean __keepAliveLoaded = this.__keepAliveLoaded;
                if (__keepAliveLoaded != __other.__isLoaded(PropId.byIndex(SLOT_KEEP_ALIVE))) {
                    return false;
                }
                if (__keepAliveLoaded && !Objects.equals(__keepAliveValue, __other.keepAlive())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_IFRAME_SRC)) != __other.__isVisible(PropId.byIndex(SLOT_IFRAME_SRC))) {
                    return false;
                }
                boolean __iframeSrcLoaded = this.__iframeSrcLoaded;
                if (__iframeSrcLoaded != __other.__isLoaded(PropId.byIndex(SLOT_IFRAME_SRC))) {
                    return false;
                }
                if (__iframeSrcLoaded && !Objects.equals(__iframeSrcValue, __other.iframeSrc())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_CUSTOMIZE_IFRAME_COMPONENT)) != __other.__isVisible(PropId.byIndex(SLOT_CUSTOMIZE_IFRAME_COMPONENT))) {
                    return false;
                }
                boolean __customizeIframeComponentLoaded = this.__customizeIframeComponentLoaded;
                if (__customizeIframeComponentLoaded != __other.__isLoaded(PropId.byIndex(SLOT_CUSTOMIZE_IFRAME_COMPONENT))) {
                    return false;
                }
                if (__customizeIframeComponentLoaded && !Objects.equals(__customizeIframeComponentValue, __other.customizeIframeComponent())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_HIDE_MENU)) != __other.__isVisible(PropId.byIndex(SLOT_HIDE_MENU))) {
                    return false;
                }
                boolean __hideMenuLoaded = this.__hideMenuLoaded;
                if (__hideMenuLoaded != __other.__isLoaded(PropId.byIndex(SLOT_HIDE_MENU))) {
                    return false;
                }
                if (__hideMenuLoaded && !Objects.equals(__hideMenuValue, __other.hideMenu())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_DISABLED_MENU)) != __other.__isVisible(PropId.byIndex(SLOT_DISABLED_MENU))) {
                    return false;
                }
                boolean __disabledMenuLoaded = this.__disabledMenuLoaded;
                if (__disabledMenuLoaded != __other.__isLoaded(PropId.byIndex(SLOT_DISABLED_MENU))) {
                    return false;
                }
                if (__disabledMenuLoaded && !Objects.equals(__disabledMenuValue, __other.disabledMenu())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_SORT_NUM)) != __other.__isVisible(PropId.byIndex(SLOT_SORT_NUM))) {
                    return false;
                }
                boolean __sortNumLoaded = this.__sortNumLoaded;
                if (__sortNumLoaded != __other.__isLoaded(PropId.byIndex(SLOT_SORT_NUM))) {
                    return false;
                }
                if (__sortNumLoaded && !Objects.equals(__sortNumValue, __other.sortNum())) {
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
                if (__isVisible(PropId.byIndex(SLOT_PARENT_ID)) != __other.__isVisible(PropId.byIndex(SLOT_PARENT_ID))) {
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
                if (__isVisible(PropId.byIndex(SLOT_PATH)) != __other.__isVisible(PropId.byIndex(SLOT_PATH))) {
                    return false;
                }
                boolean __pathLoaded = this.__pathLoaded;
                if (__pathLoaded != __other.__isLoaded(PropId.byIndex(SLOT_PATH))) {
                    return false;
                }
                if (__pathLoaded && __pathValue != __other.path()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_PATH_PARAMS)) != __other.__isVisible(PropId.byIndex(SLOT_PATH_PARAMS))) {
                    return false;
                }
                boolean __pathParamsLoaded = this.__pathParamsLoaded;
                if (__pathParamsLoaded != __other.__isLoaded(PropId.byIndex(SLOT_PATH_PARAMS))) {
                    return false;
                }
                if (__pathParamsLoaded && __pathParamsValue != __other.pathParams()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_PERMISSION)) != __other.__isVisible(PropId.byIndex(SLOT_PERMISSION))) {
                    return false;
                }
                boolean __permissionLoaded = this.__permissionLoaded;
                if (__permissionLoaded != __other.__isLoaded(PropId.byIndex(SLOT_PERMISSION))) {
                    return false;
                }
                if (__permissionLoaded && __permissionValue != __other.permission()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_ICON)) != __other.__isVisible(PropId.byIndex(SLOT_ICON))) {
                    return false;
                }
                boolean __iconLoaded = this.__iconLoaded;
                if (__iconLoaded != __other.__isLoaded(PropId.byIndex(SLOT_ICON))) {
                    return false;
                }
                if (__iconLoaded && __iconValue != __other.icon()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_AFFIX_TAB)) != __other.__isVisible(PropId.byIndex(SLOT_AFFIX_TAB))) {
                    return false;
                }
                boolean __affixTabLoaded = this.__affixTabLoaded;
                if (__affixTabLoaded != __other.__isLoaded(PropId.byIndex(SLOT_AFFIX_TAB))) {
                    return false;
                }
                if (__affixTabLoaded && __affixTabValue != __other.affixTab()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_IGNORE_AUTH)) != __other.__isVisible(PropId.byIndex(SLOT_IGNORE_AUTH))) {
                    return false;
                }
                boolean __ignoreAuthLoaded = this.__ignoreAuthLoaded;
                if (__ignoreAuthLoaded != __other.__isLoaded(PropId.byIndex(SLOT_IGNORE_AUTH))) {
                    return false;
                }
                if (__ignoreAuthLoaded && __ignoreAuthValue != __other.ignoreAuth()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_KEEP_ALIVE)) != __other.__isVisible(PropId.byIndex(SLOT_KEEP_ALIVE))) {
                    return false;
                }
                boolean __keepAliveLoaded = this.__keepAliveLoaded;
                if (__keepAliveLoaded != __other.__isLoaded(PropId.byIndex(SLOT_KEEP_ALIVE))) {
                    return false;
                }
                if (__keepAliveLoaded && __keepAliveValue != __other.keepAlive()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_IFRAME_SRC)) != __other.__isVisible(PropId.byIndex(SLOT_IFRAME_SRC))) {
                    return false;
                }
                boolean __iframeSrcLoaded = this.__iframeSrcLoaded;
                if (__iframeSrcLoaded != __other.__isLoaded(PropId.byIndex(SLOT_IFRAME_SRC))) {
                    return false;
                }
                if (__iframeSrcLoaded && __iframeSrcValue != __other.iframeSrc()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_CUSTOMIZE_IFRAME_COMPONENT)) != __other.__isVisible(PropId.byIndex(SLOT_CUSTOMIZE_IFRAME_COMPONENT))) {
                    return false;
                }
                boolean __customizeIframeComponentLoaded = this.__customizeIframeComponentLoaded;
                if (__customizeIframeComponentLoaded != __other.__isLoaded(PropId.byIndex(SLOT_CUSTOMIZE_IFRAME_COMPONENT))) {
                    return false;
                }
                if (__customizeIframeComponentLoaded && __customizeIframeComponentValue != __other.customizeIframeComponent()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_HIDE_MENU)) != __other.__isVisible(PropId.byIndex(SLOT_HIDE_MENU))) {
                    return false;
                }
                boolean __hideMenuLoaded = this.__hideMenuLoaded;
                if (__hideMenuLoaded != __other.__isLoaded(PropId.byIndex(SLOT_HIDE_MENU))) {
                    return false;
                }
                if (__hideMenuLoaded && __hideMenuValue != __other.hideMenu()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_DISABLED_MENU)) != __other.__isVisible(PropId.byIndex(SLOT_DISABLED_MENU))) {
                    return false;
                }
                boolean __disabledMenuLoaded = this.__disabledMenuLoaded;
                if (__disabledMenuLoaded != __other.__isLoaded(PropId.byIndex(SLOT_DISABLED_MENU))) {
                    return false;
                }
                if (__disabledMenuLoaded && __disabledMenuValue != __other.disabledMenu()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_SORT_NUM)) != __other.__isVisible(PropId.byIndex(SLOT_SORT_NUM))) {
                    return false;
                }
                boolean __sortNumLoaded = this.__sortNumLoaded;
                if (__sortNumLoaded != __other.__isLoaded(PropId.byIndex(SLOT_SORT_NUM))) {
                    return false;
                }
                if (__sortNumLoaded && __sortNumValue != __other.sortNum()) {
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
                type = Permission.class
        )
        private static class DraftImpl extends Implementor implements DraftSpi, PermissionDraft {
            private DraftContext __ctx;

            private Impl __base;

            private Impl __modified;

            private boolean __resolving;

            private Permission __resolved;

            DraftImpl(DraftContext ctx, Permission base) {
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
            public PermissionDraft setId(long id) {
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
            public PermissionDraft setCreateBy(Long createBy) {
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
            public PermissionDraft setCreateTime(LocalDateTime createTime) {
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
            public PermissionDraft setUpdateBy(Long updateBy) {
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
            public PermissionDraft setUpdateTime(LocalDateTime updateTime) {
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
            public PermissionDraft setName(String name) {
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
            @Nullable
            public Long parentId() {
                Permission __target = parent();
                return __target != null ? __target.id() : null;
            }

            @Override
            public PermissionDraft setParentId(Long parentId) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                if (parentId != null) {
                    setParent(ImmutableObjects.makeIdOnly(Permission.class, parentId));
                } else {
                    setParent(null);
                }
                return this;
            }

            @Override
            @JsonIgnore
            public PermissionType type() {
                return (__modified!= null ? __modified : __base).type();
            }

            @Override
            public PermissionDraft setType(PermissionType type) {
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
            @Nullable
            public String path() {
                return (__modified!= null ? __modified : __base).path();
            }

            @Override
            public PermissionDraft setPath(String path) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__pathValue = path;
                __tmpModified.__pathLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @Nullable
            public String pathParams() {
                return (__modified!= null ? __modified : __base).pathParams();
            }

            @Override
            public PermissionDraft setPathParams(String pathParams) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__pathParamsValue = pathParams;
                __tmpModified.__pathParamsLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @Nullable
            public String permission() {
                return (__modified!= null ? __modified : __base).permission();
            }

            @Override
            public PermissionDraft setPermission(String permission) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__permissionValue = permission;
                __tmpModified.__permissionLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @Nullable
            public String icon() {
                return (__modified!= null ? __modified : __base).icon();
            }

            @Override
            public PermissionDraft setIcon(String icon) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__iconValue = icon;
                __tmpModified.__iconLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @Nullable
            public Boolean affixTab() {
                return (__modified!= null ? __modified : __base).affixTab();
            }

            @Override
            public PermissionDraft setAffixTab(Boolean affixTab) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__affixTabValue = affixTab;
                __tmpModified.__affixTabLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @Nullable
            public Boolean ignoreAuth() {
                return (__modified!= null ? __modified : __base).ignoreAuth();
            }

            @Override
            public PermissionDraft setIgnoreAuth(Boolean ignoreAuth) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__ignoreAuthValue = ignoreAuth;
                __tmpModified.__ignoreAuthLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @Nullable
            public Boolean keepAlive() {
                return (__modified!= null ? __modified : __base).keepAlive();
            }

            @Override
            public PermissionDraft setKeepAlive(Boolean keepAlive) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__keepAliveValue = keepAlive;
                __tmpModified.__keepAliveLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @Nullable
            public String iframeSrc() {
                return (__modified!= null ? __modified : __base).iframeSrc();
            }

            @Override
            public PermissionDraft setIframeSrc(String iframeSrc) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__iframeSrcValue = iframeSrc;
                __tmpModified.__iframeSrcLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @Nullable
            public Boolean customizeIframeComponent() {
                return (__modified!= null ? __modified : __base).customizeIframeComponent();
            }

            @Override
            public PermissionDraft setCustomizeIframeComponent(Boolean customizeIframeComponent) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__customizeIframeComponentValue = customizeIframeComponent;
                __tmpModified.__customizeIframeComponentLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @Nullable
            public Boolean hideMenu() {
                return (__modified!= null ? __modified : __base).hideMenu();
            }

            @Override
            public PermissionDraft setHideMenu(Boolean hideMenu) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__hideMenuValue = hideMenu;
                __tmpModified.__hideMenuLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @Nullable
            public Boolean disabledMenu() {
                return (__modified!= null ? __modified : __base).disabledMenu();
            }

            @Override
            public PermissionDraft setDisabledMenu(Boolean disabledMenu) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__disabledMenuValue = disabledMenu;
                __tmpModified.__disabledMenuLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @Nullable
            public Integer sortNum() {
                return (__modified!= null ? __modified : __base).sortNum();
            }

            @Override
            public PermissionDraft setSortNum(Integer sortNum) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__sortNumValue = sortNum;
                __tmpModified.__sortNumLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            public boolean deleted() {
                return (__modified!= null ? __modified : __base).deleted();
            }

            @Override
            public PermissionDraft setDeleted(boolean deleted) {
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
            public PermissionDraft parent() {
                return __ctx.toDraftObject((__modified!= null ? __modified : __base).parent());
            }

            @Override
            public PermissionDraft parent(boolean autoCreate) {
                if (autoCreate && (!__isLoaded(PropId.byIndex(SLOT_PARENT)) || parent() == null)) {
                    setParent(PermissionDraft.$.produce(null, null));
                }
                return __ctx.toDraftObject((__modified!= null ? __modified : __base).parent());
            }

            @Override
            public PermissionDraft setParent(Permission parent) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__parentValue = parent;
                __tmpModified.__parentLoaded = true;
                return this;
            }

            @Override
            public PermissionDraft applyParent(DraftConsumer<PermissionDraft> block) {
                applyParent(null, block);
                return this;
            }

            @Override
            public PermissionDraft applyParent(Permission base,
                    DraftConsumer<PermissionDraft> block) {
                setParent(PermissionDraft.$.produce(base, block));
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
                    case SLOT_PARENT_ID:
                    		setParentId((Long)value);break;
                    case SLOT_TYPE:
                    		setType((PermissionType)value);break;
                    case SLOT_PATH:
                    		setPath((String)value);break;
                    case SLOT_PATH_PARAMS:
                    		setPathParams((String)value);break;
                    case SLOT_PERMISSION:
                    		setPermission((String)value);break;
                    case SLOT_ICON:
                    		setIcon((String)value);break;
                    case SLOT_AFFIX_TAB:
                    		setAffixTab((Boolean)value);break;
                    case SLOT_IGNORE_AUTH:
                    		setIgnoreAuth((Boolean)value);break;
                    case SLOT_KEEP_ALIVE:
                    		setKeepAlive((Boolean)value);break;
                    case SLOT_IFRAME_SRC:
                    		setIframeSrc((String)value);break;
                    case SLOT_CUSTOMIZE_IFRAME_COMPONENT:
                    		setCustomizeIframeComponent((Boolean)value);break;
                    case SLOT_HIDE_MENU:
                    		setHideMenu((Boolean)value);break;
                    case SLOT_DISABLED_MENU:
                    		setDisabledMenu((Boolean)value);break;
                    case SLOT_SORT_NUM:
                    		setSortNum((Integer)value);break;
                    case SLOT_DELETED:
                    		if (value == null) throw new IllegalArgumentException("'deleted' cannot be null, if you want to set null, please use any annotation whose simple name is \"Nullable\" to decorate the property");
                            setDeleted((Boolean)value);
                            break;
                    case SLOT_PARENT:
                    		setParent((Permission)value);break;
                    default: throw new IllegalArgumentException("Illegal property id for \"com.surge.server.modules.system.entity.Permission\": \"" + prop + "\"");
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
                    case "parentId":
                    		setParentId((Long)value);break;
                    case "type":
                    		setType((PermissionType)value);break;
                    case "path":
                    		setPath((String)value);break;
                    case "pathParams":
                    		setPathParams((String)value);break;
                    case "permission":
                    		setPermission((String)value);break;
                    case "icon":
                    		setIcon((String)value);break;
                    case "affixTab":
                    		setAffixTab((Boolean)value);break;
                    case "ignoreAuth":
                    		setIgnoreAuth((Boolean)value);break;
                    case "keepAlive":
                    		setKeepAlive((Boolean)value);break;
                    case "iframeSrc":
                    		setIframeSrc((String)value);break;
                    case "customizeIframeComponent":
                    		setCustomizeIframeComponent((Boolean)value);break;
                    case "hideMenu":
                    		setHideMenu((Boolean)value);break;
                    case "disabledMenu":
                    		setDisabledMenu((Boolean)value);break;
                    case "sortNum":
                    		setSortNum((Integer)value);break;
                    case "deleted":
                    		if (value == null) throw new IllegalArgumentException("'deleted' cannot be null, if you want to set null, please use any annotation whose simple name is \"Nullable\" to decorate the property");
                            setDeleted((Boolean)value);
                            break;
                    case "parent":
                    		setParent((Permission)value);break;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Permission\": \"" + prop + "\"");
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
                    __modified().__visibility = __visibility = Visibility.of(22);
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
                    case SLOT_PARENT_ID:
                    		__visibility.show(SLOT_PARENT_ID, visible);break;
                    case SLOT_TYPE:
                    		__visibility.show(SLOT_TYPE, visible);break;
                    case SLOT_PATH:
                    		__visibility.show(SLOT_PATH, visible);break;
                    case SLOT_PATH_PARAMS:
                    		__visibility.show(SLOT_PATH_PARAMS, visible);break;
                    case SLOT_PERMISSION:
                    		__visibility.show(SLOT_PERMISSION, visible);break;
                    case SLOT_ICON:
                    		__visibility.show(SLOT_ICON, visible);break;
                    case SLOT_AFFIX_TAB:
                    		__visibility.show(SLOT_AFFIX_TAB, visible);break;
                    case SLOT_IGNORE_AUTH:
                    		__visibility.show(SLOT_IGNORE_AUTH, visible);break;
                    case SLOT_KEEP_ALIVE:
                    		__visibility.show(SLOT_KEEP_ALIVE, visible);break;
                    case SLOT_IFRAME_SRC:
                    		__visibility.show(SLOT_IFRAME_SRC, visible);break;
                    case SLOT_CUSTOMIZE_IFRAME_COMPONENT:
                    		__visibility.show(SLOT_CUSTOMIZE_IFRAME_COMPONENT, visible);break;
                    case SLOT_HIDE_MENU:
                    		__visibility.show(SLOT_HIDE_MENU, visible);break;
                    case SLOT_DISABLED_MENU:
                    		__visibility.show(SLOT_DISABLED_MENU, visible);break;
                    case SLOT_SORT_NUM:
                    		__visibility.show(SLOT_SORT_NUM, visible);break;
                    case SLOT_DELETED:
                    		__visibility.show(SLOT_DELETED, visible);break;
                    case SLOT_PARENT:
                    		__visibility.show(SLOT_PARENT, visible);break;
                    default: throw new IllegalArgumentException(
                                "Illegal property id for \"com.surge.server.modules.system.entity.Permission\": \"" + 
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
                    __modified().__visibility = __visibility = Visibility.of(22);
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
                    case "parentId":
                    		__visibility.show(SLOT_PARENT_ID, visible);break;
                    case "type":
                    		__visibility.show(SLOT_TYPE, visible);break;
                    case "path":
                    		__visibility.show(SLOT_PATH, visible);break;
                    case "pathParams":
                    		__visibility.show(SLOT_PATH_PARAMS, visible);break;
                    case "permission":
                    		__visibility.show(SLOT_PERMISSION, visible);break;
                    case "icon":
                    		__visibility.show(SLOT_ICON, visible);break;
                    case "affixTab":
                    		__visibility.show(SLOT_AFFIX_TAB, visible);break;
                    case "ignoreAuth":
                    		__visibility.show(SLOT_IGNORE_AUTH, visible);break;
                    case "keepAlive":
                    		__visibility.show(SLOT_KEEP_ALIVE, visible);break;
                    case "iframeSrc":
                    		__visibility.show(SLOT_IFRAME_SRC, visible);break;
                    case "customizeIframeComponent":
                    		__visibility.show(SLOT_CUSTOMIZE_IFRAME_COMPONENT, visible);break;
                    case "hideMenu":
                    		__visibility.show(SLOT_HIDE_MENU, visible);break;
                    case "disabledMenu":
                    		__visibility.show(SLOT_DISABLED_MENU, visible);break;
                    case "sortNum":
                    		__visibility.show(SLOT_SORT_NUM, visible);break;
                    case "deleted":
                    		__visibility.show(SLOT_DELETED, visible);break;
                    case "parent":
                    		__visibility.show(SLOT_PARENT, visible);break;
                    default: throw new IllegalArgumentException(
                                "Illegal property name for \"com.surge.server.modules.system.entity.Permission\": \"" + 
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
                    case SLOT_PARENT_ID:
                    		__unload(PropId.byIndex(SLOT_PARENT));break;
                    case SLOT_TYPE:
                    		__modified().__typeValue = null;break;
                    case SLOT_PATH:
                    		__modified().__pathValue = null;
                    __modified().__pathLoaded = false;break;
                    case SLOT_PATH_PARAMS:
                    		__modified().__pathParamsValue = null;
                    __modified().__pathParamsLoaded = false;break;
                    case SLOT_PERMISSION:
                    		__modified().__permissionValue = null;
                    __modified().__permissionLoaded = false;break;
                    case SLOT_ICON:
                    		__modified().__iconValue = null;
                    __modified().__iconLoaded = false;break;
                    case SLOT_AFFIX_TAB:
                    		__modified().__affixTabValue = null;
                    __modified().__affixTabLoaded = false;break;
                    case SLOT_IGNORE_AUTH:
                    		__modified().__ignoreAuthValue = null;
                    __modified().__ignoreAuthLoaded = false;break;
                    case SLOT_KEEP_ALIVE:
                    		__modified().__keepAliveValue = null;
                    __modified().__keepAliveLoaded = false;break;
                    case SLOT_IFRAME_SRC:
                    		__modified().__iframeSrcValue = null;
                    __modified().__iframeSrcLoaded = false;break;
                    case SLOT_CUSTOMIZE_IFRAME_COMPONENT:
                    		__modified().__customizeIframeComponentValue = null;
                    __modified().__customizeIframeComponentLoaded = false;break;
                    case SLOT_HIDE_MENU:
                    		__modified().__hideMenuValue = null;
                    __modified().__hideMenuLoaded = false;break;
                    case SLOT_DISABLED_MENU:
                    		__modified().__disabledMenuValue = null;
                    __modified().__disabledMenuLoaded = false;break;
                    case SLOT_SORT_NUM:
                    		__modified().__sortNumValue = null;
                    __modified().__sortNumLoaded = false;break;
                    case SLOT_DELETED:
                    		__modified().__deletedValue = false;
                    __modified().__deletedLoaded = false;break;
                    case SLOT_PARENT:
                    		__modified().__parentValue = null;
                    __modified().__parentLoaded = false;break;
                    default: throw new IllegalArgumentException("Illegal property id for \"com.surge.server.modules.system.entity.Permission\": \"" + prop + "\", it does not exist or its loaded state is not controllable");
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
                    case "parentId":
                    		__unload(PropId.byIndex(SLOT_PARENT));break;
                    case "type":
                    		__modified().__typeValue = null;break;
                    case "path":
                    		__modified().__pathValue = null;
                    __modified().__pathLoaded = false;break;
                    case "pathParams":
                    		__modified().__pathParamsValue = null;
                    __modified().__pathParamsLoaded = false;break;
                    case "permission":
                    		__modified().__permissionValue = null;
                    __modified().__permissionLoaded = false;break;
                    case "icon":
                    		__modified().__iconValue = null;
                    __modified().__iconLoaded = false;break;
                    case "affixTab":
                    		__modified().__affixTabValue = null;
                    __modified().__affixTabLoaded = false;break;
                    case "ignoreAuth":
                    		__modified().__ignoreAuthValue = null;
                    __modified().__ignoreAuthLoaded = false;break;
                    case "keepAlive":
                    		__modified().__keepAliveValue = null;
                    __modified().__keepAliveLoaded = false;break;
                    case "iframeSrc":
                    		__modified().__iframeSrcValue = null;
                    __modified().__iframeSrcLoaded = false;break;
                    case "customizeIframeComponent":
                    		__modified().__customizeIframeComponentValue = null;
                    __modified().__customizeIframeComponentLoaded = false;break;
                    case "hideMenu":
                    		__modified().__hideMenuValue = null;
                    __modified().__hideMenuLoaded = false;break;
                    case "disabledMenu":
                    		__modified().__disabledMenuValue = null;
                    __modified().__disabledMenuLoaded = false;break;
                    case "sortNum":
                    		__modified().__sortNumValue = null;
                    __modified().__sortNumLoaded = false;break;
                    case "deleted":
                    		__modified().__deletedValue = false;
                    __modified().__deletedLoaded = false;break;
                    case "parent":
                    		__modified().__parentValue = null;
                    __modified().__parentLoaded = false;break;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.Permission\": \"" + prop + "\", it does not exist or its loaded state is not controllable");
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
                            Permission oldValue = base.parent();
                            Permission newValue = __ctx.resolveObject(oldValue);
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
            type = Permission.class
    )
    class Builder {
        private final Producer.DraftImpl __draft;

        public Builder() {
            this(null);
        }

        public Builder(@Nullable Permission base) {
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

        public Builder name(@NonNull String name) {
            if (name != null) {
                __draft.setName(name);
            }
            return this;
        }

        public Builder parentId(@Nullable Long parentId) {
            __draft.setParentId(parentId);
            __draft.__show(PropId.byIndex(Producer.SLOT_PARENT_ID), true);
            return this;
        }

        public Builder type(@NonNull PermissionType type) {
            if (type != null) {
                __draft.setType(type);
            }
            return this;
        }

        public Builder path(@Nullable String path) {
            __draft.setPath(path);
            return this;
        }

        public Builder pathParams(@Nullable String pathParams) {
            __draft.setPathParams(pathParams);
            return this;
        }

        public Builder permission(@Nullable String permission) {
            __draft.setPermission(permission);
            return this;
        }

        public Builder icon(@Nullable String icon) {
            __draft.setIcon(icon);
            return this;
        }

        public Builder affixTab(@Nullable Boolean affixTab) {
            __draft.setAffixTab(affixTab);
            return this;
        }

        public Builder ignoreAuth(@Nullable Boolean ignoreAuth) {
            __draft.setIgnoreAuth(ignoreAuth);
            return this;
        }

        public Builder keepAlive(@Nullable Boolean keepAlive) {
            __draft.setKeepAlive(keepAlive);
            return this;
        }

        public Builder iframeSrc(@Nullable String iframeSrc) {
            __draft.setIframeSrc(iframeSrc);
            return this;
        }

        public Builder customizeIframeComponent(@Nullable Boolean customizeIframeComponent) {
            __draft.setCustomizeIframeComponent(customizeIframeComponent);
            return this;
        }

        public Builder hideMenu(@Nullable Boolean hideMenu) {
            __draft.setHideMenu(hideMenu);
            return this;
        }

        public Builder disabledMenu(@Nullable Boolean disabledMenu) {
            __draft.setDisabledMenu(disabledMenu);
            return this;
        }

        public Builder sortNum(@Nullable Integer sortNum) {
            __draft.setSortNum(sortNum);
            return this;
        }

        public Builder deleted(@NonNull Boolean deleted) {
            if (deleted != null) {
                __draft.setDeleted(deleted);
            }
            return this;
        }

        public Builder parent(@Nullable Permission parent) {
            __draft.setParent(parent);
            __draft.__show(PropId.byIndex(Producer.SLOT_PARENT), true);
            return this;
        }

        public Permission build() {
            return (Permission)__draft.__modified();
        }
    }
}
