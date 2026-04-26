package com.surge.server.modules.system.dto;

import com.surge.server.modules.system.entity.Permission;
import com.surge.server.modules.system.entity.PermissionProps;
import com.surge.server.modules.system.entity.PermissionTable;
import com.surge.server.modules.system.enums.PermissionType;
import java.lang.Class;
import java.lang.Long;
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
        file = "<system>/src/main/dto/Permission.dto"
)
public class PermissionSpec implements JSpecification<Permission, PermissionTable> {
    /**
     * 菜单名称
     */
    private String name;

    /**
     * 父菜单 ID
     */
    private Long parentId;

    /**
     * 类型（DIRECTORY:目录 MENU:菜单 BUTTON:按钮）
     */
    private PermissionType type;

    public PermissionSpec() {
    }

    @Description("菜单名称\n")
    @Nullable
    public String getName() {
        return name;
    }

    public void setName(@Nullable String name) {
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
    @Nullable
    public PermissionType getType() {
        return type;
    }

    public void setType(@Nullable PermissionType type) {
        this.type = type;
    }

    @Override
    public Class<Permission> entityType() {
        return Permission.class;
    }

    @Override
    public void applyTo(SpecificationArgs<Permission, PermissionTable> args) {
        PredicateApplier __applier = args.getApplier();
        __applier.like(new ImmutableProp[] { PermissionProps.NAME.unwrap() }, this.getName(), true, false, false);
        __applier.eq(new ImmutableProp[] { PermissionProps.PARENT_ID.unwrap() }, this.getParentId());
        __applier.eq(new ImmutableProp[] { PermissionProps.TYPE.unwrap() }, this.getType());
    }

    @Override
    public int hashCode() {
        int hash = Objects.hashCode(name);
        hash = hash * 31 + Objects.hashCode(parentId);
        hash = hash * 31 + Objects.hashCode(type);
        return hash;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        PermissionSpec other = (PermissionSpec) o;
        if (!Objects.equals(name, other.name)) {
            return false;
        }
        if (!Objects.equals(parentId, other.parentId)) {
            return false;
        }
        if (!Objects.equals(type, other.type)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("PermissionSpec").append('(');
        builder.append("").append("name=").append(name);
        builder.append(", ").append("parentId=").append(parentId);
        builder.append(", ").append("type=").append(type);
        builder.append(')');
        return builder.toString();
    }
}
