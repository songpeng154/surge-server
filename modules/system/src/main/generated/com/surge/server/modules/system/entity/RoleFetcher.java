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
        type = Role.class
)
public class RoleFetcher extends AbstractTypedFetcher<Role, RoleFetcher> {
    public static final RoleFetcher $ = new RoleFetcher(null);

    private RoleFetcher(FetcherImpl<Role> base) {
        super(Role.class, base);
    }

    private RoleFetcher(RoleFetcher prev, ImmutableProp prop, boolean negative,
            IdOnlyFetchType idOnlyFetchType) {
        super(prev, prop, negative, idOnlyFetchType);
    }

    private RoleFetcher(RoleFetcher prev, ImmutableProp prop,
            FieldConfig<?, ? extends Table<?>> fieldConfig) {
        super(prev, prop, fieldConfig);
    }

    public static RoleFetcher $from(Fetcher<Role> base) {
        return base instanceof RoleFetcher ? 
        	(RoleFetcher)base : 
        	new RoleFetcher((FetcherImpl<Role>)base);
    }

    @NewChain
    public RoleFetcher createBy() {
        return add("createBy");
    }

    @NewChain
    public RoleFetcher createBy(boolean enabled) {
        return enabled ? add("createBy") : remove("createBy");
    }

    @NewChain
    public RoleFetcher createTime() {
        return add("createTime");
    }

    @NewChain
    public RoleFetcher createTime(boolean enabled) {
        return enabled ? add("createTime") : remove("createTime");
    }

    @NewChain
    public RoleFetcher updateBy() {
        return add("updateBy");
    }

    @NewChain
    public RoleFetcher updateBy(boolean enabled) {
        return enabled ? add("updateBy") : remove("updateBy");
    }

    @NewChain
    public RoleFetcher updateTime() {
        return add("updateTime");
    }

    @NewChain
    public RoleFetcher updateTime(boolean enabled) {
        return enabled ? add("updateTime") : remove("updateTime");
    }

    /**
     * 角色名称
     */
    @NewChain
    public RoleFetcher name() {
        return add("name");
    }

    /**
     * 角色名称
     */
    @NewChain
    public RoleFetcher name(boolean enabled) {
        return enabled ? add("name") : remove("name");
    }

    /**
     * 角色标识
     */
    @NewChain
    public RoleFetcher code() {
        return add("code");
    }

    /**
     * 角色标识
     */
    @NewChain
    public RoleFetcher code(boolean enabled) {
        return enabled ? add("code") : remove("code");
    }

    /**
     * 角色状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    @NewChain
    public RoleFetcher status() {
        return add("status");
    }

    /**
     * 角色状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    @NewChain
    public RoleFetcher status(boolean enabled) {
        return enabled ? add("status") : remove("status");
    }

    /**
     * 描述
     */
    @NewChain
    public RoleFetcher description() {
        return add("description");
    }

    /**
     * 描述
     */
    @NewChain
    public RoleFetcher description(boolean enabled) {
        return enabled ? add("description") : remove("description");
    }

    /**
     * 逻辑删除
     */
    @NewChain
    public RoleFetcher deleted() {
        return add("deleted");
    }

    /**
     * 逻辑删除
     */
    @NewChain
    public RoleFetcher deleted(boolean enabled) {
        return enabled ? add("deleted") : remove("deleted");
    }

    /**
     * 用户列表
     */
    @NewChain
    public RoleFetcher users() {
        return add("users");
    }

    /**
     * 用户列表
     */
    @NewChain
    public RoleFetcher users(boolean enabled) {
        return enabled ? add("users") : remove("users");
    }

    @NewChain
    public RoleFetcher users(Fetcher<User> childFetcher) {
        return add("users", childFetcher);
    }

    @NewChain
    public RoleFetcher users(Fetcher<User> childFetcher,
            Consumer<ListFieldConfig<User, UserTable>> fieldConfig) {
        return add("users", childFetcher, fieldConfig);
    }

    /**
     * 权限列表
     */
    @NewChain
    public RoleFetcher permissions() {
        return add("permissions");
    }

    /**
     * 权限列表
     */
    @NewChain
    public RoleFetcher permissions(boolean enabled) {
        return enabled ? add("permissions") : remove("permissions");
    }

    @NewChain
    public RoleFetcher permissions(Fetcher<Permission> childFetcher) {
        return add("permissions", childFetcher);
    }

    @NewChain
    public RoleFetcher permissions(Fetcher<Permission> childFetcher,
            Consumer<ListFieldConfig<Permission, PermissionTable>> fieldConfig) {
        return add("permissions", childFetcher, fieldConfig);
    }

    @Override
    protected RoleFetcher createFetcher(ImmutableProp prop, boolean negative,
            IdOnlyFetchType idOnlyFetchType) {
        return new RoleFetcher(this, prop, negative, idOnlyFetchType);
    }

    @Override
    protected RoleFetcher createFetcher(ImmutableProp prop,
            FieldConfig<?, ? extends Table<?>> fieldConfig) {
        return new RoleFetcher(this, prop, fieldConfig);
    }
}
