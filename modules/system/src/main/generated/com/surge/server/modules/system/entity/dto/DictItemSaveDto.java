package com.surge.server.modules.system.entity.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.surge.server.common.enums.CommonStatus;
import com.surge.server.modules.system.entity.DictItem;
import com.surge.server.modules.system.entity.DictItemDraft;
import com.surge.server.modules.system.entity.DictItemFetcher;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.lang.Integer;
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
        file = "<system>/src/main/dto/DictItem.dto"
)
@JsonDeserialize(
        builder = DictItemSaveDto.Builder.class
)
public class DictItemSaveDto implements Input<DictItem> {
    public static final DtoMetadata<DictItem, DictItemSaveDto> METADATA = 
        new DtoMetadata<DictItem, DictItemSaveDto>(
            DictItemFetcher.$
                .dictId()
                .label()
                .value()
                .status()
                .description()
                .sortNum()
                .themeColor()
                .themeType(),
            DictItemSaveDto::new
    );

    /**
     * 字典 ID
     */
    @FixedInputField
    @NotNull
    private Long dictId;

    /**
     * 字典项标签
     */
    @FixedInputField
    @NotBlank
    private String label;

    /**
     * 字典项编码
     */
    @FixedInputField
    @NotBlank
    private String value;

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

    /**
     * 排序号
     */
    private Integer sortNum;

    /**
     * 主题颜色
     */
    private String themeColor;

    /**
     * 主题类型
     */
    private String themeType;

    public DictItemSaveDto() {
    }

