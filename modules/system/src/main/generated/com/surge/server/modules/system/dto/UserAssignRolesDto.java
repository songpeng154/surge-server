package com.surge.server.modules.system.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.surge.server.modules.system.entity.Role;
import com.surge.server.modules.system.entity.User;
import com.surge.server.modules.system.entity.UserDraft;
import com.surge.server.modules.system.entity.UserFetcher;
import com.surge.server.modules.system.entity.UserProps;
import jakarta.validation.constraints.NotNull;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.babyfish.jimmer.Input;
import org.babyfish.jimmer.client.Description;
import org.babyfish.jimmer.impl.util.DtoPropAccessor;
import org.babyfish.jimmer.internal.FixedInputField;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.sql.fetcher.DtoMetadata;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@GeneratedBy(
        file = "<system>/src/main/dto/User.dto"
)
@JsonDeserialize(
        builder = UserAssignRolesDto.Builder.class
)
public class UserAssignRolesDto implements Input<User> {
    public static final DtoMetadata<User, UserAssignRolesDto> METADATA = 
        new DtoMetadata<User, UserAssignRolesDto>(
            UserFetcher.$
                .roles(),
            UserAssignRolesDto::new
    );

    private static final DtoPropAccessor ROLE_IDS_ACCESSOR = new DtoPropAccessor(
        true,
        new int[] { UserDraft.Producer.SLOT_ROLES },
        DtoPropAccessor.idListGetter(Role.class, UserProps.ROLES.unwrap().getAssociatedIdConverter(false)),
        DtoPropAccessor.idListSetter(Role.class, UserProps.ROLES.unwrap().getAssociatedIdConverter(false))
    );

    /**
     * 用户 ID
     */
    @FixedInputField
    @NotNull
    private Long id;

    /**
     * 角色列表
     */
    @FixedInputField
    @NotNull
    private List<Long> roleIds;

    public UserAssignRolesDto() {
    }

    public UserAssignRolesDto(@NonNull User base) {
        this.id = base.id();
        this.roleIds = ROLE_IDS_ACCESSOR.get(base);
    }

    @Description("用户 ID\n")
    @NotNull
    public long getId() {
        if (id == null) {
            throw new IllegalStateException("The property \"id\" is not specified");
        }
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    @Description("角色列表\n")
    @NonNull
    @NotNull
    public List<Long> getRoleIds() {
        if (roleIds == null) {
            // GraphQLInput requires `obj.getRoleIds().add(...)`
            return this.roleIds = new ArrayList<>();
        }
        return roleIds;
    }

    public void setRoleIds(@NonNull List<Long> roleIds) {
        this.roleIds = roleIds;
    }

    @Override
    public User toEntity() {
        return toEntityById(null);
    }

    public User toEntityById(@Nullable Long id) {
        return UserDraft.$.produce(__draft -> {
            __draft.setId(this.id);
            ROLE_IDS_ACCESSOR.set(__draft, this.roleIds != null ? this.roleIds : Collections.emptyList());
            if (id != null) {
                __draft.setId(id);
            }
        });
    }

    @Override
    public int hashCode() {
        int hash = Long.hashCode(id);
        hash = hash * 31 + Objects.hashCode(roleIds);
        return hash;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        UserAssignRolesDto other = (UserAssignRolesDto) o;
        if (!Objects.equals(id, other.id)) {
            return false;
        }
        if (!Objects.equals(roleIds, other.roleIds)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("UserAssignRolesDto").append('(');
        builder.append("").append("id=").append(id);
        builder.append(", ").append("roleIds=").append(roleIds);
        builder.append(')');
        return builder.toString();
    }

    @JsonPOJOBuilder(
            withPrefix = ""
    )
    public static class Builder {
        private Long id;

        private List<Long> roleIds;

        public Builder id(long id) {
            this.id = Objects.requireNonNull(id, "The property \"id\" cannot be null");
            return this;
        }

        public Builder roleIds(List<Long> roleIds) {
            this.roleIds = Objects.requireNonNull(roleIds, "The property \"roleIds\" cannot be null");
            return this;
        }

        public UserAssignRolesDto build() {
            UserAssignRolesDto _input = new UserAssignRolesDto();
            if (id == null) {
                throw Input.unknownNonNullProperty(UserAssignRolesDto.class, "id");
            }
            _input.setId(id);
            if (roleIds == null) {
                throw Input.unknownNonNullProperty(UserAssignRolesDto.class, "roleIds");
            }
            _input.setRoleIds(roleIds);
            return _input;
        }
    }
}
