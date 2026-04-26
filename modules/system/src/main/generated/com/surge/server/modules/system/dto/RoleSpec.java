package com.surge.server.modules.system.dto;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.modules.system.entity.Role;
import com.surge.server.modules.system.entity.RoleProps;
import com.surge.server.modules.system.entity.RoleTable;
import java.lang.Class;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.babyfish.jimmer.client.Description;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.meta.ImmutableProp;
import org.babyfish.jimmer.sql.ast.query.specification.JSpecification;
import org.babyfish.jimmer.sql.ast.query.specification.PredicateApplier;
import org.babyfish.jimmer.sql.ast.query.specification.SpecificationArgs;
import org.jspecify.annotations.Nullable;

@GeneratedBy(
        file = "<system>/src/main/dto/Role.dto"
)
public class RoleSpec implements JSpecification<Role, RoleTable> {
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

    public RoleSpec() {
    }

    @Description("角色名称\n")
    @Nullable
    public String getName() {
        return name;
    }

    public void setName(@Nullable String name) {
        this.name = name;
    }

    @Description("角色标识\n")
    @Nullable
    public String getCode() {
        return code;
    }

    public void setCode(@Nullable String code) {
        this.code = code;
    }

    @Description("角色状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED\n")
    @Nullable
    public CommonStatus getStatus() {
        return status;
    }

    public void setStatus(@Nullable CommonStatus status) {
        this.status = status;
    }

    @Override
    public Class<Role> entityType() {
        return Role.class;
    }

    @Override
    public void applyTo(SpecificationArgs<Role, RoleTable> args) {
        PredicateApplier __applier = args.getApplier();
        __applier.like(new ImmutableProp[] { RoleProps.NAME.unwrap() }, this.getName(), true, false, false);
        __applier.eq(new ImmutableProp[] { RoleProps.CODE.unwrap() }, this.getCode());
        __applier.eq(new ImmutableProp[] { RoleProps.STATUS.unwrap() }, this.getStatus());
    }

    @Override
    public int hashCode() {
        int hash = Objects.hashCode(name);
        hash = hash * 31 + Objects.hashCode(code);
        hash = hash * 31 + Objects.hashCode(status);
        return hash;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        RoleSpec other = (RoleSpec) o;
        if (!Objects.equals(name, other.name)) {
            return false;
        }
        if (!Objects.equals(code, other.code)) {
            return false;
        }
        if (!Objects.equals(status, other.status)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("RoleSpec").append('(');
        builder.append("").append("name=").append(name);
        builder.append(", ").append("code=").append(code);
        builder.append(", ").append("status=").append(status);
        builder.append(')');
        return builder.toString();
    }
}
