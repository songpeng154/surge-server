package com.surge.server.modules.system.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.surge.server.modules.system.entity.User;
import com.surge.server.modules.system.entity.UserDraft;
import com.surge.server.modules.system.entity.UserFetcher;
import com.surge.server.modules.system.enums.UserStatus;
import jakarta.validation.constraints.NotNull;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.util.Objects;
import org.babyfish.jimmer.Input;
import org.babyfish.jimmer.client.Description;
import org.babyfish.jimmer.internal.FixedInputField;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.sql.fetcher.DtoMetadata;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@GeneratedBy(
        file = "<system>/src/main/dto/User.dto"
)
@JsonDeserialize(
        builder = UserUpdateStatusDto.Builder.class
)
public class UserUpdateStatusDto implements Input<User> {
    public static final DtoMetadata<User, UserUpdateStatusDto> METADATA = 
        new DtoMetadata<User, UserUpdateStatusDto>(
            UserFetcher.$
                .status(),
            UserUpdateStatusDto::new
    );

    /**
     * 用户状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    @FixedInputField
    @NotNull
    private UserStatus status;

    public UserUpdateStatusDto() {
    }

    public UserUpdateStatusDto(@NonNull User base) {
        this.status = base.status();
    }

    @Description("用户状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED\n")
    @NonNull
    @NotNull
    public UserStatus getStatus() {
        if (status == null) {
            throw new IllegalStateException("The property \"status\" is not specified");
        }
        return status;
    }

    public void setStatus(@NonNull UserStatus status) {
        this.status = status;
    }

    @Override
    public User toEntity() {
        return toEntityById(null);
    }

    public User toEntityById(@Nullable Long id) {
        return UserDraft.$.produce(__draft -> {
            __draft.setStatus(this.status);
            if (id != null) {
                __draft.setId(id);
            }
        });
    }

    @Override
    public int hashCode() {
        int hash = Objects.hashCode(status);
        return hash;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        UserUpdateStatusDto other = (UserUpdateStatusDto) o;
        if (!Objects.equals(status, other.status)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("UserUpdateStatusDto").append('(');
        builder.append("").append("status=").append(status);
        builder.append(')');
        return builder.toString();
    }

    @JsonPOJOBuilder(
            withPrefix = ""
    )
    public static class Builder {
        private UserStatus status;

        public Builder status(UserStatus status) {
            this.status = Objects.requireNonNull(status, "The property \"status\" cannot be null");
            return this;
        }

        public UserUpdateStatusDto build() {
            UserUpdateStatusDto _input = new UserUpdateStatusDto();
            if (status == null) {
                throw Input.unknownNonNullProperty(UserUpdateStatusDto.class, "status");
            }
            _input.setStatus(status);
            return _input;
        }
    }
}
