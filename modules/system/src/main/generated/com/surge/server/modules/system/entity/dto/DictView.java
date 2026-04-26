package com.surge.server.modules.system.entity.dto;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.modules.system.entity.Dict;
import com.surge.server.modules.system.entity.DictDraft;
import com.surge.server.modules.system.entity.DictFetcher;
import com.surge.server.modules.system.entity.DictItem;
import com.surge.server.modules.system.entity.DictItemDraft;
import com.surge.server.modules.system.entity.DictItemFetcher;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.babyfish.jimmer.View;
import org.babyfish.jimmer.client.Description;
import org.babyfish.jimmer.impl.util.DtoPropAccessor;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.meta.PropId;
import org.babyfish.jimmer.runtime.ImmutableSpi;
import org.babyfish.jimmer.sql.fetcher.DtoMetadata;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@GeneratedBy(
        file = "<system>/src/main/dto/Dict.dto"
)
@Description("字典类型表\n"
                + "对应数据库表: sys_dict\n")
public class DictView implements View<Dict> {
    public static final DtoMetadata<Dict, DictView> METADATA = 
        new DtoMetadata<Dict, DictView>(
            DictFetcher.$
                .createBy()
                .createTime()
                .updateBy()
                .updateTime()
                .name()
                .code()
                .status()
                .description()
                .dictItems(TargetOf_dictItems.METADATA.getFetcher()),
            DictView::new
    );

    private static final DtoPropAccessor DICT_ITEMS_ACCESSOR = new DtoPropAccessor(
        true,
        new int[] { DictDraft.Producer.SLOT_DICT_ITEMS },
        DtoPropAccessor.<DictItem, TargetOf_dictItems>objectListGetter(TargetOf_dictItems::new),
        DtoPropAccessor.objectListSetter(TargetOf_dictItems::toEntity)
    );

    /**
     * 字典 ID
     */
    private Long id;

    private Long createBy;

    private LocalDateTime createTime;

    private Long updateBy;

    private LocalDateTime updateTime;

    /**
     * 字典名称
     */
    private String name;

    /**
     * 字典编码 (核心业务键)
     */
    private String code;

    /**
     * 状态
     * 数据库默认值: 'ENABLED'
     */
    private CommonStatus status;

    /**
     * 描述
     */
    private String description;

    /**
     * 字典项列表
     */
    private List<TargetOf_dictItems> dictItems;

    public DictView() {
    }

