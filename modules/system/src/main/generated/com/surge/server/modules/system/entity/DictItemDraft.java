package com.surge.server.modules.system.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.surge.server.common.enums.CommonStatus;
import com.surge.server.infra.orm.entity.BaseEntityDraft;
import jakarta.annotation.Nullable;
import java.io.Serializable;
import java.lang.CloneNotSupportedException;
import java.lang.Cloneable;
import java.lang.IllegalArgumentException;
import java.lang.IllegalStateException;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.lang.System;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Objects;
import org.babyfish.jimmer.CircularReferenceException;
import org.babyfish.jimmer.DraftConsumer;
import org.babyfish.jimmer.ImmutableObjects;
import org.babyfish.jimmer.UnloadedException;
import org.babyfish.jimmer.client.Description;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.jackson.ImmutableModuleRequiredException;
import org.babyfish.jimmer.lang.OldChain;
import org.babyfish.jimmer.meta.ImmutablePropCategory;
import org.babyfish.jimmer.meta.ImmutableType;
import org.babyfish.jimmer.meta.PropId;
import org.babyfish.jimmer.runtime.DraftContext;
import org.babyfish.jimmer.runtime.DraftSpi;
import org.babyfish.jimmer.runtime.ImmutableSpi;
import org.babyfish.jimmer.runtime.Internal;
import org.babyfish.jimmer.runtime.Visibility;
import org.babyfish.jimmer.sql.ManyToOne;
import org.jspecify.annotations.NonNull;

@GeneratedBy(
        type = DictItem.class
)
public interface DictItemDraft extends DictItem, BaseEntityDraft {
    DictItemDraft.Producer $ = Producer.INSTANCE;

    /**
     * 字典项 ID
     */
    @OldChain
    DictItemDraft setId(long id);

    @OldChain
    DictItemDraft setCreateBy(Long createBy);

    @OldChain
    DictItemDraft setCreateTime(LocalDateTime createTime);

    @OldChain
    DictItemDraft setUpdateBy(Long updateBy);

    @OldChain
    DictItemDraft setUpdateTime(LocalDateTime updateTime);

    /**
     * 字典 ID
     */
    @OldChain
    DictItemDraft setDictId(long dictId);

    /**
     * 字典项标签
     */
    @OldChain
    DictItemDraft setLabel(String label);

    /**
     * 字典项编码
     */
    @OldChain
    DictItemDraft setValue(String value);

    /**
     * 状态
     * 数据库默认值: 'ENABLED'
     */
    @OldChain
    DictItemDraft setStatus(CommonStatus status);

    /**
     * 描述
     */
    @OldChain
    DictItemDraft setDescription(String description);

    /**
     * 排序号
     */
    @OldChain
    DictItemDraft setSortNum(Integer sortNum);

    /**
     * 主题颜色
     */
    @OldChain
    DictItemDraft setThemeColor(String themeColor);

    /**
     * 主题类型
     */
    @OldChain
    DictItemDraft setThemeType(String themeType);

    DictDraft dict();

    DictDraft dict(boolean autoCreate);

    /**
     * 字典
     */
    @OldChain
    DictItemDraft setDict(Dict dict);

    @OldChain
    DictItemDraft applyDict(DraftConsumer<DictDraft> block);

    @OldChain
    DictItemDraft applyDict(Dict base, DraftConsumer<DictDraft> block);

    @GeneratedBy(
            type = DictItem.class
    )
    class Producer {
        static final Producer INSTANCE = new Producer();

        public static final int SLOT_ID = 4;

        public static final int SLOT_CREATE_BY = 0;

        public static final int SLOT_CREATE_TIME = 1;

        public static final int SLOT_UPDATE_BY = 2;

        public static final int SLOT_UPDATE_TIME = 3;

        public static final int SLOT_DICT_ID = 5;

        public static final int SLOT_LABEL = 6;

        public static final int SLOT_VALUE = 7;

        public static final int SLOT_STATUS = 8;

        public static final int SLOT_DESCRIPTION = 9;

        public static final int SLOT_SORT_NUM = 10;

        public static final int SLOT_THEME_COLOR = 11;

        public static final int SLOT_THEME_TYPE = 12;

        public static final int SLOT_DICT = 13;

        public static final ImmutableType TYPE = ImmutableType
            .newBuilder(
                "0.10.6",
                DictItem.class,
                Collections.singleton(BaseEntityDraft.Producer.TYPE),
                (ctx, base) -> new DraftImpl(ctx, (DictItem)base)
            )
            .redefine("createBy", SLOT_CREATE_BY)
            .redefine("createTime", SLOT_CREATE_TIME)
            .redefine("updateBy", SLOT_UPDATE_BY)
            .redefine("updateTime", SLOT_UPDATE_TIME)
            .id(SLOT_ID, "id", long.class)
            .add(SLOT_DICT_ID, "dictId", ImmutablePropCategory.SCALAR, long.class, false)
            .key(SLOT_LABEL, "label", String.class, false)
            .key(SLOT_VALUE, "value", String.class, false)
            .add(SLOT_STATUS, "status", ImmutablePropCategory.SCALAR, CommonStatus.class, false)
            .add(SLOT_DESCRIPTION, "description", ImmutablePropCategory.SCALAR, String.class, true)
            .add(SLOT_SORT_NUM, "sortNum", ImmutablePropCategory.SCALAR, Integer.class, true)
            .add(SLOT_THEME_COLOR, "themeColor", ImmutablePropCategory.SCALAR, String.class, true)
            .add(SLOT_THEME_TYPE, "themeType", ImmutablePropCategory.SCALAR, String.class, true)
            .keyReference(SLOT_DICT, "dict", ManyToOne.class, Dict.class, false)
            .build();

        private Producer() {
        }

        public DictItem produce(DraftConsumer<DictItemDraft> block) {
            return (DictItem)Internal.produce(TYPE, null, block);
        }

        public DictItem produce(DictItem base, DraftConsumer<DictItemDraft> block) {
            return (DictItem)Internal.produce(TYPE, base, block);
        }

        public DictItem produce(boolean resolveImmediately, DraftConsumer<DictItemDraft> block) {
            return (DictItem)Internal.produce(TYPE, null, resolveImmediately, block);
        }

        public DictItem produce(DictItem base, boolean resolveImmediately,
                DraftConsumer<DictItemDraft> block) {
            return (DictItem)Internal.produce(TYPE, base, resolveImmediately, block);
        }

