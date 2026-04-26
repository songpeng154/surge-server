package com.surge.server.modules.system.entity.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.surge.server.common.enums.CommonStatus;
import com.surge.server.modules.system.entity.Dict;
import com.surge.server.modules.system.entity.DictDraft;
import com.surge.server.modules.system.entity.DictFetcher;
import jakarta.validation.constraints.NotBlank;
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
import org.babyfish.jimmer.meta.PropId;
import org.babyfish.jimmer.runtime.ImmutableSpi;
import org.babyfish.jimmer.sql.fetcher.DtoMetadata;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@GeneratedBy(
        file = "<system>/src/main/dto/Dict.dto"
)
@JsonDeserialize(
        builder = DictSaveDto.Builder.class
)
@Description("字典类型表\n"
                + "对应数据库表: sys_dict\n")
public class DictSaveDto implements Input<Dict> {
    public static final DtoMetadata<Dict, DictSaveDto> METADATA = 
        new DtoMetadata<Dict, DictSaveDto>(
            DictFetcher.$
                .name()
                .code()
                .status()
                .description(),
            DictSaveDto::new
    );

    /**
     * 字典名称
     */
    @FixedInputField
    @NotBlank
    private String name;

    /**
     * 字典编码 (核心业务键)
     */
    @FixedInputField
    @NotBlank
    private String code;

    /**
     * 状态
     * 数据库默认值: 'ENABLED'
     */
    @FixedInputField
    @NotNull
    private CommonStatus status;

    /**
     * 描述
     */
    private String description;

    public DictSaveDto() {
    }

    public DictSaveDto(@NonNull Dict base) {
        this.name = base.name();
        this.code = base.code();
        this.status = base.status();
        this.description = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictDraft.Producer.SLOT_DESCRIPTION)) ? base.description() : null;
    }

    @Description("字典名称\n")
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

    @Description("字典编码 (核心业务键)\n")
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

    @Description("状态\n"
                    + "数据库默认值: 'ENABLED'\n")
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

    @Override
    public Dict toEntity() {
        return toEntityById(null);
    }

    public Dict toEntityById(@Nullable Long id) {
        return DictDraft.$.produce(__draft -> {
            __draft.setName(this.name);
            __draft.setCode(this.code);
            __draft.setStatus(this.status);
            __draft.setDescription(this.description);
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
        return hash;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        DictSaveDto other = (DictSaveDto) o;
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
        builder.append("DictSaveDto").append('(');
        builder.append("").append("name=").append(name);
        builder.append(", ").append("code=").append(code);
        builder.append(", ").append("status=").append(status);
        builder.append(", ").append("description=").append(description);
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

        public DictSaveDto build() {
            DictSaveDto _input = new DictSaveDto();
            if (name == null) {
                throw Input.unknownNonNullProperty(DictSaveDto.class, "name");
            }
            _input.setName(name);
            if (code == null) {
                throw Input.unknownNonNullProperty(DictSaveDto.class, "code");
            }
            _input.setCode(code);
            if (status == null) {
                throw Input.unknownNonNullProperty(DictSaveDto.class, "status");
            }
            _input.setStatus(status);
            _input.setDescription(description);
            return _input;
        }
    }
}
