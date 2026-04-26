package com.surge.server.modules.system.dto;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.modules.system.entity.Role;
import com.surge.server.modules.system.entity.RoleDraft;
import com.surge.server.modules.system.entity.RoleFetcher;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.time.LocalDateTime;
import java.util.Objects;
import org.babyfish.jimmer.View;
import org.babyfish.jimmer.client.Description;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.meta.PropId;
import org.babyfish.jimmer.runtime.ImmutableSpi;
import org.babyfish.jimmer.sql.fetcher.DtoMetadata;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@GeneratedBy(
        file = "<system>/src/main/dto/Role.dto"
)
public class RoleSelfView implements View<Role> {
    public static final DtoMetadata<Role, RoleSelfView> METADATA = 
        new DtoMetadata<Role, RoleSelfView>(
            RoleFetcher.$
                .createBy()
                .createTime()
                .updateBy()
                .updateTime()
                .name()
                .code()
                .status()
                .description(),
            RoleSelfView::new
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

    public RoleSelfView() {
    }

    public RoleSelfView(@NonNull Role base) {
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
        RoleSelfView other = (RoleSelfView) o;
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
        builder.append("RoleSelfView").append('(');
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