        /**
         * Class, not interface, for free-marker
         */
        @GeneratedBy(
                type = DictItem.class
        )
        @JsonPropertyOrder({"dummyPropForJacksonError__", "createBy", "createTime", "updateBy", "updateTime", "id", "dictId", "label", "value", "status", "description", "sortNum", "themeColor", "themeType", "dict"})
        public abstract static class Implementor implements DictItem, ImmutableSpi {
            @Override
            public final Object __get(PropId prop) {
                int __propIndex = prop.asIndex();
                switch (__propIndex) {
                    case -1:
                    		return __get(prop.asName());
                    case SLOT_CREATE_BY:
                    		return createBy();
                    case SLOT_CREATE_TIME:
                    		return createTime();
                    case SLOT_UPDATE_BY:
                    		return updateBy();
                    case SLOT_UPDATE_TIME:
                    		return updateTime();
                    case SLOT_ID:
                    		return (Long)id();
                    case SLOT_DICT_ID:
                    		return (Long)dictId();
                    case SLOT_LABEL:
                    		return label();
                    case SLOT_VALUE:
                    		return value();
                    case SLOT_STATUS:
                    		return status();
                    case SLOT_DESCRIPTION:
                    		return description();
                    case SLOT_SORT_NUM:
                    		return sortNum();
                    case SLOT_THEME_COLOR:
                    		return themeColor();
                    case SLOT_THEME_TYPE:
                    		return themeType();
                    case SLOT_DICT:
                    		return dict();
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.DictItem\": \"" + prop + "\"");
                }
            }

            @Override
            public final Object __get(String prop) {
                switch (prop) {
                    case "createBy":
                    		return createBy();
                    case "createTime":
                    		return createTime();
                    case "updateBy":
                    		return updateBy();
                    case "updateTime":
                    		return updateTime();
                    case "id":
                    		return (Long)id();
                    case "dictId":
                    		return (Long)dictId();
                    case "label":
                    		return label();
                    case "value":
                    		return value();
                    case "status":
                    		return status();
                    case "description":
                    		return description();
                    case "sortNum":
                    		return sortNum();
                    case "themeColor":
                    		return themeColor();
                    case "themeType":
                    		return themeType();
                    case "dict":
                    		return dict();
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.DictItem\": \"" + prop + "\"");
                }
            }

            public final long getId() {
                return id();
            }

            @Nullable
            public final Long getCreateBy() {
                return createBy();
            }

            @Nullable
            public final LocalDateTime getCreateTime() {
                return createTime();
            }

            @Nullable
            public final Long getUpdateBy() {
                return updateBy();
            }

            @Nullable
            public final LocalDateTime getUpdateTime() {
                return updateTime();
            }

            public final long getDictId() {
                return dictId();
            }

            public final String getLabel() {
                return label();
            }

            public final String getValue() {
                return value();
            }

            public final CommonStatus getStatus() {
                return status();
            }

            @org.jetbrains.annotations.Nullable
            public final String getDescription() {
                return description();
            }

            @org.jetbrains.annotations.Nullable
            public final Integer getSortNum() {
                return sortNum();
            }

            @org.jetbrains.annotations.Nullable
            public final String getThemeColor() {
                return themeColor();
            }

            @org.jetbrains.annotations.Nullable
            public final String getThemeType() {
                return themeType();
            }

            public final Dict getDict() {
                return dict();
            }

            @Override
            public final ImmutableType __type() {
                return TYPE;
            }