    public DictView(@NonNull Dict base) {
        this.id = base.id();
        this.createBy = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictDraft.Producer.SLOT_CREATE_BY)) ? base.createBy() : null;
        this.createTime = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictDraft.Producer.SLOT_CREATE_TIME)) ? base.createTime() : null;
        this.updateBy = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictDraft.Producer.SLOT_UPDATE_BY)) ? base.updateBy() : null;
        this.updateTime = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictDraft.Producer.SLOT_UPDATE_TIME)) ? base.updateTime() : null;
        this.name = base.name();
        this.code = base.code();
        this.status = base.status();
        this.description = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictDraft.Producer.SLOT_DESCRIPTION)) ? base.description() : null;
        this.dictItems = DICT_ITEMS_ACCESSOR.get(base);
    }

    @Description("字典 ID\n")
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

    @Description("字典名称\n")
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

    @Description("字典编码 (核心业务键)\n")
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

    @Description("状态\n"
                    + "数据库默认值: 'ENABLED'\n")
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

    @Description("字典项列表\n")
    @NonNull
    public List<TargetOf_dictItems> getDictItems() {
        if (dictItems == null) {
            throw new IllegalStateException("The property \"dictItems\" is not specified");
        }
        return dictItems;
    }

    public void setDictItems(@NonNull List<TargetOf_dictItems> dictItems) {
        this.dictItems = dictItems;
    }

    @Override
    public Dict toEntity() {
        return DictDraft.$.produce(__draft -> {
            __draft.setId(this.id);
            __draft.setCreateBy(this.createBy);
            __draft.setCreateTime(this.createTime);
            __draft.setUpdateBy(this.updateBy);
            __draft.setUpdateTime(this.updateTime);
            __draft.setName(this.name);
            __draft.setCode(this.code);
            __draft.setStatus(this.status);
            __draft.setDescription(this.description);
            DICT_ITEMS_ACCESSOR.set(__draft, this.dictItems != null ? this.dictItems : Collections.emptyList());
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
        hash = hash * 31 + Objects.hashCode(dictItems);
        return hash;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        DictView other = (DictView) o;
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
        if (!Objects.equals(dictItems, other.dictItems)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("DictView").append('(');
        builder.append("").append("id=").append(id);
        builder.append(", ").append("createBy=").append(createBy);
        builder.append(", ").append("createTime=").append(createTime);
        builder.append(", ").append("updateBy=").append(updateBy);
        builder.append(", ").append("updateTime=").append(updateTime);
        builder.append(", ").append("name=").append(name);
        builder.append(", ").append("code=").append(code);
        builder.append(", ").append("status=").append(status);
        builder.append(", ").append("description=").append(description);
        builder.append(", ").append("dictItems=").append(dictItems);
        builder.append(')');
        return builder.toString();
    }

    @GeneratedBy
    public static class TargetOf_dictItems implements View<DictItem> {
        public static final DtoMetadata<DictItem, TargetOf_dictItems> METADATA = 
            new DtoMetadata<DictItem, TargetOf_dictItems>(
                DictItemFetcher.$
                    .createBy()
                    .createTime()
                    .updateBy()
                    .updateTime()
                    .label()
                    .value()
                    .status()
                    .description()
                    .sortNum()
                    .themeColor()
                    .themeType(),
                TargetOf_dictItems::new
        );

        /**
         * 字典项 ID
         */
        private Long id;

        private Long createBy;

        private LocalDateTime createTime;

        private Long updateBy;

        private LocalDateTime updateTime;

        /**
         * 字典项标签
         */
        private String label;

        /**
         * 字典项编码
         */
        private String value;

        /**
         * 状态
         * 数据库默认值: 'ENABLED'
         */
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

        public TargetOf_dictItems() {
        }

        public TargetOf_dictItems(@NonNull DictItem base) {
            this.id = base.id();
            this.createBy = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictItemDraft.Producer.SLOT_CREATE_BY)) ? base.createBy() : null;
            this.createTime = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictItemDraft.Producer.SLOT_CREATE_TIME)) ? base.createTime() : null;
            this.updateBy = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictItemDraft.Producer.SLOT_UPDATE_BY)) ? base.updateBy() : null;
            this.updateTime = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictItemDraft.Producer.SLOT_UPDATE_TIME)) ? base.updateTime() : null;
            this.label = base.label();
            this.value = base.value();
            this.status = base.status();
            this.description = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictItemDraft.Producer.SLOT_DESCRIPTION)) ? base.description() : null;
            this.sortNum = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictItemDraft.Producer.SLOT_SORT_NUM)) ? base.sortNum() : null;
            this.themeColor = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictItemDraft.Producer.SLOT_THEME_COLOR)) ? base.themeColor() : null;
            this.themeType = ((ImmutableSpi)base).__isLoaded(PropId.byIndex(DictItemDraft.Producer.SLOT_THEME_TYPE)) ? base.themeType() : null;
        }

        @Description("字典项 ID\n")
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

        @Description("字典项标签\n")
        @NonNull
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
            return DictItemDraft.$.produce(__draft -> {
                __draft.setId(this.id);
                __draft.setCreateBy(this.createBy);
                __draft.setCreateTime(this.createTime);
                __draft.setUpdateBy(this.updateBy);
                __draft.setUpdateTime(this.updateTime);
                __draft.setLabel(this.label);
                __draft.setValue(this.value);
                __draft.setStatus(this.status);
                __draft.setDescription(this.description);
                __draft.setSortNum(this.sortNum);
                __draft.setThemeColor(this.themeColor);
                __draft.setThemeType(this.themeType);
            });
        }

        @Override
        public int hashCode() {
            int hash = Long.hashCode(id);
            hash = hash * 31 + Objects.hashCode(createBy);
            hash = hash * 31 + Objects.hashCode(createTime);
            hash = hash * 31 + Objects.hashCode(updateBy);
            hash = hash * 31 + Objects.hashCode(updateTime);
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
            TargetOf_dictItems other = (TargetOf_dictItems) o;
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
            builder.append("DictView.TargetOf_dictItems").append('(');
            builder.append("").append("id=").append(id);
            builder.append(", ").append("createBy=").append(createBy);
            builder.append(", ").append("createTime=").append(createTime);
            builder.append(", ").append("updateBy=").append(updateBy);
            builder.append(", ").append("updateTime=").append(updateTime);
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
    }
}
