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
import org.babyfish.jimmer.sql.fetcher.RecursiveReferenceFieldConfig;
import org.babyfish.jimmer.sql.fetcher.ReferenceFetchType;
import org.babyfish.jimmer.sql.fetcher.ReferenceFieldConfig;
import org.babyfish.jimmer.sql.fetcher.impl.FetcherImpl;
import org.babyfish.jimmer.sql.fetcher.spi.AbstractTypedFetcher;

@GeneratedBy(
        type = Organization.class
)
public class OrganizationFetcher extends AbstractTypedFetcher<Organization, OrganizationFetcher> {
    public static final OrganizationFetcher $ = new OrganizationFetcher(null);

    private OrganizationFetcher(FetcherImpl<Organization> base) {
        super(Organization.class, base);
    }

    private OrganizationFetcher(OrganizationFetcher prev, ImmutableProp prop, boolean negative,
            IdOnlyFetchType idOnlyFetchType) {
        super(prev, prop, negative, idOnlyFetchType);
    }

    private OrganizationFetcher(OrganizationFetcher prev, ImmutableProp prop,
            FieldConfig<?, ? extends Table<?>> fieldConfig) {
        super(prev, prop, fieldConfig);
    }

    public static OrganizationFetcher $from(Fetcher<Organization> base) {
        return base instanceof OrganizationFetcher ? 
        	(OrganizationFetcher)base : 
        	new OrganizationFetcher((FetcherImpl<Organization>)base);
    }

    @NewChain
    public OrganizationFetcher createBy() {
        return add("createBy");
    }

    @NewChain
    public OrganizationFetcher createBy(boolean enabled) {
        return enabled ? add("createBy") : remove("createBy");
    }

    @NewChain
    public OrganizationFetcher createTime() {
        return add("createTime");
    }

    @NewChain
    public OrganizationFetcher createTime(boolean enabled) {
        return enabled ? add("createTime") : remove("createTime");
    }

    @NewChain
    public OrganizationFetcher updateBy() {
        return add("updateBy");
    }

    @NewChain
    public OrganizationFetcher updateBy(boolean enabled) {
        return enabled ? add("updateBy") : remove("updateBy");
    }

    @NewChain
    public OrganizationFetcher updateTime() {
        return add("updateTime");
    }

    @NewChain
    public OrganizationFetcher updateTime(boolean enabled) {
        return enabled ? add("updateTime") : remove("updateTime");
    }

    /**
     * 父组织 ID
     */
    @NewChain
    public OrganizationFetcher parentId() {
        return add("parentId");
    }

    /**
     * 父组织 ID
     */
    @NewChain
    public OrganizationFetcher parentId(boolean enabled) {
        return enabled ? add("parentId") : remove("parentId");
    }

    /**
     * 组织名称
     */
    @NewChain
    public OrganizationFetcher name() {
        return add("name");
    }

    /**
     * 组织名称
     */
    @NewChain
    public OrganizationFetcher name(boolean enabled) {
        return enabled ? add("name") : remove("name");
    }

    /**
     * 组织状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    @NewChain
    public OrganizationFetcher status() {
        return add("status");
    }

    /**
     * 组织状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    @NewChain
    public OrganizationFetcher status(boolean enabled) {
        return enabled ? add("status") : remove("status");
    }

    /**
     * 组织类型
     */
    @NewChain
    public OrganizationFetcher type() {
        return add("type");
    }

    /**
     * 组织类型
     */
    @NewChain
    public OrganizationFetcher type(boolean enabled) {
        return enabled ? add("type") : remove("type");
    }

    /**
     * 逻辑删除
     */
    @NewChain
    public OrganizationFetcher deleted() {
        return add("deleted");
    }

    /**
     * 逻辑删除
     */
    @NewChain
    public OrganizationFetcher deleted(boolean enabled) {
        return enabled ? add("deleted") : remove("deleted");
    }

    @NewChain
    public OrganizationFetcher parent() {
        return add("parent");
    }

    @NewChain
    public OrganizationFetcher parent(boolean enabled) {
        return enabled ? add("parent") : remove("parent");
    }

    @NewChain
    public OrganizationFetcher parent(Fetcher<Organization> childFetcher) {
        return add("parent", childFetcher);
    }

    @NewChain
    public OrganizationFetcher parent(IdOnlyFetchType idOnlyFetchType) {
        return add("parent", idOnlyFetchType);
    }

    @NewChain
    public OrganizationFetcher parent(Fetcher<Organization> childFetcher,
            Consumer<ReferenceFieldConfig<Organization, OrganizationTable>> fieldConfig) {
        return add("parent", childFetcher, fieldConfig);
    }

    @NewChain
    public OrganizationFetcher parent(ReferenceFetchType fetchType,
            Fetcher<Organization> childFetcher) {
        return parent(childFetcher, cfg -> cfg.fetchType(fetchType));
    }

    @NewChain
    public OrganizationFetcher recursiveParent() {
        return addRecursion("parent", null);
    }

    @NewChain
    public OrganizationFetcher recursiveParent(
            Consumer<RecursiveReferenceFieldConfig<Organization, OrganizationTable>> fieldConfig) {
        return addRecursion("parent", fieldConfig);
    }

    @Override
    protected OrganizationFetcher createFetcher(ImmutableProp prop, boolean negative,
            IdOnlyFetchType idOnlyFetchType) {
        return new OrganizationFetcher(this, prop, negative, idOnlyFetchType);
    }

    @Override
    protected OrganizationFetcher createFetcher(ImmutableProp prop,
            FieldConfig<?, ? extends Table<?>> fieldConfig) {
        return new OrganizationFetcher(this, prop, fieldConfig);
    }
}