            public final int getDummyPropForJacksonError__() {
                throw new ImmutableModuleRequiredException();
            }
        }

        @GeneratedBy(
                type = DictItem.class
        )
        private static class Impl extends Implementor implements Cloneable, Serializable {
            private Visibility __visibility;

            long __idValue;

            boolean __idLoaded = false;

            Long __createByValue;

            boolean __createByLoaded = false;

            LocalDateTime __createTimeValue;

            boolean __createTimeLoaded = false;

            Long __updateByValue;

            boolean __updateByLoaded = false;

            LocalDateTime __updateTimeValue;

            boolean __updateTimeLoaded = false;

            String __labelValue;

            String __valueValue;

            CommonStatus __statusValue;

            String __descriptionValue;

            boolean __descriptionLoaded = false;

            Integer __sortNumValue;

            boolean __sortNumLoaded = false;

            String __themeColorValue;

            boolean __themeColorLoaded = false;

            String __themeTypeValue;

            boolean __themeTypeLoaded = false;

            Dict __dictValue;

            Impl() {
                __visibility = Visibility.of(14);
                __visibility.show(SLOT_DICT_ID, false);
            }

            @Override
            @JsonIgnore
            @Description("字典项 ID")
            public long id() {
                if (!__idLoaded) {
                    throw new UnloadedException(DictItem.class, "id");
                }
                return __idValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public Long createBy() {
                if (!__createByLoaded) {
                    throw new UnloadedException(DictItem.class, "createBy");
                }
                return __createByValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public LocalDateTime createTime() {
                if (!__createTimeLoaded) {
                    throw new UnloadedException(DictItem.class, "createTime");
                }
                return __createTimeValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public Long updateBy() {
                if (!__updateByLoaded) {
                    throw new UnloadedException(DictItem.class, "updateBy");
                }
                return __updateByValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public LocalDateTime updateTime() {
                if (!__updateTimeLoaded) {
                    throw new UnloadedException(DictItem.class, "updateTime");
                }
                return __updateTimeValue;
            }

            @Override
            @JsonIgnore
            @Description("字典 ID")
            public long dictId() {
                Dict __target = dict();
                return __target.id();
            }

            @Override
            @JsonIgnore
            @Description("字典项标签")
            public String label() {
                if (__labelValue == null) {
                    throw new UnloadedException(DictItem.class, "label");
                }
                return __labelValue;
            }

            @Override
            @JsonIgnore
            @Description("字典项编码")
            public String value() {
                if (__valueValue == null) {
                    throw new UnloadedException(DictItem.class, "value");
                }
                return __valueValue;
            }

            @Override
            @JsonIgnore
            @Description("状态\n"
                            + "数据库默认值: 'ENABLED'")
            public CommonStatus status() {
                if (__statusValue == null) {
                    throw new UnloadedException(DictItem.class, "status");
                }
                return __statusValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            @Description("描述")
            public String description() {
                if (!__descriptionLoaded) {
                    throw new UnloadedException(DictItem.class, "description");
                }
                return __descriptionValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            @Description("排序号")
            public Integer sortNum() {
                if (!__sortNumLoaded) {
                    throw new UnloadedException(DictItem.class, "sortNum");
                }
                return __sortNumValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            @Description("主题颜色")
            public String themeColor() {
                if (!__themeColorLoaded) {
                    throw new UnloadedException(DictItem.class, "themeColor");
                }
                return __themeColorValue;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            @Description("主题类型")
            public String themeType() {
                if (!__themeTypeLoaded) {
                    throw new UnloadedException(DictItem.class, "themeType");
                }
                return __themeTypeValue;
            }

            @Override
            @JsonIgnore
            @Description("字典")
            public Dict dict() {
                if (__dictValue == null) {
                    throw new UnloadedException(DictItem.class, "dict");
                }
                return __dictValue;
            }

            @Override
            public Impl clone() {
                try {
                    Impl copy = (Impl) super.clone();
                    Visibility originalVisibility = this.__visibility;
                    if (originalVisibility != null) {
                        Visibility newVisibility = Visibility.of(14);
                        for (int propId = 0; propId < 14; propId++) {
                            newVisibility.show(propId, originalVisibility.visible(propId));
                        }
                        copy.__visibility = newVisibility;
                    } else {
                        copy.__visibility = null;
                    }
                    return copy;
                } catch(CloneNotSupportedException ex) {
                    throw new AssertionError(ex);
                }
            }

            @Override
            public boolean __isLoaded(PropId prop) {
                int __propIndex = prop.asIndex();
                switch (__propIndex) {
                    case -1:
                    		return __isLoaded(prop.asName());
                    case SLOT_CREATE_BY:
                    		return __createByLoaded;
                    case SLOT_CREATE_TIME:
                    		return __createTimeLoaded;
                    case SLOT_UPDATE_BY:
                    		return __updateByLoaded;
                    case SLOT_UPDATE_TIME:
                    		return __updateTimeLoaded;
                    case SLOT_ID:
                    		return __idLoaded;
                    case SLOT_DICT_ID:
                    		return __isLoaded(PropId.byIndex(SLOT_DICT)) && (dict() == null || 
                            	((ImmutableSpi)dict()).__isLoaded(PropId.byIndex(DictDraft.Producer.SLOT_ID)));
                    case SLOT_LABEL:
                    		return __labelValue != null;
                    case SLOT_VALUE:
                    		return __valueValue != null;
                    case SLOT_STATUS:
                    		return __statusValue != null;
                    case SLOT_DESCRIPTION:
                    		return __descriptionLoaded;
                    case SLOT_SORT_NUM:
                    		return __sortNumLoaded;
                    case SLOT_THEME_COLOR:
                    		return __themeColorLoaded;
                    case SLOT_THEME_TYPE:
                    		return __themeTypeLoaded;
                    case SLOT_DICT:
                    		return __dictValue != null;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.DictItem\": \"" + prop + "\"");
                }
            }

            @Override
            public boolean __isLoaded(String prop) {
                switch (prop) {
                    case "createBy":
                    		return __createByLoaded;
                    case "createTime":
                    		return __createTimeLoaded;
                    case "updateBy":
                    		return __updateByLoaded;
                    case "updateTime":
                    		return __updateTimeLoaded;
                    case "id":
                    		return __idLoaded;
                    case "dictId":
                    		return __isLoaded(PropId.byIndex(SLOT_DICT)) && (dict() == null || 
                            	((ImmutableSpi)dict()).__isLoaded(PropId.byIndex(DictDraft.Producer.SLOT_ID)));
                    case "label":
                    		return __labelValue != null;
                    case "value":
                    		return __valueValue != null;
                    case "status":
                    		return __statusValue != null;
                    case "description":
                    		return __descriptionLoaded;
                    case "sortNum":
                    		return __sortNumLoaded;
                    case "themeColor":
                    		return __themeColorLoaded;
                    case "themeType":
                    		return __themeTypeLoaded;
                    case "dict":
                    		return __dictValue != null;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.DictItem\": \"" + prop + "\"");
                }
            }

            @Override
            public boolean __isVisible(PropId prop) {
                if (__visibility == null) {
                    return true;
                }
                int __propIndex = prop.asIndex();
                switch (__propIndex) {
                    case -1:
                    		return __isVisible(prop.asName());
                    case SLOT_CREATE_BY:
                    		return __visibility.visible(SLOT_CREATE_BY);
                    case SLOT_CREATE_TIME:
                    		return __visibility.visible(SLOT_CREATE_TIME);
                    case SLOT_UPDATE_BY:
                    		return __visibility.visible(SLOT_UPDATE_BY);
                    case SLOT_UPDATE_TIME:
                    		return __visibility.visible(SLOT_UPDATE_TIME);
                    case SLOT_ID:
                    		return __visibility.visible(SLOT_ID);
                    case SLOT_DICT_ID:
                    		return __visibility.visible(SLOT_DICT_ID);
                    case SLOT_LABEL:
                    		return __visibility.visible(SLOT_LABEL);
                    case SLOT_VALUE:
                    		return __visibility.visible(SLOT_VALUE);
                    case SLOT_STATUS:
                    		return __visibility.visible(SLOT_STATUS);
                    case SLOT_DESCRIPTION:
                    		return __visibility.visible(SLOT_DESCRIPTION);
                    case SLOT_SORT_NUM:
                    		return __visibility.visible(SLOT_SORT_NUM);
                    case SLOT_THEME_COLOR:
                    		return __visibility.visible(SLOT_THEME_COLOR);
                    case SLOT_THEME_TYPE:
                    		return __visibility.visible(SLOT_THEME_TYPE);
                    case SLOT_DICT:
                    		return __visibility.visible(SLOT_DICT);
                    default: return true;
                }
            }

            @Override
            public boolean __isVisible(String prop) {
                if (__visibility == null) {
                    return true;
                }
                switch (prop) {
                    case "createBy":
                    		return __visibility.visible(SLOT_CREATE_BY);
                    case "createTime":
                    		return __visibility.visible(SLOT_CREATE_TIME);
                    case "updateBy":
                    		return __visibility.visible(SLOT_UPDATE_BY);
                    case "updateTime":
                    		return __visibility.visible(SLOT_UPDATE_TIME);
                    case "id":
                    		return __visibility.visible(SLOT_ID);
                    case "dictId":
                    		return __visibility.visible(SLOT_DICT_ID);
                    case "label":
                    		return __visibility.visible(SLOT_LABEL);
                    case "value":
                    		return __visibility.visible(SLOT_VALUE);
                    case "status":
                    		return __visibility.visible(SLOT_STATUS);
                    case "description":
                    		return __visibility.visible(SLOT_DESCRIPTION);
                    case "sortNum":
                    		return __visibility.visible(SLOT_SORT_NUM);
                    case "themeColor":
                    		return __visibility.visible(SLOT_THEME_COLOR);
                    case "themeType":
                    		return __visibility.visible(SLOT_THEME_TYPE);
                    case "dict":
                    		return __visibility.visible(SLOT_DICT);
                    default: return true;
                }
            }

            @Override
            public int hashCode() {
                int hash = __visibility != null ? __visibility.hashCode() : 0;
                if (__idLoaded) {
                    hash = 31 * hash + Long.hashCode(__idValue);
                    // If entity-id is loaded, return directly
                    return hash;
                }
                if (__createByLoaded && __createByValue != null) {
                    hash = 31 * hash + __createByValue.hashCode();
                }
                if (__createTimeLoaded && __createTimeValue != null) {
                    hash = 31 * hash + __createTimeValue.hashCode();
                }
                if (__updateByLoaded && __updateByValue != null) {
                    hash = 31 * hash + __updateByValue.hashCode();
                }
                if (__updateTimeLoaded && __updateTimeValue != null) {
                    hash = 31 * hash + __updateTimeValue.hashCode();
                }
                if (__labelValue != null) {
                    hash = 31 * hash + __labelValue.hashCode();
                }
                if (__valueValue != null) {
                    hash = 31 * hash + __valueValue.hashCode();
                }
                if (__statusValue != null) {
                    hash = 31 * hash + __statusValue.hashCode();
                }
                if (__descriptionLoaded && __descriptionValue != null) {
                    hash = 31 * hash + __descriptionValue.hashCode();
                }
                if (__sortNumLoaded && __sortNumValue != null) {
                    hash = 31 * hash + __sortNumValue.hashCode();
                }
                if (__themeColorLoaded && __themeColorValue != null) {
                    hash = 31 * hash + __themeColorValue.hashCode();
                }
                if (__themeTypeLoaded && __themeTypeValue != null) {
                    hash = 31 * hash + __themeTypeValue.hashCode();
                }
                if (__dictValue != null) {
                    hash = 31 * hash + __dictValue.hashCode();
                }
                return hash;
            }

            private int __shallowHashCode() {
                int hash = __visibility != null ? __visibility.hashCode() : 0;
                if (__idLoaded) {
                    hash = 31 * hash + Long.hashCode(__idValue);
                }
                if (__createByLoaded) {
                    hash = 31 * hash + System.identityHashCode(__createByValue);
                }
                if (__createTimeLoaded) {
                    hash = 31 * hash + System.identityHashCode(__createTimeValue);
                }
                if (__updateByLoaded) {
                    hash = 31 * hash + System.identityHashCode(__updateByValue);
                }
                if (__updateTimeLoaded) {
                    hash = 31 * hash + System.identityHashCode(__updateTimeValue);
                }
                if (__labelValue != null) {
                    hash = 31 * hash + System.identityHashCode(__labelValue);
                }
                if (__valueValue != null) {
                    hash = 31 * hash + System.identityHashCode(__valueValue);
                }
                if (__statusValue != null) {
                    hash = 31 * hash + System.identityHashCode(__statusValue);
                }
                if (__descriptionLoaded) {
                    hash = 31 * hash + System.identityHashCode(__descriptionValue);
                }
                if (__sortNumLoaded) {
                    hash = 31 * hash + System.identityHashCode(__sortNumValue);
                }
                if (__themeColorLoaded) {
                    hash = 31 * hash + System.identityHashCode(__themeColorValue);
                }
                if (__themeTypeLoaded) {
                    hash = 31 * hash + System.identityHashCode(__themeTypeValue);
                }
                if (__dictValue != null) {
                    hash = 31 * hash + System.identityHashCode(__dictValue);
                }
                return hash;
            }

            @Override
            public int __hashCode(boolean shallow) {
                return shallow ? __shallowHashCode() : hashCode();
            }

            @Override
            public boolean equals(Object obj) {
                if (obj == null || !(obj instanceof Implementor)) {
                    return false;
                }
                Implementor __other = (Implementor)obj;
                if (__isVisible(PropId.byIndex(SLOT_ID)) != __other.__isVisible(PropId.byIndex(SLOT_ID))) {
                    return false;
                }
                boolean __idLoaded = this.__idLoaded;
                if (__idLoaded != __other.__isLoaded(PropId.byIndex(SLOT_ID))) {
                    return false;
                }
                if (__idLoaded) {
                    // If entity-id is loaded, return directly
                    return __idValue == __other.id();
                }
                if (__isVisible(PropId.byIndex(SLOT_CREATE_BY)) != __other.__isVisible(PropId.byIndex(SLOT_CREATE_BY))) {
                    return false;
                }
                boolean __createByLoaded = this.__createByLoaded;
                if (__createByLoaded != __other.__isLoaded(PropId.byIndex(SLOT_CREATE_BY))) {
                    return false;
                }
                if (__createByLoaded && !Objects.equals(__createByValue, __other.createBy())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_CREATE_TIME)) != __other.__isVisible(PropId.byIndex(SLOT_CREATE_TIME))) {
                    return false;
                }
                boolean __createTimeLoaded = this.__createTimeLoaded;
                if (__createTimeLoaded != __other.__isLoaded(PropId.byIndex(SLOT_CREATE_TIME))) {
                    return false;
                }
                if (__createTimeLoaded && !Objects.equals(__createTimeValue, __other.createTime())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_UPDATE_BY)) != __other.__isVisible(PropId.byIndex(SLOT_UPDATE_BY))) {
                    return false;
                }
                boolean __updateByLoaded = this.__updateByLoaded;
                if (__updateByLoaded != __other.__isLoaded(PropId.byIndex(SLOT_UPDATE_BY))) {
                    return false;
                }
                if (__updateByLoaded && !Objects.equals(__updateByValue, __other.updateBy())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_UPDATE_TIME)) != __other.__isVisible(PropId.byIndex(SLOT_UPDATE_TIME))) {
                    return false;
                }
                boolean __updateTimeLoaded = this.__updateTimeLoaded;
                if (__updateTimeLoaded != __other.__isLoaded(PropId.byIndex(SLOT_UPDATE_TIME))) {
                    return false;
                }
                if (__updateTimeLoaded && !Objects.equals(__updateTimeValue, __other.updateTime())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_DICT_ID)) != __other.__isVisible(PropId.byIndex(SLOT_DICT_ID))) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_LABEL)) != __other.__isVisible(PropId.byIndex(SLOT_LABEL))) {
                    return false;
                }
                boolean __labelLoaded = __labelValue != null;
                if (__labelLoaded != __other.__isLoaded(PropId.byIndex(SLOT_LABEL))) {
                    return false;
                }
                if (__labelLoaded && !Objects.equals(__labelValue, __other.label())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_VALUE)) != __other.__isVisible(PropId.byIndex(SLOT_VALUE))) {
                    return false;
                }
                boolean __valueLoaded = __valueValue != null;
                if (__valueLoaded != __other.__isLoaded(PropId.byIndex(SLOT_VALUE))) {
                    return false;
                }
                if (__valueLoaded && !Objects.equals(__valueValue, __other.value())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_STATUS)) != __other.__isVisible(PropId.byIndex(SLOT_STATUS))) {
                    return false;
                }
                boolean __statusLoaded = __statusValue != null;
                if (__statusLoaded != __other.__isLoaded(PropId.byIndex(SLOT_STATUS))) {
                    return false;
                }
                if (__statusLoaded && !Objects.equals(__statusValue, __other.status())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_DESCRIPTION)) != __other.__isVisible(PropId.byIndex(SLOT_DESCRIPTION))) {
                    return false;
                }
                boolean __descriptionLoaded = this.__descriptionLoaded;
                if (__descriptionLoaded != __other.__isLoaded(PropId.byIndex(SLOT_DESCRIPTION))) {
                    return false;
                }
                if (__descriptionLoaded && !Objects.equals(__descriptionValue, __other.description())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_SORT_NUM)) != __other.__isVisible(PropId.byIndex(SLOT_SORT_NUM))) {
                    return false;
                }
                boolean __sortNumLoaded = this.__sortNumLoaded;
                if (__sortNumLoaded != __other.__isLoaded(PropId.byIndex(SLOT_SORT_NUM))) {
                    return false;
                }
                if (__sortNumLoaded && !Objects.equals(__sortNumValue, __other.sortNum())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_THEME_COLOR)) != __other.__isVisible(PropId.byIndex(SLOT_THEME_COLOR))) {
                    return false;
                }
                boolean __themeColorLoaded = this.__themeColorLoaded;
                if (__themeColorLoaded != __other.__isLoaded(PropId.byIndex(SLOT_THEME_COLOR))) {
                    return false;
                }
                if (__themeColorLoaded && !Objects.equals(__themeColorValue, __other.themeColor())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_THEME_TYPE)) != __other.__isVisible(PropId.byIndex(SLOT_THEME_TYPE))) {
                    return false;
                }
                boolean __themeTypeLoaded = this.__themeTypeLoaded;
                if (__themeTypeLoaded != __other.__isLoaded(PropId.byIndex(SLOT_THEME_TYPE))) {
                    return false;
                }
                if (__themeTypeLoaded && !Objects.equals(__themeTypeValue, __other.themeType())) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_DICT)) != __other.__isVisible(PropId.byIndex(SLOT_DICT))) {
                    return false;
                }
                boolean __dictLoaded = __dictValue != null;
                if (__dictLoaded != __other.__isLoaded(PropId.byIndex(SLOT_DICT))) {
                    return false;
                }
                if (__dictLoaded && !Objects.equals(__dictValue, __other.dict())) {
                    return false;
                }
                return true;
            }

            private boolean __shallowEquals(Object obj) {
                if (obj == null || !(obj instanceof Implementor)) {
                    return false;
                }
                Implementor __other = (Implementor)obj;
                if (__isVisible(PropId.byIndex(SLOT_ID)) != __other.__isVisible(PropId.byIndex(SLOT_ID))) {
                    return false;
                }
                boolean __idLoaded = this.__idLoaded;
                if (__idLoaded != __other.__isLoaded(PropId.byIndex(SLOT_ID))) {
                    return false;
                }
                if (__idLoaded && __idValue != __other.id()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_CREATE_BY)) != __other.__isVisible(PropId.byIndex(SLOT_CREATE_BY))) {
                    return false;
                }
                boolean __createByLoaded = this.__createByLoaded;
                if (__createByLoaded != __other.__isLoaded(PropId.byIndex(SLOT_CREATE_BY))) {
                    return false;
                }
                if (__createByLoaded && __createByValue != __other.createBy()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_CREATE_TIME)) != __other.__isVisible(PropId.byIndex(SLOT_CREATE_TIME))) {
                    return false;
                }
                boolean __createTimeLoaded = this.__createTimeLoaded;
                if (__createTimeLoaded != __other.__isLoaded(PropId.byIndex(SLOT_CREATE_TIME))) {
                    return false;
                }
                if (__createTimeLoaded && __createTimeValue != __other.createTime()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_UPDATE_BY)) != __other.__isVisible(PropId.byIndex(SLOT_UPDATE_BY))) {
                    return false;
                }
                boolean __updateByLoaded = this.__updateByLoaded;
                if (__updateByLoaded != __other.__isLoaded(PropId.byIndex(SLOT_UPDATE_BY))) {
                    return false;
                }
                if (__updateByLoaded && __updateByValue != __other.updateBy()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_UPDATE_TIME)) != __other.__isVisible(PropId.byIndex(SLOT_UPDATE_TIME))) {
                    return false;
                }
                boolean __updateTimeLoaded = this.__updateTimeLoaded;
                if (__updateTimeLoaded != __other.__isLoaded(PropId.byIndex(SLOT_UPDATE_TIME))) {
                    return false;
                }
                if (__updateTimeLoaded && __updateTimeValue != __other.updateTime()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_DICT_ID)) != __other.__isVisible(PropId.byIndex(SLOT_DICT_ID))) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_LABEL)) != __other.__isVisible(PropId.byIndex(SLOT_LABEL))) {
                    return false;
                }
                boolean __labelLoaded = __labelValue != null;
                if (__labelLoaded != __other.__isLoaded(PropId.byIndex(SLOT_LABEL))) {
                    return false;
                }
                if (__labelLoaded && __labelValue != __other.label()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_VALUE)) != __other.__isVisible(PropId.byIndex(SLOT_VALUE))) {
                    return false;
                }
                boolean __valueLoaded = __valueValue != null;
                if (__valueLoaded != __other.__isLoaded(PropId.byIndex(SLOT_VALUE))) {
                    return false;
                }
                if (__valueLoaded && __valueValue != __other.value()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_STATUS)) != __other.__isVisible(PropId.byIndex(SLOT_STATUS))) {
                    return false;
                }
                boolean __statusLoaded = __statusValue != null;
                if (__statusLoaded != __other.__isLoaded(PropId.byIndex(SLOT_STATUS))) {
                    return false;
                }
                if (__statusLoaded && __statusValue != __other.status()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_DESCRIPTION)) != __other.__isVisible(PropId.byIndex(SLOT_DESCRIPTION))) {
                    return false;
                }
                boolean __descriptionLoaded = this.__descriptionLoaded;
                if (__descriptionLoaded != __other.__isLoaded(PropId.byIndex(SLOT_DESCRIPTION))) {
                    return false;
                }
                if (__descriptionLoaded && __descriptionValue != __other.description()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_SORT_NUM)) != __other.__isVisible(PropId.byIndex(SLOT_SORT_NUM))) {
                    return false;
                }
                boolean __sortNumLoaded = this.__sortNumLoaded;
                if (__sortNumLoaded != __other.__isLoaded(PropId.byIndex(SLOT_SORT_NUM))) {
                    return false;
                }
                if (__sortNumLoaded && __sortNumValue != __other.sortNum()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_THEME_COLOR)) != __other.__isVisible(PropId.byIndex(SLOT_THEME_COLOR))) {
                    return false;
                }
                boolean __themeColorLoaded = this.__themeColorLoaded;
                if (__themeColorLoaded != __other.__isLoaded(PropId.byIndex(SLOT_THEME_COLOR))) {
                    return false;
                }
                if (__themeColorLoaded && __themeColorValue != __other.themeColor()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_THEME_TYPE)) != __other.__isVisible(PropId.byIndex(SLOT_THEME_TYPE))) {
                    return false;
                }
                boolean __themeTypeLoaded = this.__themeTypeLoaded;
                if (__themeTypeLoaded != __other.__isLoaded(PropId.byIndex(SLOT_THEME_TYPE))) {
                    return false;
                }
                if (__themeTypeLoaded && __themeTypeValue != __other.themeType()) {
                    return false;
                }
                if (__isVisible(PropId.byIndex(SLOT_DICT)) != __other.__isVisible(PropId.byIndex(SLOT_DICT))) {
                    return false;
                }
                boolean __dictLoaded = __dictValue != null;
                if (__dictLoaded != __other.__isLoaded(PropId.byIndex(SLOT_DICT))) {
                    return false;
                }
                if (__dictLoaded && __dictValue != __other.dict()) {
                    return false;
                }
                return true;
            }

            @Override
            public boolean __equals(Object obj, boolean shallow) {
                return shallow ? __shallowEquals(obj) : equals(obj);
            }

            @Override
            public String toString() {
                return ImmutableObjects.toString(this);
            }
        }

        @GeneratedBy(
                type = DictItem.class
        )
        private static class DraftImpl extends Implementor implements DraftSpi, DictItemDraft {
            private DraftContext __ctx;

            private Impl __base;

            private Impl __modified;

            private boolean __resolving;

            private DictItem __resolved;

            DraftImpl(DraftContext ctx, DictItem base) {
                __ctx = ctx;
                if (base != null) {
                    __base = (Impl)base;
                }
                else {
                    __modified = new Impl();
                }
            }

            @Override
            public boolean __isLoaded(PropId prop) {
                return (__modified!= null ? __modified : __base).__isLoaded(prop);
            }

            @Override
            public boolean __isLoaded(String prop) {
                return (__modified!= null ? __modified : __base).__isLoaded(prop);
            }

            @Override
            public boolean __isVisible(PropId prop) {
                return (__modified!= null ? __modified : __base).__isVisible(prop);
            }

            @Override
            public boolean __isVisible(String prop) {
                return (__modified!= null ? __modified : __base).__isVisible(prop);
            }

            @Override
            public int hashCode() {
                return (__modified!= null ? __modified : __base).hashCode();
            }

            @Override
            public int __hashCode(boolean shallow) {
                return (__modified!= null ? __modified : __base).__hashCode(shallow);
            }

            @Override
            public boolean equals(Object obj) {
                return (__modified!= null ? __modified : __base).equals(obj);
            }

            @Override
            public boolean __equals(Object obj, boolean shallow) {
                return (__modified!= null ? __modified : __base).__equals(obj, shallow);
            }

            @Override
            public String toString() {
                return ImmutableObjects.toString(this);
            }

            @Override
            @JsonIgnore
            public long id() {
                return (__modified!= null ? __modified : __base).id();
            }

            @Override
            public DictItemDraft setId(long id) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__idValue = id;
                __tmpModified.__idLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public Long createBy() {
                return (__modified!= null ? __modified : __base).createBy();
            }

            @Override
            public DictItemDraft setCreateBy(Long createBy) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__createByValue = createBy;
                __tmpModified.__createByLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public LocalDateTime createTime() {
                return (__modified!= null ? __modified : __base).createTime();
            }

            @Override
            public DictItemDraft setCreateTime(LocalDateTime createTime) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__createTimeValue = createTime;
                __tmpModified.__createTimeLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public Long updateBy() {
                return (__modified!= null ? __modified : __base).updateBy();
            }

            @Override
            public DictItemDraft setUpdateBy(Long updateBy) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__updateByValue = updateBy;
                __tmpModified.__updateByLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public LocalDateTime updateTime() {
                return (__modified!= null ? __modified : __base).updateTime();
            }

            @Override
            public DictItemDraft setUpdateTime(LocalDateTime updateTime) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__updateTimeValue = updateTime;
                __tmpModified.__updateTimeLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            public long dictId() {
                Dict __target = dict();
                return __target.id();
            }

            @Override
            public DictItemDraft setDictId(long dictId) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                setDict(ImmutableObjects.makeIdOnly(Dict.class, dictId));
                return this;
            }

            @Override
            @JsonIgnore
            public String label() {
                return (__modified!= null ? __modified : __base).label();
            }

            @Override
            public DictItemDraft setLabel(String label) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                if (label == null) {
                    throw new IllegalArgumentException(
                        "'label' cannot be null, please specify non-null value or use nullable annotation to decorate this property"
                    );
                }
                Impl __tmpModified = __modified();
                __tmpModified.__labelValue = label;
                return this;
            }

            @Override
            @JsonIgnore
            public String value() {
                return (__modified!= null ? __modified : __base).value();
            }

            @Override
            public DictItemDraft setValue(String value) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                if (value == null) {
                    throw new IllegalArgumentException(
                        "'value' cannot be null, please specify non-null value or use nullable annotation to decorate this property"
                    );
                }
                Impl __tmpModified = __modified();
                __tmpModified.__valueValue = value;
                return this;
            }

            @Override
            @JsonIgnore
            public CommonStatus status() {
                return (__modified!= null ? __modified : __base).status();
            }

            @Override
            public DictItemDraft setStatus(CommonStatus status) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                if (status == null) {
                    throw new IllegalArgumentException(
                        "'status' cannot be null, please specify non-null value or use nullable annotation to decorate this property"
                    );
                }
                Impl __tmpModified = __modified();
                __tmpModified.__statusValue = status;
                return this;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public String description() {
                return (__modified!= null ? __modified : __base).description();
            }

            @Override
            public DictItemDraft setDescription(String description) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__descriptionValue = description;
                __tmpModified.__descriptionLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public Integer sortNum() {
                return (__modified!= null ? __modified : __base).sortNum();
            }

            @Override
            public DictItemDraft setSortNum(Integer sortNum) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__sortNumValue = sortNum;
                __tmpModified.__sortNumLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public String themeColor() {
                return (__modified!= null ? __modified : __base).themeColor();
            }

            @Override
            public DictItemDraft setThemeColor(String themeColor) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__themeColorValue = themeColor;
                __tmpModified.__themeColorLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            @org.jspecify.annotations.Nullable
            public String themeType() {
                return (__modified!= null ? __modified : __base).themeType();
            }

            @Override
            public DictItemDraft setThemeType(String themeType) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Impl __tmpModified = __modified();
                __tmpModified.__themeTypeValue = themeType;
                __tmpModified.__themeTypeLoaded = true;
                return this;
            }

            @Override
            @JsonIgnore
            public DictDraft dict() {
                return __ctx.toDraftObject((__modified!= null ? __modified : __base).dict());
            }

            @Override
            public DictDraft dict(boolean autoCreate) {
                if (autoCreate && (!__isLoaded(PropId.byIndex(SLOT_DICT)))) {
                    setDict(DictDraft.$.produce(null, null));
                }
                return __ctx.toDraftObject((__modified!= null ? __modified : __base).dict());
            }

            @Override
            public DictItemDraft setDict(Dict dict) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                if (dict == null) {
                    throw new IllegalArgumentException(
                        "'dict' cannot be null, please specify non-null value or use nullable annotation to decorate this property"
                    );
                }
                Impl __tmpModified = __modified();
                __tmpModified.__dictValue = dict;
                return this;
            }

            @Override
            public DictItemDraft applyDict(DraftConsumer<DictDraft> block) {
                applyDict(null, block);
                return this;
            }

            @Override
            public DictItemDraft applyDict(Dict base, DraftConsumer<DictDraft> block) {
                setDict(DictDraft.$.produce(base, block));
                return this;
            }

            @SuppressWarnings("all")
            @Override
            public void __set(PropId prop, Object value) {
                int __propIndex = prop.asIndex();
                switch (__propIndex) {
                    case -1:
                    		__set(prop.asName(), value);
                    return;
                    case SLOT_CREATE_BY:
                    		setCreateBy((Long)value);break;
                    case SLOT_CREATE_TIME:
                    		setCreateTime((LocalDateTime)value);break;
                    case SLOT_UPDATE_BY:
                    		setUpdateBy((Long)value);break;
                    case SLOT_UPDATE_TIME:
                    		setUpdateTime((LocalDateTime)value);break;
                    case SLOT_ID:
                    		if (value == null) throw new IllegalArgumentException("'id' cannot be null, if you want to set null, please use any annotation whose simple name is \"Nullable\" to decorate the property");
                            setId((Long)value);
                            break;
                    case SLOT_DICT_ID:
                    		if (value == null) throw new IllegalArgumentException("'dictId' cannot be null, if you want to set null, please use any annotation whose simple name is \"Nullable\" to decorate the property");
                            setDictId((Long)value);
                            break;
                    case SLOT_LABEL:
                    		setLabel((String)value);break;
                    case SLOT_VALUE:
                    		setValue((String)value);break;
                    case SLOT_STATUS:
                    		setStatus((CommonStatus)value);break;
                    case SLOT_DESCRIPTION:
                    		setDescription((String)value);break;
                    case SLOT_SORT_NUM:
                    		setSortNum((Integer)value);break;
                    case SLOT_THEME_COLOR:
                    		setThemeColor((String)value);break;
                    case SLOT_THEME_TYPE:
                    		setThemeType((String)value);break;
                    case SLOT_DICT:
                    		setDict((Dict)value);break;
                    default: throw new IllegalArgumentException("Illegal property id for \"com.surge.server.modules.system.entity.DictItem\": \"" + prop + "\"");
                }
            }

            @SuppressWarnings("all")
            @Override
            public void __set(String prop, Object value) {
                switch (prop) {
                    case "createBy":
                    		setCreateBy((Long)value);break;
                    case "createTime":
                    		setCreateTime((LocalDateTime)value);break;
                    case "updateBy":
                    		setUpdateBy((Long)value);break;
                    case "updateTime":
                    		setUpdateTime((LocalDateTime)value);break;
                    case "id":
                    		if (value == null) throw new IllegalArgumentException("'id' cannot be null, if you want to set null, please use any annotation whose simple name is \"Nullable\" to decorate the property");
                            setId((Long)value);
                            break;
                    case "dictId":
                    		if (value == null) throw new IllegalArgumentException("'dictId' cannot be null, if you want to set null, please use any annotation whose simple name is \"Nullable\" to decorate the property");
                            setDictId((Long)value);
                            break;
                    case "label":
                    		setLabel((String)value);break;
                    case "value":
                    		setValue((String)value);break;
                    case "status":
                    		setStatus((CommonStatus)value);break;
                    case "description":
                    		setDescription((String)value);break;
                    case "sortNum":
                    		setSortNum((Integer)value);break;
                    case "themeColor":
                    		setThemeColor((String)value);break;
                    case "themeType":
                    		setThemeType((String)value);break;
                    case "dict":
                    		setDict((Dict)value);break;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.DictItem\": \"" + prop + "\"");
                }
            }

            @Override
            public void __show(PropId prop, boolean visible) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Visibility __visibility = (__modified!= null ? __modified : __base).__visibility;
                if (__visibility == null) {
                    if (visible) {
                        return;
                    }
                    __modified().__visibility = __visibility = Visibility.of(14);
                }
                int __propIndex = prop.asIndex();
                switch (__propIndex) {
                    case -1:
                    		__show(prop.asName(), visible);
                    return;
                    case SLOT_CREATE_BY:
                    		__visibility.show(SLOT_CREATE_BY, visible);break;
                    case SLOT_CREATE_TIME:
                    		__visibility.show(SLOT_CREATE_TIME, visible);break;
                    case SLOT_UPDATE_BY:
                    		__visibility.show(SLOT_UPDATE_BY, visible);break;
                    case SLOT_UPDATE_TIME:
                    		__visibility.show(SLOT_UPDATE_TIME, visible);break;
                    case SLOT_ID:
                    		__visibility.show(SLOT_ID, visible);break;
                    case SLOT_DICT_ID:
                    		__visibility.show(SLOT_DICT_ID, visible);break;
                    case SLOT_LABEL:
                    		__visibility.show(SLOT_LABEL, visible);break;
                    case SLOT_VALUE:
                    		__visibility.show(SLOT_VALUE, visible);break;
                    case SLOT_STATUS:
                    		__visibility.show(SLOT_STATUS, visible);break;
                    case SLOT_DESCRIPTION:
                    		__visibility.show(SLOT_DESCRIPTION, visible);break;
                    case SLOT_SORT_NUM:
                    		__visibility.show(SLOT_SORT_NUM, visible);break;
                    case SLOT_THEME_COLOR:
                    		__visibility.show(SLOT_THEME_COLOR, visible);break;
                    case SLOT_THEME_TYPE:
                    		__visibility.show(SLOT_THEME_TYPE, visible);break;
                    case SLOT_DICT:
                    		__visibility.show(SLOT_DICT, visible);break;
                    default: throw new IllegalArgumentException(
                                "Illegal property id for \"com.surge.server.modules.system.entity.DictItem\": \"" + 
                                prop + 
                                "\",it does not exists"
                            );
                }
            }

            @Override
            public void __show(String prop, boolean visible) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                Visibility __visibility = (__modified!= null ? __modified : __base).__visibility;
                if (__visibility == null) {
                    if (visible) {
                        return;
                    }
                    __modified().__visibility = __visibility = Visibility.of(14);
                }
                switch (prop) {
                    case "createBy":
                    		__visibility.show(SLOT_CREATE_BY, visible);break;
                    case "createTime":
                    		__visibility.show(SLOT_CREATE_TIME, visible);break;
                    case "updateBy":
                    		__visibility.show(SLOT_UPDATE_BY, visible);break;
                    case "updateTime":
                    		__visibility.show(SLOT_UPDATE_TIME, visible);break;
                    case "id":
                    		__visibility.show(SLOT_ID, visible);break;
                    case "dictId":
                    		__visibility.show(SLOT_DICT_ID, visible);break;
                    case "label":
                    		__visibility.show(SLOT_LABEL, visible);break;
                    case "value":
                    		__visibility.show(SLOT_VALUE, visible);break;
                    case "status":
                    		__visibility.show(SLOT_STATUS, visible);break;
                    case "description":
                    		__visibility.show(SLOT_DESCRIPTION, visible);break;
                    case "sortNum":
                    		__visibility.show(SLOT_SORT_NUM, visible);break;
                    case "themeColor":
                    		__visibility.show(SLOT_THEME_COLOR, visible);break;
                    case "themeType":
                    		__visibility.show(SLOT_THEME_TYPE, visible);break;
                    case "dict":
                    		__visibility.show(SLOT_DICT, visible);break;
                    default: throw new IllegalArgumentException(
                                "Illegal property name for \"com.surge.server.modules.system.entity.DictItem\": \"" + 
                                prop + 
                                "\",it does not exists"
                            );
                }
            }

            @Override
            public void __unload(PropId prop) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                int __propIndex = prop.asIndex();
                switch (__propIndex) {
                    case -1:
                    		__unload(prop.asName());
                    return;
                    case SLOT_CREATE_BY:
                    		__modified().__createByValue = null;
                    __modified().__createByLoaded = false;break;
                    case SLOT_CREATE_TIME:
                    		__modified().__createTimeValue = null;
                    __modified().__createTimeLoaded = false;break;
                    case SLOT_UPDATE_BY:
                    		__modified().__updateByValue = null;
                    __modified().__updateByLoaded = false;break;
                    case SLOT_UPDATE_TIME:
                    		__modified().__updateTimeValue = null;
                    __modified().__updateTimeLoaded = false;break;
                    case SLOT_ID:
                    		__modified().__idValue = 0;
                    __modified().__idLoaded = false;break;
                    case SLOT_DICT_ID:
                    		__unload(PropId.byIndex(SLOT_DICT));break;
                    case SLOT_LABEL:
                    		__modified().__labelValue = null;break;
                    case SLOT_VALUE:
                    		__modified().__valueValue = null;break;
                    case SLOT_STATUS:
                    		__modified().__statusValue = null;break;
                    case SLOT_DESCRIPTION:
                    		__modified().__descriptionValue = null;
                    __modified().__descriptionLoaded = false;break;
                    case SLOT_SORT_NUM:
                    		__modified().__sortNumValue = null;
                    __modified().__sortNumLoaded = false;break;
                    case SLOT_THEME_COLOR:
                    		__modified().__themeColorValue = null;
                    __modified().__themeColorLoaded = false;break;
                    case SLOT_THEME_TYPE:
                    		__modified().__themeTypeValue = null;
                    __modified().__themeTypeLoaded = false;break;
                    case SLOT_DICT:
                    		__modified().__dictValue = null;break;
                    default: throw new IllegalArgumentException("Illegal property id for \"com.surge.server.modules.system.entity.DictItem\": \"" + prop + "\", it does not exist or its loaded state is not controllable");
                }
            }

            @Override
            public void __unload(String prop) {
                if (__resolved != null) {
                    throw new IllegalStateException("The current draft has been resolved so it cannot be modified");
                }
                switch (prop) {
                    case "createBy":
                    		__modified().__createByValue = null;
                    __modified().__createByLoaded = false;break;
                    case "createTime":
                    		__modified().__createTimeValue = null;
                    __modified().__createTimeLoaded = false;break;
                    case "updateBy":
                    		__modified().__updateByValue = null;
                    __modified().__updateByLoaded = false;break;
                    case "updateTime":
                    		__modified().__updateTimeValue = null;
                    __modified().__updateTimeLoaded = false;break;
                    case "id":
                    		__modified().__idValue = 0;
                    __modified().__idLoaded = false;break;
                    case "dictId":
                    		__unload(PropId.byIndex(SLOT_DICT));break;
                    case "label":
                    		__modified().__labelValue = null;break;
                    case "value":
                    		__modified().__valueValue = null;break;
                    case "status":
                    		__modified().__statusValue = null;break;
                    case "description":
                    		__modified().__descriptionValue = null;
                    __modified().__descriptionLoaded = false;break;
                    case "sortNum":
                    		__modified().__sortNumValue = null;
                    __modified().__sortNumLoaded = false;break;
                    case "themeColor":
                    		__modified().__themeColorValue = null;
                    __modified().__themeColorLoaded = false;break;
                    case "themeType":
                    		__modified().__themeTypeValue = null;
                    __modified().__themeTypeLoaded = false;break;
                    case "dict":
                    		__modified().__dictValue = null;break;
                    default: throw new IllegalArgumentException("Illegal property name for \"com.surge.server.modules.system.entity.DictItem\": \"" + prop + "\", it does not exist or its loaded state is not controllable");
                }
            }

            @Override
            public DraftContext __draftContext() {
                return __ctx;
            }

            @Override
            public Object __resolve() {
                if (__resolved != null) {
                    return __resolved;
                }
                if (__resolving) {
                    throw new CircularReferenceException();
                }
                __resolving = true;
                try {
                    Implementor base = __base;
                    Impl __tmpModified = __modified;
                    if (__tmpModified == null) {
                        if (base.__isLoaded(PropId.byIndex(SLOT_DICT))) {
                            Dict oldValue = base.dict();
                            Dict newValue = __ctx.resolveObject(oldValue);
                            if (oldValue != newValue) {
                                setDict(newValue);
                            }
                        }
                        __tmpModified = __modified;
                    }
                    else {
                        __tmpModified.__dictValue = __ctx.resolveObject(__tmpModified.__dictValue);
                    }
                    if (__base != null && __tmpModified == null) {
                        this.__resolved = base;
                        return base;
                    }
                    this.__resolved = __tmpModified;
                    return __tmpModified;
                }
                finally {
                    __resolving = false;
                }
            }

            @Override
            public boolean __isResolved() {
                return __resolved != null;
            }

            Impl __modified() {
                Impl __tmpModified = __modified;
                if (__tmpModified == null) {
                    __tmpModified = __base.clone();
                    __modified = __tmpModified;
                }
                return __tmpModified;
            }
        }
    }

    @GeneratedBy(
            type = DictItem.class
    )
    class Builder {
        private final Producer.DraftImpl __draft;

        public Builder() {
            this(null);
        }

        public Builder(@org.jspecify.annotations.Nullable DictItem base) {
            __draft = new Producer.DraftImpl(null, base);
            __draft.__show(PropId.byIndex(Producer.SLOT_DICT_ID), false);
            __draft.__show(PropId.byIndex(Producer.SLOT_DICT), false);
        }

        public Builder id(@NonNull Long id) {
            if (id != null) {
                __draft.setId(id);
            }
            return this;
        }

        public Builder createBy(@org.jspecify.annotations.Nullable Long createBy) {
            __draft.setCreateBy(createBy);
            return this;
        }

        public Builder createTime(@org.jspecify.annotations.Nullable LocalDateTime createTime) {
            __draft.setCreateTime(createTime);
            return this;
        }

        public Builder updateBy(@org.jspecify.annotations.Nullable Long updateBy) {
            __draft.setUpdateBy(updateBy);
            return this;
        }

        public Builder updateTime(@org.jspecify.annotations.Nullable LocalDateTime updateTime) {
            __draft.setUpdateTime(updateTime);
            return this;
        }

        public Builder dictId(@NonNull Long dictId) {
            if (dictId != null) {
                __draft.setDictId(dictId);
                __draft.__show(PropId.byIndex(Producer.SLOT_DICT_ID), true);
            }
            return this;
        }

        public Builder label(@NonNull String label) {
            if (label != null) {
                __draft.setLabel(label);
            }
            return this;
        }

        public Builder value(@NonNull String value) {
            if (value != null) {
                __draft.setValue(value);
            }
            return this;
        }

        public Builder status(@NonNull CommonStatus status) {
            if (status != null) {
                __draft.setStatus(status);
            }
            return this;
        }

        public Builder description(@org.jspecify.annotations.Nullable String description) {
            __draft.setDescription(description);
            return this;
        }

        public Builder sortNum(@org.jspecify.annotations.Nullable Integer sortNum) {
            __draft.setSortNum(sortNum);
            return this;
        }

        public Builder themeColor(@org.jspecify.annotations.Nullable String themeColor) {
            __draft.setThemeColor(themeColor);
            return this;
        }

        public Builder themeType(@org.jspecify.annotations.Nullable String themeType) {
            __draft.setThemeType(themeType);
            return this;
        }

        public Builder dict(@NonNull Dict dict) {
            if (dict != null) {
                __draft.setDict(dict);
                __draft.__show(PropId.byIndex(Producer.SLOT_DICT), true);
            }
            return this;
        }

        public DictItem build() {
            return (DictItem)__draft.__modified();
        }
    }
}
