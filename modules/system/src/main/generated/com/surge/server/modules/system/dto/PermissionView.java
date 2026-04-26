package com.surge.server.modules.system.dto;

import com.surge.server.modules.system.entity.Permission;
import com.surge.server.modules.system.entity.PermissionDraft;
import com.surge.server.modules.system.entity.PermissionFetcher;
import com.surge.server.modules.system.enums.PermissionType;
import java.lang.Boolean;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.time.LocalDateTime;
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
        file = "<system>/src/main/dto/Permission.dto"
)
public class PermissionView implements View<Permission> {
    public static final DtoMetadata<Permission, PermissionView> METADATA = 
        new DtoMetadata<Permission, PermissionView>(
            PermissionFetcher.$
                .createBy()
                .createTime()
                .updateBy()
                .updateTime()
                .name()
                .type()
                .path()
                .pathParams()
                .permission()
                .icon()
                .affixTab()
                .ignoreAuth()
                .keepAlive()
                .iframeSrc()
                .customizeIframeComponent()
                .hideMenu()
                .disabledMenu()
                .sortNum()
                .parentId()
                .parent(TargetOf_parent.METADATA.getFetcher()),
            PermissionView::new
    );

    private static final DtoPropAccessor PARENT_ACCESSOR = new DtoPropAccessor(
        true,
        new int[] { PermissionDraft.Producer.SLOT_PARENT },
        DtoPropAccessor.<Permission, TargetOf_parent>objectReferenceGetter(TargetOf_parent::new),
        DtoPropAccessor.objectReferenceSetter(TargetOf_parent::toEntity)
    );

    /**
     * 权限 ID
     */
    private Long id;

    private Long createBy;

    private LocalDateTime createTime;

    private Long updateBy;

    private LocalDateTime updateTime;

    /**
     * 菜单名称
     */
    private String name;

    /**
     * 类型（DIRECTORY:目录 MENU:菜单 BUTTON:按钮）
     */
    private PermissionType type;

    /**
     * 路由地址 或 外链地址,仅对目录和菜单有效
     */
    private String path;

    /**
     * 路径参数,仅对菜单有效
     */
    private String pathParams;

    /**
     * 权限标识，仅对按钮有效
     */
    private String permission;

    /**
     * 图标,仅对目录和菜单有效
     */
    private String icon;

    /**
     * 固定标签栏上，仅对菜单有效
     */
    private Boolean affixTab;

    /**
     * 忽略权限，没有权限或者未登录的时候可以直接访问该页面，仅对菜单有效
     */
    private Boolean ignoreAuth;

    /**
     * 是否缓存菜单，仅对菜单有效
     */
    private Boolean keepAlive;

    /**
     * 内嵌地址，仅对菜单有效
     */
    private String iframeSrc;

    /**
     * 是否自定义内嵌组件，仅对菜单有效且 iframeSrc 不为空
     */
    private Boolean customizeIframeComponent;

    /**
     * 隐藏菜单，但是可以通过路由访问
     */
    private Boolean hideMenu;

    /**
     * 禁用菜单，不能通过路由访问
     */
    private Boolean disabledMenu;

    /**
     * 排序
     */
    private Integer sortNum;

    /**
     * 父菜单 ID
     */
    private Long parentId;

    /**
     * 父权限
     */
    private TargetOf_parent parent;

    public PermissionView() {
    }