    public DictItemSaveDto(@NonNull DictItem base) {
        this.dictId = base.dictId();
        this.label = base.label();
        this.value = base.value();
        this.status = base.status();
        this.description = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictItemDraft.Producer.SLOT_DESCRIPTION)) ? base.description() : null;
        this.sortNum = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictItemDraft.Producer.SLOT_SORT_NUM)) ? base.sortNum() : null;
        this.themeColor = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictItemDraft.Producer.SLOT_THEME_COLOR)) ? base.themeColor() : null;
        this.themeType = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictItemDraft.Producer.SLOT_THEME_TYPE)) ? base.themeType() : null;
    }

    @Description("字典 ID\n")
    @NotNull
    public long getDictId() {
        if (dictId == null) {
            throw new IllegalStateException("The property \"dictId\" is not specified");
        }
        return dictId;
    }

    public void setDictId(long dictId) {
        this.dictId = dictId;
    }

    @Description("字典项标签\n")
    @NonNull
    @NotBlank
    public String getLabel() {
        if (label == null) {
            throw new IllegalStateException("The property \"label\" is not specified");
        }
        return label;
    }

    public void setLabel(@NonNull String label) {
        this.label = label;
    }

    @Description("字典项编码\n")
    @NonNull
    @NotBlank
    public String getValue() {
        if (value == null) {
            throw new IllegalStateException("The property \"value\" is not specified");
        }
        return value;
    }

    public void setValue(@NonNull String value) {
        this.value = value;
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

    @Description("排序号\n")
    @Nullable
    public Integer getSortNum() {
        return sortNum;
    }

    public void setSortNum(@Nullable Integer sortNum) {
        this.sortNum = sortNum;
    }

    @Description("主题颜色\n")
    @Nullable
    public String getThemeColor() {
        return themeColor;
    }

    public void setThemeColor(@Nullable String themeColor) {
        this.themeColor = themeColor;
    }

    @Description("主题类型\n")
    @Nullable
    public String getThemeType() {
        return themeType;
    }

    public void setThemeType(@Nullable String themeType) {
        this.themeType = themeType;
    }

    @Override
    public DictItem toEntity() {
        return toEntityById(null);
    }

    public DictItem toEntityById(@Nullable Long id) {
        return DictItemDraft.$.produce(__draft -> {
            __draft.setDictId(this.dictId);
            __draft.setLabel(this.label);
            __draft.setValue(this.value);
            __draft.setStatus(this.status);
            __draft.setDescription(this.description);
            __draft.setSortNum(this.sortNum);
            __draft.setThemeColor(this.themeColor);
            __draft.setThemeType(this.themeType);
            if (id != null) {
                __draft.setId(id);
            }
        });
    }

    @Override
    public int hashCode() {
        int hash = Long.hashCode(dictId);
        hash = hash * 31 + Objects.hashCode(label);
        hash = hash * 31 + Objects.hashCode(value);
        hash = hash * 31 + Objects.hashCode(status);
        hash = hash * 31 + Objects.hashCode(description);
        hash = hash * 31 + Objects.hashCode(sortNum);
        hash = hash * 31 + Objects.hashCode(themeColor);
        hash = hash * 31 + Objects.hashCode(themeType);
        return hash;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        DictItemSaveDto other = (DictItemSaveDto) o;
        if (!Objects.equals(dictId, other.dictId)) {
            return false;
        }
        if (!Objects.equals(label, other.label)) {
            return false;
        }
        if (!Objects.equals(value, other.value)) {
            return false;
        }
        if (!Objects.equals(status, other.status)) {
            return false;
        }
        if (!Objects.equals(description, other.description)) {
            return false;
        }
        if (!Objects.equals(sortNum, other.sortNum)) {
            return false;
        }
        if (!Objects.equals(themeColor, other.themeColor)) {
            return false;
        }
        if (!Objects.equals(themeType, other.themeType)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("DictItemSaveDto").append('(');
        builder.append("").append("dictId=").append(dictId);
        builder.append(", ").append("label=").append(label);
        builder.append(", ").append("value=").append(value);
        builder.append(", ").append("status=").append(status);
        builder.append(", ").append("description=").append(description);
        builder.append(", ").append("sortNum=").append(sortNum);
        builder.append(", ").append("themeColor=").append(themeColor);
        builder.append(", ").append("themeType=").append(themeType);
        builder.append(')');
        return builder.toString();
    }

    @JsonPOJOBuilder(
            withPrefix = ""
    )
    public static class Builder {
        private Long dictId;

        private String label;

        private String value;

        private CommonStatus status;

        private String description;

        private Integer sortNum;

        private String themeColor;

        private String themeType;

        public Builder dictId(long dictId) {
            this.dictId = Objects.requireNonNull(dictId, "The property \"dictId\" cannot be null");
            return this;
        }

        public Builder label(String label) {
            this.label = Objects.requireNonNull(label, "The property \"label\" cannot be null");
            return this;
        }

        public Builder value(String value) {
            this.value = Objects.requireNonNull(value, "The property \"value\" cannot be null");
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

        public Builder sortNum(Integer sortNum) {
            this.sortNum = sortNum;
            return this;
        }

        public Builder themeColor(String themeColor) {
            this.themeColor = themeColor;
            return this;
        }

        public Builder themeType(String themeType) {
            this.themeType = themeType;
            return this;
        }

        public DictItemSaveDto build() {
            DictItemSaveDto _input = new DictItemSaveDto();
            if (dictId == null) {
                throw Input.unknownNonNullProperty(DictItemSaveDto.class, "dictId");
            }
            _input.setDictId(dictId);
            if (label == null) {
                throw Input.unknownNonNullProperty(DictItemSaveDto.class, "label");
            }
            _input.setLabel(label);
            if (value == null) {
                throw Input.unknownNonNullProperty(DictItemSaveDto.class, "value");
            }
            _input.setValue(value);
            if (status == null) {
                throw Input.unknownNonNullProperty(DictItemSaveDto.class, "status");
            }
            _input.setStatus(status);
            _input.setDescription(description);
            _input.setSortNum(sortNum);
            _input.setThemeColor(themeColor);
            _input.setThemeType(themeType);
            return _input;
        }
    }
}
