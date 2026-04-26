package com.surge.server.modules.system.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.surge.server.modules.system.entity.Permission;
import com.surge.server.modules.system.entity.PermissionDraft;
import com.surge.server.modules.system.entity.PermissionFetcher;
import com.surge.server.modules.system.enums.PermissionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.lang.Boolean;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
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
        file = "<system>/src/main/dto/Permission.dto"
)
@JsonDeserialize(
        builder = PermissionUpdateDto.Builder.class
)
public class PermissionUpdateDto implements Input<Permission> {
    public static final DtoMetadata<Permission, PermissionUpdateDto> METADATA = 
        new DtoMetadata<Permission, PermissionUpdateDto>(
            PermissionFetcher.$
                .name()
                .parentId()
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
            PermissionUpdateDto::new
    );

    private static final DtoPropAccessor ID_ACCESSOR = new DtoPropAccessor(
        false,
        new int[] { PermissionDraft.Producer.SLOT_ID }
    );

    /**
     * 权限 ID
     */
    @NotNull
    private Long id;

    /**
     * 菜单名称
     */
    @FixedInputField
    @NotBlank
    private String name;

    /**
     * 父菜单 ID
     */
    private Long parentId;

    /**
     * 类型（DIRECTORY:目录 MENU:菜单 BUTTON:按钮）
     */
    @FixedInputField
    @NotNull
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

    public PermissionUpdateDto() {
    }

    public PermissionUpdateDto(@NonNull Permission base) {
        this.id = ID_ACCESSOR.get(base);
        this.name = base.name();
        this.parentId = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(PermissionDraft.Producer.SLOT_PARENT_ID)) ? base.parentId() : null;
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
    @Nullable
    @NotNull
    public Long getId() {
        return id;
    }

    public void setId(@Nullable Long id) {
        this.id = id;
    }

    @Description("菜单名称\n")
    @NonNull
    @NotBlank
    public String getName() {
        if (name == null) {
            throw new IllegalStateException("The property \"name\" is not specified");
        }
        return name;
    }

    public void setName(@NonNull String name) {
        this.name = name;
    }

    @Description("父菜单 ID\n")
    @Nullable
    public Long getParentId() {
        return parentId;
    }

    public void setParentId(@Nullable Long parentId) {
        this.parentId = parentId;
    }

    @Description("类型（DIRECTORY:目录 MENU:菜单 BUTTON:按钮）\n")
    @NonNull
    @NotNull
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
        return toEntityById(null);
    }

    public Permission toEntityById(@Nullable Long id) {
        return PermissionDraft.$.produce(__draft -> {
            ID_ACCESSOR.set(__draft, this.id);
            __draft.setName(this.name);
            __draft.setParentId(this.parentId);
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
            if (id != null) {
                __draft.setId(id);
            }
        });
    }

    @Override
    public int hashCode() {
        int hash = Objects.hashCode(id);
        hash = hash * 31 + Objects.hashCode(name);
        hash = hash * 31 + Objects.hashCode(parentId);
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
        PermissionUpdateDto other = (PermissionUpdateDto) o;
        if (!Objects.equals(id, other.id)) {
            return false;
        }
        if (!Objects.equals(name, other.name)) {
            return false;
        }
        if (!Objects.equals(parentId, other.parentId)) {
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
        builder.append("PermissionUpdateDto").append('(');
        builder.append("").append("id=").append(id);
        builder.append(", ").append("name=").append(name);
        builder.append(", ").append("parentId=").append(parentId);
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

    @JsonPOJOBuilder(
            withPrefix = ""
    )
    public static class Builder {
        private Long id;

        private String name;

        private Long parentId;

        private PermissionType type;

        private String path;

        private String pathParams;

        private String permission;

        private String icon;

        private Boolean affixTab;

        private Boolean ignoreAuth;

        private Boolean keepAlive;

        private String iframeSrc;

        private Boolean customizeIframeComponent;

        private Boolean hideMenu;

        private Boolean disabledMenu;

        private Integer sortNum;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = Objects.requireNonNull(name, "The property \"name\" cannot be null");
            return this;
        }

        public Builder parentId(Long parentId) {
            this.parentId = parentId;
            return this;
        }

        public Builder type(PermissionType type) {
            this.type = Objects.requireNonNull(type, "The property \"type\" cannot be null");
            return this;
        }

        public Builder path(String path) {
            this.path = path;
            return this;
        }

        public Builder pathParams(String pathParams) {
            this.pathParams = pathParams;
            return this;
        }

        public Builder permission(String permission) {
            this.permission = permission;
            return this;
        }

        public Builder icon(String icon) {
            this.icon = icon;
            return this;
        }

        public Builder affixTab(Boolean affixTab) {
            this.affixTab = affixTab;
            return this;
        }

        public Builder ignoreAuth(Boolean ignoreAuth) {
            this.ignoreAuth = ignoreAuth;
            return this;
        }

        public Builder keepAlive(Boolean keepAlive) {
            this.keepAlive = keepAlive;
            return this;
        }

        public Builder iframeSrc(String iframeSrc) {
            this.iframeSrc = iframeSrc;
            return this;
        }

        public Builder customizeIframeComponent(Boolean customizeIframeComponent) {
            this.customizeIframeComponent = customizeIframeComponent;
            return this;
        }

        public Builder hideMenu(Boolean hideMenu) {
            this.hideMenu = hideMenu;
            return this;
        }

        public Builder disabledMenu(Boolean disabledMenu) {
            this.disabledMenu = disabledMenu;
            return this;
        }

        public Builder sortNum(Integer sortNum) {
            this.sortNum = sortNum;
            return this;
        }

        public PermissionUpdateDto build() {
            PermissionUpdateDto _input = new PermissionUpdateDto();
            _input.setId(id);
            if (name == null) {
                throw Input.unknownNonNullProperty(PermissionUpdateDto.class, "name");
            }
            _input.setName(name);
            _input.setParentId(parentId);
            if (type == null) {
                throw Input.unknownNonNullProperty(PermissionUpdateDto.class, "type");
            }
            _input.setType(type);
            _input.setPath(path);
            _input.setPathParams(pathParams);
            _input.setPermission(permission);
            _input.setIcon(icon);
            _input.setAffixTab(affixTab);
            _input.setIgnoreAuth(ignoreAuth);
            _input.setKeepAlive(keepAlive);
            _input.setIframeSrc(iframeSrc);
            _input.setCustomizeIframeComponent(customizeIframeComponent);
            _input.setHideMenu(hideMenu);
            _input.setDisabledMenu(disabledMenu);
            _input.setSortNum(sortNum);
            return _input;
        }
    }
}
