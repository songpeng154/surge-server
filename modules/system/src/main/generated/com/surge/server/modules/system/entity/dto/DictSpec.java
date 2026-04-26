package com.surge.server.modules.system.entity.dto;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.modules.system.entity.Dict;
import com.surge.server.modules.system.entity.DictProps;
import com.surge.server.modules.system.entity.DictTable;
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
        file = "<system>/src/main/dto/Dict.dto"
)
@Description("字典类型表\n"
                + "对应数据库表: sys_dict\n")
public class DictSpec implements JSpecification<Dict, DictTable> {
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

    public DictSpec() {
    }

    @Description("字典名称\n")
    @Nullable
    public String getName() {
        return name;
    }

    public void setName(@Nullable String name) {
        this.name = name;
    }

    @Description("字典编码 (核心业务键)\n")
    @Nullable
    public String getCode() {
        return code;
    }

    public void setCode(@Nullable String code) {
        this.code = code;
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
    public Class<Dict> entityType() {
        return Dict.class;
    }

    @Override
    public void applyTo(SpecificationArgs<Dict, DictTable> args) {
        PredicateApplier __applier = args.getApplier();
        __applier.like(new ImmutableProp[] { DictProps.NAME.unwrap() }, this.getName(), true, false, false);
        __applier.like(new ImmutableProp[] { DictProps.CODE.unwrap() }, this.getCode(), true, false, false);
        __applier.eq(new ImmutableProp[] { DictProps.STATUS.unwrap() }, this.getStatus());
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
        DictSpec other = (DictSpec) o;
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
        builder.append("DictSpec").append('(');
        builder.append("").append("name=").append(name);
        builder.append(", ").append("code=").append(code);
        builder.append(", ").append("status=").append(status);
        builder.append(')');
        return builder.toString();
    }
}
