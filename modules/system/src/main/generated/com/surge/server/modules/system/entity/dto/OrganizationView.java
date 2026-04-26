package com.surge.server.modules.system.entity.dto;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.modules.system.entity.Organization;
import com.surge.server.modules.system.entity.OrganizationDraft;
import com.surge.server.modules.system.entity.OrganizationFetcher;
import java.lang.Boolean;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.babyfish.jimmer.View;
import org.babyfish.jimmer.client.Description;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.sql.fetcher.DtoMetadata;
import org.jspecify.annotations.NonNull;

@GeneratedBy(
        file = "<system>/src/main/dto/Organization.dto"
)
public class OrganizationView implements View<Organization> {
    public static final DtoMetadata<Organization, OrganizationView> METADATA = 
        new DtoMetadata<Organization, OrganizationView>(
            OrganizationFetcher.$
                .name()
                .status()
                .deleted(),
            OrganizationView::new
    );

    /**
     * 组织 ID
     */
    private Long id;

    /**
     * 组织名称
     */
    private String name;

    /**
     * 组织状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    private CommonStatus status;

    /**
     * 逻辑删除
     */
    private Boolean deleted;

    public OrganizationView() {
    }

    public OrganizationView(@NonNull Organization base) {
        this.id = base.id();
        this.name = base.name();
        this.status = base.status();
        this.deleted = base.deleted();
    }

    @Description("组织 ID\n")
    public long getId() {
        if (id == null) {
            throw new IllegalStateException("The property \"id\" is not specified");
        }
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    @Description("组织名称\n")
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

    @Description("组织状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED\n")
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

    @Description("逻辑删除\n")
    public boolean isDeleted() {
        if (deleted == null) {
            throw new IllegalStateException("The property \"deleted\" is not specified");
        }
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    @Override
    public Organization toEntity() {
        return OrganizationDraft.$.produce(__draft -> {
            __draft.setId(this.id);
            __draft.setName(this.name);
            __draft.setStatus(this.status);
            __draft.setDeleted(this.deleted);
        });
    }

    @Override
    public int hashCode() {
        int hash = Long.hashCode(id);
        hash = hash * 31 + Objects.hashCode(name);
        hash = hash * 31 + Objects.hashCode(status);
        hash = hash * 31 + Boolean.hashCode(deleted);
        return hash;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        OrganizationView other = (OrganizationView) o;
        if (!Objects.equals(id, other.id)) {
            return false;
        }
        if (!Objects.equals(name, other.name)) {
            return false;
        }
        if (!Objects.equals(status, other.status)) {
            return false;
        }
        if (!Objects.equals(deleted, other.deleted)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("OrganizationView").append('(');
        builder.append("").append("id=").append(id);
        builder.append(", ").append("name=").append(name);
        builder.append(", ").append("status=").append(status);
        builder.append(", ").append("deleted=").append(deleted);
        builder.append(')');
        return builder.toString();
    }
}
