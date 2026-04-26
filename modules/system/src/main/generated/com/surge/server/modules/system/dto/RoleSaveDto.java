package com.surge.server.modules.system.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.surge.server.common.enums.CommonStatus;
import com.surge.server.modules.system.entity.Permission;
import com.surge.server.modules.system.entity.Role;
import com.surge.server.modules.system.entity.RoleDraft;
import com.surge.server.modules.system.entity.RoleFetcher;
import com.surge.server.modules.system.entity.RoleProps;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
        file = "<system>/src/main/dto/Role.dto"
)
@JsonDeserialize(
        builder = RoleSaveDto.Builder.class
)
public class RoleSaveDto implements Input<Role> {
    public static final DtoMetadata<Role, RoleSaveDto> METADATA = 
        new DtoMetadata<Role, RoleSaveDto>(
            RoleFetcher.$
                .name()
                .code()
                .status()
                .description()
                .permissions(),
            RoleSaveDto::new
    );

    private static final DtoPropAccessor PERMISSION_IDS_ACCESSOR = new DtoPropAccessor(
        false,
        new int[] { RoleDraft.Producer.SLOT_PERMISSIONS },
        DtoPropAccessor.idListGetter(Permission.class, RoleProps.PERMISSIONS.unwrap().getAssociatedIdConverter(false)),
        DtoPropAccessor.idListSetter(Permission.class, RoleProps.PERMISSIONS.unwrap().getAssociatedIdConverter(false))
    );

    /**
     * 角色名称
     */
    @FixedInputField
    @NotBlank
    private String name;

    /**
     * 角色标识
     */
    @FixedInputField
    @NotBlank
    private String code;

    /**
     * 角色状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    @FixedInputField
    @NotNull
    private CommonStatus status;

    /**
     * 描述
     */
    private String description;

    /**
     * 权限列表
     */
    private List<Long> permissionIds;

    public RoleSaveDto() {
    }

    public RoleSaveDto(@NonNull Role base) {
        this.name = base.name();
        this.code = base.code();
        this.status = base.status();
        this.description = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(RoleDraft.Producer.SLOT_DESCRIPTION)) ? base.description() : null;
        this.permissionIds = PERMISSION_IDS_ACCESSOR.get(base);
    }

    @Description("角色名称\n")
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

    @Description("角色标识\n")
    @NonNull
    @NotBlank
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
    @NotNull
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

    @Description("权限列表\n")
    @Nullable
    public List<Long> getPermissionIds() {
        return permissionIds;
    }

    public void setPermissionIds(@Nullable List<Long> permissionIds) {
        this.permissionIds = permissionIds;
    }

    @Override
    public Role toEntity() {
        return toEntityById(null);
    }

    public Role toEntityById(@Nullable Long id) {
        return RoleDraft.$.produce(__draft -> {
            __draft.setName(this.name);
            __draft.setCode(this.code);
            __draft.setStatus(this.status);
            __draft.setDescription(this.description);
            PERMISSION_IDS_ACCESSOR.set(__draft, this.permissionIds != null ? this.permissionIds : Collections.emptyList());
            if (id != null) {
                __draft.setId(id);
            }
        });
    }

    @Override
    public int hashCode() {
        int hash = Objects.hashCode(name);
        hash = hash * 31 + Objects.hashCode(code);
        hash = hash * 31 + Objects.hashCode(status);
        hash = hash * 31 + Objects.hashCode(description);
        hash = hash * 31 + Objects.hashCode(permissionIds);
        return hash;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        RoleSaveDto other = (RoleSaveDto) o;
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
        if (!Objects.equals(permissionIds, other.permissionIds)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("RoleSaveDto").append('(');
        builder.append("").append("name=").append(name);
        builder.append(", ").append("code=").append(code);
        builder.append(", ").append("status=").append(status);
        builder.append(", ").append("description=").append(description);
        builder.append(", ").append("permissionIds=").append(permissionIds);
        builder.append(')');
        return builder.toString();
    }

    @JsonPOJOBuilder(
            withPrefix = ""
    )
    public static class Builder {
        private String name;

        private String code;

        private CommonStatus status;

        private String description;

        private List<Long> permissionIds;

        public Builder name(String name) {
            this.name = Objects.requireNonNull(name, "The property \"name\" cannot be null");
            return this;
        }

        public Builder code(String code) {
            this.code = Objects.requireNonNull(code, "The property \"code\" cannot be null");
            return this;
        }

        public Builder status(CommonStatus status) {
            this.status = Objects.requireNonNull(status, "The property \"status\" cannot be null");
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder permissionIds(List<Long> permissionIds) {
            this.permissionIds = permissionIds;
            return this;
        }

        public RoleSaveDto build() {
            RoleSaveDto _input = new RoleSaveDto();
            if (name == null) {
                throw Input.unknownNonNullProperty(RoleSaveDto.class, "name");
            }
            _input.setName(name);
            if (code == null) {
                throw Input.unknownNonNullProperty(RoleSaveDto.class, "code");
            }
            _input.setCode(code);
            if (status == null) {
                throw Input.unknownNonNullProperty(RoleSaveDto.class, "status");
            }
            _input.setStatus(status);
            _input.setDescription(description);
            _input.setPermissionIds(permissionIds);
            return _input;
        }
    }
}
