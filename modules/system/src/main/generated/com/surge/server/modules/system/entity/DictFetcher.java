package com.surge.server.modules.system.entity;

import java.lang.Override;
import java.util.function.Consumer;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.lang.NewChain;
import org.babyfish.jimmer.meta.ImmutableProp;
import org.babyfish.jimmer.sql.ast.table.Table;
import org.babyfish.jimmer.sql.fetcher.Fetcher;
import org.babyfish.jimmer.sql.fetcher.FieldConfig;
import org.babyfish.jimmer.sql.fetcher.IdOnlyFetchType;
import org.babyfish.jimmer.sql.fetcher.ListFieldConfig;
import org.babyfish.jimmer.sql.fetcher.impl.FetcherImpl;
import org.babyfish.jimmer.sql.fetcher.spi.AbstractTypedFetcher;

@GeneratedBy(
        type = Dict.class
)
public class DictFetcher extends AbstractTypedFetcher<Dict, DictFetcher> {
    public static final DictFetcher $ = new DictFetcher(null);

    private DictFetcher(FetcherImpl<Dict> base) {
        super(Dict.class, base);
    }

    private DictFetcher(DictFetcher prev, ImmutableProp prop, boolean negative,
            IdOnlyFetchType idOnlyFetchType) {
        super(prev, prop, negative, idOnlyFetchType);
    }

    private DictFetcher(DictFetcher prev, ImmutableProp prop,
            FieldConfig<?, ? extends Table<?>> fieldConfig) {
        super(prev, prop, fieldConfig);
    }

    public static DictFetcher $from(Fetcher<Dict> base) {
        return base instanceof DictFetcher ? 
        	(DictFetcher)base : 
        	new DictFetcher((FetcherImpl<Dict>)base);
    }

    @NewChain
    public DictFetcher createBy() {
        return add("createBy");
    }

    @NewChain
    public DictFetcher createBy(boolean enabled) {
        return enabled ? add("createBy") : remove("createBy");
    }

    @NewChain
    public DictFetcher createTime() {
        return add("createTime");
    }

    @NewChain
    public DictFetcher createTime(boolean enabled) {
        return enabled ? add("createTime") : remove("createTime");
    }

    @NewChain
    public DictFetcher updateBy() {
        return add("updateBy");
    }

    @NewChain
    public DictFetcher updateBy(boolean enabled) {
        return enabled ? add("updateBy") : remove("updateBy");
    }

    @NewChain
    public DictFetcher updateTime() {
        return add("updateTime");
    }

    @NewChain
    public DictFetcher updateTime(boolean enabled) {
        return enabled ? add("updateTime") : remove("updateTime");
    }

    /**
     * 字典名称
     */
    @NewChain
    public DictFetcher name() {
        return add("name");
    }

    /**
     * 字典名称
     */
    @NewChain
    public DictFetcher name(boolean enabled) {
        return enabled ? add("name") : remove("name");
    }

    /**
     * 字典编码 (核心业务键)
     */
    @NewChain
    public DictFetcher code() {
        return add("code");
    }

    /**
     * 字典编码 (核心业务键)
     */
    @NewChain
    public DictFetcher code(boolean enabled) {
        return enabled ? add("code") : remove("code");
    }

    /**
     * 状态
     * 数据库默认值: 'ENABLED'
     */
    @NewChain
    public DictFetcher status() {
        return add("status");
    }

    /**
     * 状态
     * 数据库默认值: 'ENABLED'
     */
    @NewChain
    public DictFetcher status(boolean enabled) {
        return enabled ? add("status") : remove("status");
    }

    /**
     * 描述
     */
    @NewChain
    public DictFetcher description() {
        return add("description");
    }

    /**
     * 描述
     */
    @NewChain
    public DictFetcher description(boolean enabled) {
        return enabled ? add("description") : remove("description");
    }

    /**
     * 字典项列表
     */
    @NewChain
    public DictFetcher dictItems() {
        return add("dictItems");
    }

    /**
     * 字典项列表
     */
    @NewChain
    public DictFetcher dictItems(boolean enabled) {
        return enabled ? add("dictItems") : remove("dictItems");
    }

    @NewChain
    public DictFetcher dictItems(Fetcher<DictItem> childFetcher) {
        return add("dictItems", childFetcher);
    }

    @NewChain
    public DictFetcher dictItems(Fetcher<DictItem> childFetcher,
            Consumer<ListFieldConfig<DictItem, DictItemTable>> fieldConfig) {
        return add("dictItems", childFetcher, fieldConfig);
    }

    @Override
    protected DictFetcher createFetcher(ImmutableProp prop, boolean negative,
            IdOnlyFetchType idOnlyFetchType) {
        return new DictFetcher(this, prop, negative, idOnlyFetchType);
    }

    @Override
    protected DictFetcher createFetcher(ImmutableProp prop,
            FieldConfig<?, ? extends Table<?>> fieldConfig) {
        return new DictFetcher(this, prop, fieldConfig);
    }
}
