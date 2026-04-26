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
import org.babyfish.jimmer.sql.fetcher.ReferenceFetchType;
import org.babyfish.jimmer.sql.fetcher.ReferenceFieldConfig;
import org.babyfish.jimmer.sql.fetcher.impl.FetcherImpl;
import org.babyfish.jimmer.sql.fetcher.spi.AbstractTypedFetcher;

@GeneratedBy(
        type = DictItem.class
)
public class DictItemFetcher extends AbstractTypedFetcher<DictItem, DictItemFetcher> {
    public static final DictItemFetcher $ = new DictItemFetcher(null);

    private DictItemFetcher(FetcherImpl<DictItem> base) {
        super(DictItem.class, base);
    }

    private DictItemFetcher(DictItemFetcher prev, ImmutableProp prop, boolean negative,
            IdOnlyFetchType idOnlyFetchType) {
        super(prev, prop, negative, idOnlyFetchType);
    }

    private DictItemFetcher(DictItemFetcher prev, ImmutableProp prop,
            FieldConfig<?, ? extends Table<?>> fieldConfig) {
        super(prev, prop, fieldConfig);
    }

    public static DictItemFetcher $from(Fetcher<DictItem> base) {
        return base instanceof DictItemFetcher ? 
        	(DictItemFetcher)base : 
        	new DictItemFetcher((FetcherImpl<DictItem>)base);
    }

    @NewChain
    public DictItemFetcher createBy() {
        return add("createBy");
    }

    @NewChain
    public DictItemFetcher createBy(boolean enabled) {
        return enabled ? add("createBy") : remove("createBy");
    }

    @NewChain
    public DictItemFetcher createTime() {
        return add("createTime");
    }

    @NewChain
    public DictItemFetcher createTime(boolean enabled) {
        return enabled ? add("createTime") : remove("createTime");
    }

    @NewChain
    public DictItemFetcher updateBy() {
        return add("updateBy");
    }

    @NewChain
    public DictItemFetcher updateBy(boolean enabled) {
        return enabled ? add("updateBy") : remove("updateBy");
    }

    @NewChain
    public DictItemFetcher updateTime() {
        return add("updateTime");
    }

    @NewChain
    public DictItemFetcher updateTime(boolean enabled) {
        return enabled ? add("updateTime") : remove("updateTime");
    }

    /**
     * 字典 ID
     */
    @NewChain
    public DictItemFetcher dictId() {
        return add("dictId");
    }

    /**
     * 字典 ID
     */
    @NewChain
    public DictItemFetcher dictId(boolean enabled) {
        return enabled ? add("dictId") : remove("dictId");
    }

    /**
     * 字典项标签
     */
    @NewChain
    public DictItemFetcher label() {
        return add("label");
    }

    /**
     * 字典项标签
     */
    @NewChain
    public DictItemFetcher label(boolean enabled) {
        return enabled ? add("label") : remove("label");
    }

    /**
     * 字典项编码
     */
    @NewChain
    public DictItemFetcher value() {
        return add("value");
    }

    /**
     * 字典项编码
     */
    @NewChain
    public DictItemFetcher value(boolean enabled) {
        return enabled ? add("value") : remove("value");
    }

    /**
     * 状态
     * 数据库默认值: 'ENABLED'
     */
    @NewChain
    public DictItemFetcher status() {
        return add("status");
    }

    /**
     * 状态
     * 数据库默认值: 'ENABLED'
     */
    @NewChain
    public DictItemFetcher status(boolean enabled) {
        return enabled ? add("status") : remove("status");
    }

    /**
     * 描述
     */
    @NewChain
    public DictItemFetcher description() {
        return add("description");
    }

    /**
     * 描述
     */
    @NewChain
    public DictItemFetcher description(boolean enabled) {
        return enabled ? add("description") : remove("description");
    }

    /**
     * 排序号
     */
    @NewChain
    public DictItemFetcher sortNum() {
        return add("sortNum");
    }

    /**
     * 排序号
     */
    @NewChain
    public DictItemFetcher sortNum(boolean enabled) {
        return enabled ? add("sortNum") : remove("sortNum");
    }

    /**
     * 主题颜色
     */
    @NewChain
    public DictItemFetcher themeColor() {
        return add("themeColor");
    }

    /**
     * 主题颜色
     */
    @NewChain
    public DictItemFetcher themeColor(boolean enabled) {
        return enabled ? add("themeColor") : remove("themeColor");
    }

    /**
     * 主题类型
     */
    @NewChain
    public DictItemFetcher themeType() {
        return add("themeType");
    }

    /**
     * 主题类型
     */
    @NewChain
    public DictItemFetcher themeType(boolean enabled) {
        return enabled ? add("themeType") : remove("themeType");
    }

    /**
     * 字典
     */
    @NewChain
    public DictItemFetcher dict() {
        return add("dict");
    }

    /**
     * 字典
     */
    @NewChain
    public DictItemFetcher dict(boolean enabled) {
        return enabled ? add("dict") : remove("dict");
    }

    @NewChain
    public DictItemFetcher dict(Fetcher<Dict> childFetcher) {
        return add("dict", childFetcher);
    }

    @NewChain
    public DictItemFetcher dict(IdOnlyFetchType idOnlyFetchType) {
        return add("dict", idOnlyFetchType);
    }

    @NewChain
    public DictItemFetcher dict(Fetcher<Dict> childFetcher,
            Consumer<ReferenceFieldConfig<Dict, DictTable>> fieldConfig) {
        return add("dict", childFetcher, fieldConfig);
    }

    @NewChain
    public DictItemFetcher dict(ReferenceFetchType fetchType, Fetcher<Dict> childFetcher) {
        return dict(childFetcher, cfg -> cfg.fetchType(fetchType));
    }

    @Override
    protected DictItemFetcher createFetcher(ImmutableProp prop, boolean negative,
            IdOnlyFetchType idOnlyFetchType) {
        return new DictItemFetcher(this, prop, negative, idOnlyFetchType);
    }

    @Override
    protected DictItemFetcher createFetcher(ImmutableProp prop,
            FieldConfig<?, ? extends Table<?>> fieldConfig) {
        return new DictItemFetcher(this, prop, fieldConfig);
    }
}
