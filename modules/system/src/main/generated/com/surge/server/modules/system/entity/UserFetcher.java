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
import org.babyfish.jimmer.sql.fetcher.ReferenceFetchType;
import org.babyfish.jimmer.sql.fetcher.ReferenceFieldConfig;
import org.babyfish.jimmer.sql.fetcher.impl.FetcherImpl;
import org.babyfish.jimmer.sql.fetcher.spi.AbstractTypedFetcher;

@GeneratedBy(
        type = User.class
)
public class UserFetcher extends AbstractTypedFetcher<User, UserFetcher> {
    public static final UserFetcher $ = new UserFetcher(null);

    private UserFetcher(FetcherImpl<User> base) {
        super(User.class, base);
    }

    private UserFetcher(UserFetcher prev, ImmutableProp prop, boolean negative,
            IdOnlyFetchType idOnlyFetchType) {
        super(prev, prop, negative, idOnlyFetchType);
    }

    private UserFetcher(UserFetcher prev, ImmutableProp prop,
            FieldConfig<?, ? extends Table<?>> fieldConfig) {
        super(prev, prop, fieldConfig);
    }

    public static UserFetcher $from(Fetcher<User> base) {
        return base instanceof UserFetcher ? 
        	(UserFetcher)base : 
        	new UserFetcher((FetcherImpl<User>)base);
    }

    @NewChain
    public UserFetcher createBy() {
        return add("createBy");
    }

    @NewChain
    public UserFetcher createBy(boolean enabled) {
        return enabled ? add("createBy") : remove("createBy");
    }

    @NewChain
    public UserFetcher createTime() {
        return add("createTime");
    }

    @NewChain
    public UserFetcher createTime(boolean enabled) {
        return enabled ? add("createTime") : remove("createTime");
    }

    @NewChain
    public UserFetcher updateBy() {
        return add("updateBy");
    }

    @NewChain
    public UserFetcher updateBy(boolean enabled) {
        return enabled ? add("updateBy") : remove("updateBy");
    }

    @NewChain
    public UserFetcher updateTime() {
        return add("updateTime");
    }

    @NewChain
    public UserFetcher updateTime(boolean enabled) {
        return enabled ? add("updateTime") : remove("updateTime");
    }

    /**
     * 组织 ID
     */
    @NewChain
    public UserFetcher organizationId() {
        return add("organizationId");
    }

    /**
     * 组织 ID
     */
    @NewChain
    public UserFetcher organizationId(boolean enabled) {
        return enabled ? add("organizationId") : remove("organizationId");
    }

    /**
     * 账号
     */
    @NewChain
    public UserFetcher account() {
        return add("account");
    }

    /**
     * 账号
     */
    @NewChain
    public UserFetcher account(boolean enabled) {
        return enabled ? add("account") : remove("account");
    }

    /**
     * 邮箱
     */
    @NewChain
    public UserFetcher email() {
        return add("email");
    }

    /**
     * 邮箱
     */
    @NewChain
    public UserFetcher email(boolean enabled) {
        return enabled ? add("email") : remove("email");
    }

    /**
     * 手机号
     */
    @NewChain
    public UserFetcher phoneNumber() {
        return add("phoneNumber");
    }

    /**
     * 手机号
     */
    @NewChain
    public UserFetcher phoneNumber(boolean enabled) {
        return enabled ? add("phoneNumber") : remove("phoneNumber");
    }

    /**
     * 密码
     */
    @NewChain
    public UserFetcher password() {
        return add("password");
    }

    /**
     * 密码
     */
    @NewChain
    public UserFetcher password(boolean enabled) {
        return enabled ? add("password") : remove("password");
    }

    /**
     * 用户状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    @NewChain
    public UserFetcher status() {
        return add("status");
    }

    /**
     * 用户状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    @NewChain
    public UserFetcher status(boolean enabled) {
        return enabled ? add("status") : remove("status");
    }

    /**
     * 昵称
     */
    @NewChain
    public UserFetcher nickname() {
        return add("nickname");
    }

    /**
     * 昵称
     */
    @NewChain
    public UserFetcher nickname(boolean enabled) {
        return enabled ? add("nickname") : remove("nickname");
    }

    /**
     * 头像
     */
    @NewChain
    public UserFetcher avatar() {
        return add("avatar");
    }

    /**
     * 头像
     */
    @NewChain
    public UserFetcher avatar(boolean enabled) {
        return enabled ? add("avatar") : remove("avatar");
    }

    /**
     * 性别（MALE:男 FEMALE:女 UNKNOWN:未知），默认 UNKNOWN
     */
    @NewChain
    public UserFetcher gender() {
        return add("gender");
    }

    /**
     * 性别（MALE:男 FEMALE:女 UNKNOWN:未知），默认 UNKNOWN
     */
    @NewChain
    public UserFetcher gender(boolean enabled) {
        return enabled ? add("gender") : remove("gender");
    }

    /**
     * 逻辑删除
     */
    @NewChain
    public UserFetcher deleted() {
        return add("deleted");
    }

    /**
     * 逻辑删除
     */
    @NewChain
    public UserFetcher deleted(boolean enabled) {
        return enabled ? add("deleted") : remove("deleted");
    }

    /**
     * 组织
     */
    @NewChain
    public UserFetcher organization() {
        return add("organization");
    }

    /**
     * 组织
     */
    @NewChain
    public UserFetcher organization(boolean enabled) {
        return enabled ? add("organization") : remove("organization");
    }

    @NewChain
    public UserFetcher organization(Fetcher<Organization> childFetcher) {
        return add("organization", childFetcher);
    }

    @NewChain
    public UserFetcher organization(IdOnlyFetchType idOnlyFetchType) {
        return add("organization", idOnlyFetchType);
    }

    @NewChain
    public UserFetcher organization(Fetcher<Organization> childFetcher,
            Consumer<ReferenceFieldConfig<Organization, OrganizationTable>> fieldConfig) {
        return add("organization", childFetcher, fieldConfig);
    }

    @NewChain
    public UserFetcher organization(ReferenceFetchType fetchType,
            Fetcher<Organization> childFetcher) {
        return organization(childFetcher, cfg -> cfg.fetchType(fetchType));
    }

    /**
     * 角色列表
     */
    @NewChain
    public UserFetcher roles() {
        return add("roles");
    }

    /**
     * 角色列表
     */
    @NewChain
    public UserFetcher roles(boolean enabled) {
        return enabled ? add("roles") : remove("roles");
    }

    @NewChain
    public UserFetcher roles(Fetcher<Role> childFetcher) {
        return add("roles", childFetcher);
    }

    @NewChain
    public UserFetcher roles(Fetcher<Role> childFetcher,
            Consumer<ListFieldConfig<Role, RoleTable>> fieldConfig) {
        return add("roles", childFetcher, fieldConfig);
    }

    @Override
    protected UserFetcher createFetcher(ImmutableProp prop, boolean negative,
            IdOnlyFetchType idOnlyFetchType) {
        return new UserFetcher(this, prop, negative, idOnlyFetchType);
    }

    @Override
    protected UserFetcher createFetcher(ImmutableProp prop,
            FieldConfig<?, ? extends Table<?>> fieldConfig) {
        return new UserFetcher(this, prop, fieldConfig);
    }
}
