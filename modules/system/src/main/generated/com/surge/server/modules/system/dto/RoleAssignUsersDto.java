package com.surge.server.modules.system.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.surge.server.modules.system.entity.Role;
import com.surge.server.modules.system.entity.RoleDraft;
import com.surge.server.modules.system.entity.RoleFetcher;
import com.surge.server.modules.system.entity.RoleProps;
import com.surge.server.modules.system.entity.User;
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
        file = "<system>/src/main/dto/Role.dto"
)
@JsonDeserialize(
        builder = RoleAssignUsersDto.Builder.class
)
public class RoleAssignUsersDto implements Input<Role> {
    public static final DtoMetadata<Role, RoleAssignUsersDto> METADATA = 
        new DtoMetadata<Role, RoleAssignUsersDto>(
            RoleFetcher.$
                .users(),
            RoleAssignUsersDto::new
    );

    private static final DtoPropAccessor USER_IDS_ACCESSOR = new DtoPropAccessor(
        true,
        new int[] { RoleDraft.Producer.SLOT_USERS },
        DtoPropAccessor.idListGetter(User.class, RoleProps.USERS.unwrap().getAssociatedIdConverter(false)),
        DtoPropAccessor.idListSetter(User.class, RoleProps.USERS.unwrap().getAssociatedIdConverter(false))
    );

    /**
     * 用户ID列表
     */
    @FixedInputField
    @NotNull
    private List<Long> userIds;

    public RoleAssignUsersDto() {
    }

    public RoleAssignUsersDto(@NonNull Role base) {
        this.userIds = USER_IDS_ACCESSOR.get(base);
    }

    @Description("用户ID列表\n")
    @NonNull
    @NotNull
    public List<Long> getUserIds() {
        if (userIds == null) {
            // GraphQLInput requires `obj.getUserIds().add(...)`
            return this.userIds = new ArrayList<>();
        }
        return userIds;
    }

    public void setUserIds(@NonNull List<Long> userIds) {
        this.userIds = userIds;
    }

    @Override
    public Role toEntity() {
        return toEntityById(null);
    }

    public Role toEntityById(@Nullable Long id) {
        return RoleDraft.$.produce(__draft -> {
            USER_IDS_ACCESSOR.set(__draft, this.userIds != null ? this.userIds : Collections.emptyList());
            if (id != null) {
                __draft.setId(id);
            }
        });
    }

    @Override
    public int hashCode() {
        int hash = Objects.hashCode(userIds);
        return hash;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        RoleAssignUsersDto other = (RoleAssignUsersDto) o;
        if (!Objects.equals(userIds, other.userIds)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("RoleAssignUsersDto").append('(');
        builder.append("").append("userIds=").append(userIds);
        builder.append(')');
        return builder.toString();
    }

    @JsonPOJOBuilder(
            withPrefix = ""
    )
    public static class Builder {
        private List<Long> userIds;

        public Builder userIds(List<Long> userIds) {
            this.userIds = Objects.requireNonNull(userIds, "The property \"userIds\" cannot be null");
            return this;
        }

        public RoleAssignUsersDto build() {
            RoleAssignUsersDto _input = new RoleAssignUsersDto();
            if (userIds == null) {
                throw Input.unknownNonNullProperty(RoleAssignUsersDto.class, "userIds");
            }
            _input.setUserIds(userIds);
            return _input;
        }
    }
}