    public PermissionView(@NonNull Permission base) {
        this.id = base.id();
        this.createBy = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_CREATE_BY)) ? base.createBy() : null;
        this.createTime = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_CREATE_TIME)) ? base.createTime() : null;
        this.updateBy = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_UPDATE_BY)) ? base.updateBy() : null;
        this.updateTime = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_UPDATE_TIME)) ? base.updateTime() : null;
        this.name = base.name();
        this.type = base.type();
        this.path = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_PATH)) ? base.path() : null;
        this.pathParams = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_PATH_PARAMS)) ? base.pathParams() : null;
        this.permission = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_PERMISSION)) ? base.permission() : null;
        this.icon = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_ICON)) ? base.icon() : null;
        this.affixTab = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_AFFIX_TAB)) ? base.affixTab() : null;
        this.ignoreAuth = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_IGNORE_AUTH)) ? base.ignoreAuth() : null;
        this.keepAlive = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_KEEP_ALIVE)) ? base.keepAlive() : null;
        this.iframeSrc = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_IFRAME_SRC)) ? base.iframeSrc() : null;
        this.customizeIframeComponent = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_CUSTOMIZE_IFRAME_COMPONENT)) ? base.customizeIframeComponent() : null;
        this.hideMenu = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_HIDE_MENU)) ? base.hideMenu() : null;
        this.disabledMenu = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_DISABLED_MENU)) ? base.disabledMenu() : null;
        this.sortNum = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_SORT_NUM)) ? base.sortNum() : null;
        this.parentId = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_PARENT_ID)) ? base.parentId() : null;
        this.parent = PARENT_ACCESSOR.get(base);
    }

    @Description("权限 ID\n")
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

    @Description("菜单名称\n")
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

    @Description("类型（DIRECTORY:目录 MENU:菜单 BUTTON:按钮）\n")
    @NonNull
    public PermissionType getType() {
        if (type == null) {
            throw new IllegalStateException("The property \"type\" is not specified");
        }
        return type;
    }

    public void setType(@NonNull PermissionType type) {
        this.type = type;
    }

    @Description("路由地址 或 外链地址,仅对目录和菜单有效\n")
    @Nullable
    public String getPath() {
        return path;
    }

    public void setPath(@Nullable String path) {
        this.path = path;
    }

    @Description("路径参数,仅对菜单有效\n")
    @Nullable
    public String getPathParams() {
        return pathParams;
    }

    public void setPathParams(@Nullable String pathParams) {
        this.pathParams = pathParams;
    }

    @Description("权限标识，仅对按钮有效\n")
    @Nullable
    public String getPermission() {
        return permission;
    }

    public void setPermission(@Nullable String permission) {
        this.permission = permission;
    }

    @Description("图标,仅对目录和菜单有效\n")
    @Nullable
    public String getIcon() {
        return icon;
    }

    public void setIcon(@Nullable String icon) {
        this.icon = icon;
    }

    @Description("固定标签栏上，仅对菜单有效\n")
    @Nullable
    public Boolean getAffixTab() {
        return affixTab;
    }

    public void setAffixTab(@Nullable Boolean affixTab) {
        this.affixTab = affixTab;
    }

    @Description("忽略权限，没有权限或者未登录的时候可以直接访问该页面，仅对菜单有效\n")
    @Nullable
    public Boolean getIgnoreAuth() {
        return ignoreAuth;
    }

    public void setIgnoreAuth(@Nullable Boolean ignoreAuth) {
        this.ignoreAuth = ignoreAuth;
    }

    @Description("是否缓存菜单，仅对菜单有效\n")
    @Nullable
    public Boolean getKeepAlive() {
        return keepAlive;
    }

    public void setKeepAlive(@Nullable Boolean keepAlive) {
        this.keepAlive = keepAlive;
    }

    @Description("内嵌地址，仅对菜单有效\n")
    @Nullable
    public String getIframeSrc() {
        return iframeSrc;
    }

    public void setIframeSrc(@Nullable String iframeSrc) {
        this.iframeSrc = iframeSrc;
    }

    @Description("是否自定义内嵌组件，仅对菜单有效且 iframeSrc 不为空\n")
    @Nullable
    public Boolean getCustomizeIframeComponent() {
        return customizeIframeComponent;
    }

    public void setCustomizeIframeComponent(@Nullable Boolean customizeIframeComponent) {
        this.customizeIframeComponent = customizeIframeComponent;
    }

    @Description("隐藏菜单，但是可以通过路由访问\n")
    @Nullable
    public Boolean getHideMenu() {
        return hideMenu;
    }

    public void setHideMenu(@Nullable Boolean hideMenu) {
        this.hideMenu = hideMenu;
    }

    @Description("禁用菜单，不能通过路由访问\n")
    @Nullable
    public Boolean getDisabledMenu() {
        return disabledMenu;
    }

    public void setDisabledMenu(@Nullable Boolean disabledMenu) {
        this.disabledMenu = disabledMenu;
    }

    @Description("排序\n")
    @Nullable
    public Integer getSortNum() {
        return sortNum;
    }

    public void setSortNum(@Nullable Integer sortNum) {
        this.sortNum = sortNum;
    }

    @Description("父菜单 ID\n")
    @Nullable
    public Long getParentId() {
        return parentId;
    }

    public void setParentId(@Nullable Long parentId) {
        this.parentId = parentId;
    }

    @Description("父权限\n")
    @Nullable
    public TargetOf_parent getParent() {
        return parent;
    }

    public void setParent(@Nullable TargetOf_parent parent) {
        this.parent = parent;
    }

    @Override
    public Permission toEntity() {
        return PermissionDraft.$.produce(__draft -> {
            __draft.setId(this.id);
            __draft.setCreateBy(this.createBy);
            __draft.setCreateTime(this.createTime);
            __draft.setUpdateBy(this.updateBy);
            __draft.setUpdateTime(this.updateTime);
            __draft.setName(this.name);
            __draft.setType(this.type);
            __draft.setPath(this.path);
            __draft.setPathParams(this.pathParams);
            __draft.setPermission(this.permission);
            __draft.setIcon(this.icon);
            __draft.setAffixTab(this.affixTab);
            __draft.setIgnoreAuth(this.ignoreAuth);
            __draft.setKeepAlive(this.keepAlive);
            __draft.setIframeSrc(this.iframeSrc);
            __draft.setCustomizeIframeComponent(this.customizeIframeComponent);
            __draft.setHideMenu(this.hideMenu);
            __draft.setDisabledMenu(this.disabledMenu);
            __draft.setSortNum(this.sortNum);
            __draft.setParentId(this.parentId);
            PARENT_ACCESSOR.set(__draft, this.parent);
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
        hash = hash * 31 + Objects.hashCode(type);
        hash = hash * 31 + Objects.hashCode(path);
        hash = hash * 31 + Objects.hashCode(pathParams);
        hash = hash * 31 + Objects.hashCode(permission);
        hash = hash * 31 + Objects.hashCode(icon);
        hash = hash * 31 + Objects.hashCode(affixTab);
        hash = hash * 31 + Objects.hashCode(ignoreAuth);
        hash = hash * 31 + Objects.hashCode(keepAlive);
        hash = hash * 31 + Objects.hashCode(iframeSrc);
        hash = hash * 31 + Objects.hashCode(customizeIframeComponent);
        hash = hash * 31 + Objects.hashCode(hideMenu);
        hash = hash * 31 + Objects.hashCode(disabledMenu);
        hash = hash * 31 + Objects.hashCode(sortNum);
        hash = hash * 31 + Objects.hashCode(parentId);
        hash = hash * 31 + Objects.hashCode(parent);
        return hash;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        PermissionView other = (PermissionView) o;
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
        if (!Objects.equals(type, other.type)) {
            return false;
        }
        if (!Objects.equals(path, other.path)) {
            return false;
        }
        if (!Objects.equals(pathParams, other.pathParams)) {
            return false;
        }
        if (!Objects.equals(permission, other.permission)) {
            return false;
        }
        if (!Objects.equals(icon, other.icon)) {
            return false;
        }
        if (!Objects.equals(affixTab, other.affixTab)) {
            return false;
        }
        if (!Objects.equals(ignoreAuth, other.ignoreAuth)) {
            return false;
        }
        if (!Objects.equals(keepAlive, other.keepAlive)) {
            return false;
        }
        if (!Objects.equals(iframeSrc, other.iframeSrc)) {
            return false;
        }
        if (!Objects.equals(customizeIframeComponent, other.customizeIframeComponent)) {
            return false;
        }
        if (!Objects.equals(hideMenu, other.hideMenu)) {
            return false;
        }
        if (!Objects.equals(disabledMenu, other.disabledMenu)) {
            return false;
        }
        if (!Objects.equals(sortNum, other.sortNum)) {
            return false;
        }
        if (!Objects.equals(parentId, other.parentId)) {
            return false;
        }
        if (!Objects.equals(parent, other.parent)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("PermissionView").append('(');
        builder.append("").append("id=").append(id);
        builder.append(", ").append("createBy=").append(createBy);
        builder.append(", ").append("createTime=").append(createTime);
        builder.append(", ").append("updateBy=").append(updateBy);
        builder.append(", ").append("updateTime=").append(updateTime);
        builder.append(", ").append("name=").append(name);
        builder.append(", ").append("type=").append(type);
        builder.append(", ").append("path=").append(path);
        builder.append(", ").append("pathParams=").append(pathParams);
        builder.append(", ").append("permission=").append(permission);
        builder.append(", ").append("icon=").append(icon);
        builder.append(", ").append("affixTab=").append(affixTab);
        builder.append(", ").append("ignoreAuth=").append(ignoreAuth);
        builder.append(", ").append("keepAlive=").append(keepAlive);
        builder.append(", ").append("iframeSrc=").append(iframeSrc);
        builder.append(", ").append("customizeIframeComponent=").append(customizeIframeComponent);
        builder.append(", ").append("hideMenu=").append(hideMenu);
        builder.append(", ").append("disabledMenu=").append(disabledMenu);
        builder.append(", ").append("sortNum=").append(sortNum);
        builder.append(", ").append("parentId=").append(parentId);
        builder.append(", ").append("parent=").append(parent);
        builder.append(')');
        return builder.toString();
    }

    @GeneratedBy
    public static class TargetOf_parent implements View<Permission> {
        public static final DtoMetadata<Permission, TargetOf_parent> METADATA = 
            new DtoMetadata<Permission, TargetOf_parent>(
                PermissionFetcher.$
                    .createBy()
                    .createTime()
                    .updateBy()
                    .updateTime()
                    .name()
                    .type()
                    .path()
                    .pathParams()
                    .permission()
                    .icon()
                    .affixTab()
                    .ignoreAuth()
                    .keepAlive()
                    .iframeSrc()
                    .customizeIframeComponent()
                    .hideMenu()
                    .disabledMenu()
                    .sortNum(),
                TargetOf_parent::new
        );

        /**
         * 权限 ID
         */
        private Long id;

        private Long createBy;

        private LocalDateTime createTime;

        private Long updateBy;

        private LocalDateTime updateTime;

        /**
         * 菜单名称
         */
        private String name;

        /**
         * 类型（DIRECTORY:目录 MENU:菜单 BUTTON:按钮）
         */
        private PermissionType type;

        /**
         * 路由地址 或 外链地址,仅对目录和菜单有效
         */
        private String path;

        /**
         * 路径参数,仅对菜单有效
         */
        private String pathParams;

        /**
         * 权限标识，仅对按钮有效
         */
        private String permission;

        /**
         * 图标,仅对目录和菜单有效
         */
        private String icon;

        /**
         * 固定标签栏上，仅对菜单有效
         */
        private Boolean affixTab;

        /**
         * 忽略权限，没有权限或者未登录的时候可以直接访问该页面，仅对菜单有效
         */
        private Boolean ignoreAuth;

        /**
         * 是否缓存菜单，仅对菜单有效
         */
        private Boolean keepAlive;

        /**
         * 内嵌地址，仅对菜单有效
         */
        private String iframeSrc;

        /**
         * 是否自定义内嵌组件，仅对菜单有效且 iframeSrc 不为空
         */
        private Boolean customizeIframeComponent;

        /**
         * 隐藏菜单，但是可以通过路由访问
         */
        private Boolean hideMenu;

        /**
         * 禁用菜单，不能通过路由访问
         */
        private Boolean disabledMenu;

        /**
         * 排序
         */
        private Integer sortNum;

        public TargetOf_parent() {
        }

        public TargetOf_parent(@NonNull Permission base) {
            this.id = base.id();
            this.createBy = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_CREATE_BY)) ? base.createBy() : null;
            this.createTime = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_CREATE_TIME)) ? base.createTime() : null;
            this.updateBy = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_UPDATE_BY)) ? base.updateBy() : null;
            this.updateTime = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_UPDATE_TIME)) ? base.updateTime() : null;
            this.name = base.name();
            this.type = base.type();
            this.path = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_PATH)) ? base.path() : null;
            this.pathParams = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_PATH_PARAMS)) ? base.pathParams() : null;
            this.permission = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_PERMISSION)) ? base.permission() : null;
            this.icon = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_ICON)) ? base.icon() : null;
            this.affixTab = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_AFFIX_TAB)) ? base.affixTab() : null;
            this.ignoreAuth = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_IGNORE_AUTH)) ? base.ignoreAuth() : null;
            this.keepAlive = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_KEEP_ALIVE)) ? base.keepAlive() : null;
            this.iframeSrc = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_IFRAME_SRC)) ? base.iframeSrc() : null;
            this.customizeIframeComponent = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_CUSTOMIZE_IFRAME_COMPONENT)) ? base.customizeIframeComponent() : null;
            this.hideMenu = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_HIDE_MENU)) ? base.hideMenu() : null;
            this.disabledMenu = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_DISABLED_MENU)) ? base.disabledMenu() : null;
            this.sortNum = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_SORT_NUM)) ? base.sortNum() : null;
        }

        @Description("权限 ID\n")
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

        @Description("菜单名称\n")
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

        @Description("类型（DIRECTORY:目录 MENU:菜单 BUTTON:按钮）\n")
        @NonNull
        public PermissionType getType() {
            if (type == null) {
                throw new IllegalStateException("The property \"type\" is not specified");
            }
            return type;
        }

        public void setType(@NonNull PermissionType type) {
            this.type = type;
        }

        @Description("路由地址 或 外链地址,仅对目录和菜单有效\n")
        @Nullable
        public String getPath() {
            return path;
        }

        public void setPath(@Nullable String path) {
            this.path = path;
        }

        @Description("路径参数,仅对菜单有效\n")
        @Nullable
        public String getPathParams() {
            return pathParams;
        }

        public void setPathParams(@Nullable String pathParams) {
            this.pathParams = pathParams;
        }

        @Description("权限标识，仅对按钮有效\n")
        @Nullable
        public String getPermission() {
            return permission;
        }

        public void setPermission(@Nullable String permission) {
            this.permission = permission;
        }

        @Description("图标,仅对目录和菜单有效\n")
        @Nullable
        public String getIcon() {
            return icon;
        }

        public void setIcon(@Nullable String icon) {
            this.icon = icon;
        }

        @Description("固定标签栏上，仅对菜单有效\n")
        @Nullable
        public Boolean getAffixTab() {
            return affixTab;
        }

        public void setAffixTab(@Nullable Boolean affixTab) {
            this.affixTab = affixTab;
        }

        @Description("忽略权限，没有权限或者未登录的时候可以直接访问该页面，仅对菜单有效\n")
        @Nullable
        public Boolean getIgnoreAuth() {
            return ignoreAuth;
        }

        public void setIgnoreAuth(@Nullable Boolean ignoreAuth) {
            this.ignoreAuth = ignoreAuth;
        }

        @Description("是否缓存菜单，仅对菜单有效\n")
        @Nullable
        public Boolean getKeepAlive() {
            return keepAlive;
        }

        public void setKeepAlive(@Nullable Boolean keepAlive) {
            this.keepAlive = keepAlive;
        }

        @Description("内嵌地址，仅对菜单有效\n")
        @Nullable
        public String getIframeSrc() {
            return iframeSrc;
        }

        public void setIframeSrc(@Nullable String iframeSrc) {
            this.iframeSrc = iframeSrc;
        }

        @Description("是否自定义内嵌组件，仅对菜单有效且 iframeSrc 不为空\n")
        @Nullable
        public Boolean getCustomizeIframeComponent() {
            return customizeIframeComponent;
        }

        public void setCustomizeIframeComponent(@Nullable Boolean customizeIframeComponent) {
            this.customizeIframeComponent = customizeIframeComponent;
        }

        @Description("隐藏菜单，但是可以通过路由访问\n")
        @Nullable
        public Boolean getHideMenu() {
            return hideMenu;
        }

        public void setHideMenu(@Nullable Boolean hideMenu) {
            this.hideMenu = hideMenu;
        }

        @Description("禁用菜单，不能通过路由访问\n")
        @Nullable
        public Boolean getDisabledMenu() {
            return disabledMenu;
        }

        public void setDisabledMenu(@Nullable Boolean disabledMenu) {
            this.disabledMenu = disabledMenu;
        }

        @Description("排序\n")
        @Nullable
        public Integer getSortNum() {
            return sortNum;
        }

        public void setSortNum(@Nullable Integer sortNum) {
            this.sortNum = sortNum;
        }

        @Override
        public Permission toEntity() {
            return PermissionDraft.$.produce(__draft -> {
                __draft.setId(this.id);
                __draft.setCreateBy(this.createBy);
                __draft.setCreateTime(this.createTime);
                __draft.setUpdateBy(this.updateBy);
                __draft.setUpdateTime(this.updateTime);
                __draft.setName(this.name);
                __draft.setType(this.type);
                __draft.setPath(this.path);
                __draft.setPathParams(this.pathParams);
                __draft.setPermission(this.permission);
                __draft.setIcon(this.icon);
                __draft.setAffixTab(this.affixTab);
                __draft.setIgnoreAuth(this.ignoreAuth);
                __draft.setKeepAlive(this.keepAlive);
                __draft.setIframeSrc(this.iframeSrc);
                __draft.setCustomizeIframeComponent(this.customizeIframeComponent);
                __draft.setHideMenu(this.hideMenu);
                __draft.setDisabledMenu(this.disabledMenu);
                __draft.setSortNum(this.sortNum);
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
            hash = hash * 31 + Objects.hashCode(type);
            hash = hash * 31 + Objects.hashCode(path);
            hash = hash * 31 + Objects.hashCode(pathParams);
            hash = hash * 31 + Objects.hashCode(permission);
            hash = hash * 31 + Objects.hashCode(icon);
            hash = hash * 31 + Objects.hashCode(affixTab);
            hash = hash * 31 + Objects.hashCode(ignoreAuth);
            hash = hash * 31 + Objects.hashCode(keepAlive);
            hash = hash * 31 + Objects.hashCode(iframeSrc);
            hash = hash * 31 + Objects.hashCode(customizeIframeComponent);
            hash = hash * 31 + Objects.hashCode(hideMenu);
            hash = hash * 31 + Objects.hashCode(disabledMenu);
            hash = hash * 31 + Objects.hashCode(sortNum);
            return hash;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            TargetOf_parent other = (TargetOf_parent) o;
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
            if (!Objects.equals(type, other.type)) {
                return false;
            }
            if (!Objects.equals(path, other.path)) {
                return false;
            }
            if (!Objects.equals(pathParams, other.pathParams)) {
                return false;
            }
            if (!Objects.equals(permission, other.permission)) {
                return false;
            }
            if (!Objects.equals(icon, other.icon)) {
                return false;
            }
            if (!Objects.equals(affixTab, other.affixTab)) {
                return false;
            }
            if (!Objects.equals(ignoreAuth, other.ignoreAuth)) {
                return false;
            }
            if (!Objects.equals(keepAlive, other.keepAlive)) {
                return false;
            }
            if (!Objects.equals(iframeSrc, other.iframeSrc)) {
                return false;
            }
            if (!Objects.equals(customizeIframeComponent, other.customizeIframeComponent)) {
                return false;
            }
            if (!Objects.equals(hideMenu, other.hideMenu)) {
                return false;
            }
            if (!Objects.equals(disabledMenu, other.disabledMenu)) {
                return false;
            }
            if (!Objects.equals(sortNum, other.sortNum)) {
                return false;
            }
            return true;
        }

        @Override
        public String toString() {
            StringBuilder builder = new StringBuilder();
            builder.append("PermissionView.TargetOf_parent").append('(');
            builder.append("").append("id=").append(id);
            builder.append(", ").append("createBy=").append(createBy);
            builder.append(", ").append("createTime=").append(createTime);
            builder.append(", ").append("updateBy=").append(updateBy);
            builder.append(", ").append("updateTime=").append(updateTime);
            builder.append(", ").append("name=").append(name);
            builder.append(", ").append("type=").append(type);
            builder.append(", ").append("path=").append(path);
            builder.append(", ").append("pathParams=").append(pathParams);
            builder.append(", ").append("permission=").append(permission);
            builder.append(", ").append("icon=").append(icon);
            builder.append(", ").append("affixTab=").append(affixTab);
            builder.append(", ").append("ignoreAuth=").append(ignoreAuth);
            builder.append(", ").append("keepAlive=").append(keepAlive);
            builder.append(", ").append("iframeSrc=").append(iframeSrc);
            builder.append(", ").append("customizeIframeComponent=").append(customizeIframeComponent);
            builder.append(", ").append("hideMenu=").append(hideMenu);
            builder.append(", ").append("disabledMenu=").append(disabledMenu);
            builder.append(", ").append("sortNum=").append(sortNum);
            builder.append(')');
            return builder.toString();
        }
    }
}
