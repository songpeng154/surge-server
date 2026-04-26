package com.surge.server.modules.system.entity.dto;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.modules.system.entity.DictItem;
import com.surge.server.modules.system.entity.DictItemProps;
import com.surge.server.modules.system.entity.DictItemTable;
import jakarta.validation.constraints.NotNull;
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
        file = "<system>/src/main/dto/DictItem.dto"
)
public class DictItemSpec implements JSpecification<DictItem, DictItemTable> {
    /**
     * 字典 ID
     */
    @NotNull
    private Long dictId;

    /**
     * 字典项标签
     */
    private String label;

    /**
     * 状态
     * 数据库默认值: 'ENABLED'
     */
    private CommonStatus status;

    public DictItemSpec() {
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
    @Nullable
    public String getLabel() {
        return label;
    }

    public void setLabel(@Nullable String label) {
        this.label = label;
    }

    @Description("状态\n"
                    + "数据库默认值: 'ENABLED'\n")
    @Nullable
    public CommonStatus getStatus() {
        return status;
    }

    public void setStatus(@Nullable CommonStatus status) {
        this.status = status;
    }

    @Override
    public Class<DictItem> entityType() {
        return DictItem.class;
    }

    @Override
    public void applyTo(SpecificationArgs<DictItem, DictItemTable> args) {
        PredicateApplier __applier = args.getApplier();
        __applier.eq(new ImmutableProp[] { DictItemProps.DICT_ID.unwrap() }, this.getDictId());
        __applier.like(new ImmutableProp[] { DictItemProps.LABEL.unwrap() }, this.getLabel(), true, false, false);
        __applier.eq(new ImmutableProp[] { DictItemProps.STATUS.unwrap() }, this.getStatus());
    }

    @Override
    public int hashCode() {
        int hash = Long.hashCode(dictId);
        hash = hash * 31 + Objects.hashCode(label);
        hash = hash * 31 + Objects.hashCode(status);
        return hash;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        DictItemSpec other = (DictItemSpec) o;
        if (!Objects.equals(dictId, other.dictId)) {
            return false;
        }
        if (!Objects.equals(label, other.label)) {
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
        builder.append("DictItemSpec").append('(');
        builder.append("").append("dictId=").append(dictId);
        builder.append(", ").append("label=").append(label);
        builder.append(", ").append("status=").append(status);
        builder.append(')');
        return builder.toString();
    }
}
