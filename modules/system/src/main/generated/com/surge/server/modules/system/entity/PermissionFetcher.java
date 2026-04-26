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
        type = Permission.class
)
public class PermissionFetcher extends AbstractTypedFetcher<Permission, PermissionFetcher> {
    public static final PermissionFetcher $ = new PermissionFetcher(null);

    private PermissionFetcher(FetcherImpl<Permission> base) {
        super(Permission.class, base);
    }

    private PermissionFetcher(PermissionFetcher prev, ImmutableProp prop, boolean negative,
            IdOnlyFetchType idOnlyFetchType) {
        super(prev, prop, negative, idOnlyFetchType);
    }

    private PermissionFetcher(PermissionFetcher prev, ImmutableProp prop,
            FieldConfig<?, ? extends Table<?>> fieldConfig) {
        super(prev, prop, fieldConfig);
    }

    public static PermissionFetcher $from(Fetcher<Permission> base) {
        return base instanceof PermissionFetcher ? 
        	(PermissionFetcher)base : 
        	new PermissionFetcher((FetcherImpl<Permission>)base);
    }

    @NewChain
    public PermissionFetcher createBy() {
        return add("createBy");
    }

    @NewChain
    public PermissionFetcher createBy(boolean enabled) {
        return enabled ? add("createBy") : remove("createBy");
    }

    @NewChain
    public PermissionFetcher createTime() {
        return add("createTime");
    }

    @NewChain
    public PermissionFetcher createTime(boolean enabled) {
        return enabled ? add("createTime") : remove("createTime");
    }

    @NewChain
    public PermissionFetcher updateBy() {
        return add("updateBy");
    }

    @NewChain
    public PermissionFetcher updateBy(boolean enabled) {
        return enabled ? add("updateBy") : remove("updateBy");
    }

    @NewChain
    public PermissionFetcher updateTime() {
        return add("updateTime");
    }

    @NewChain
    public PermissionFetcher updateTime(boolean enabled) {
        return enabled ? add("updateTime") : remove("updateTime");
    }

    /**
     * 菜单名称
     */
    @NewChain
    public PermissionFetcher name() {
        return add("name");
    }

    /**
     * 菜单名称
     */
    @NewChain
    public PermissionFetcher name(boolean enabled) {
        return enabled ? add("name") : remove("name");
    }

    /**
     * 父菜单 ID
     */
    @NewChain
    public PermissionFetcher parentId() {
        return add("parentId");
    }

    /**
     * 父菜单 ID
     */
    @NewChain
    public PermissionFetcher parentId(boolean enabled) {
        return enabled ? add("parentId") : remove("parentId");
    }

    /**
     * 类型（DIRECTORY:目录 MENU:菜单 BUTTON:按钮）
     */
    @NewChain
    public PermissionFetcher type() {
        return add("type");
    }

    /**
     * 类型（DIRECTORY:目录 MENU:菜单 BUTTON:按钮）
     */
    @NewChain
    public PermissionFetcher type(boolean enabled) {
        return enabled ? add("type") : remove("type");
    }

    /**
     * 路由地址 或 外链地址,仅对目录和菜单有效
     */
    @NewChain
    public PermissionFetcher path() {
        return add("path");
    }

    /**
     * 路由地址 或 外链地址,仅对目录和菜单有效
     */
    @NewChain
    public PermissionFetcher path(boolean enabled) {
        return enabled ? add("path") : remove("path");
    }

    /**
     * 路径参数,仅对菜单有效
     */
    @NewChain
    public PermissionFetcher pathParams() {
        return add("pathParams");
    }

    /**
     * 路径参数,仅对菜单有效
     */
    @NewChain
    public PermissionFetcher pathParams(boolean enabled) {
        return enabled ? add("pathParams") : remove("pathParams");
    }

    /**
     * 权限标识，仅对按钮有效
     */
    @NewChain
    public PermissionFetcher permission() {
        return add("permission");
    }

    /**
     * 权限标识，仅对按钮有效
     */
    @NewChain
    public PermissionFetcher permission(boolean enabled) {
        return enabled ? add("permission") : remove("permission");
    }

    /**
     * 图标,仅对目录和菜单有效
     */
    @NewChain
    public PermissionFetcher icon() {
        return add("icon");
    }

    /**
     * 图标,仅对目录和菜单有效
     */
    @NewChain
    public PermissionFetcher icon(boolean enabled) {
        return enabled ? add("icon") : remove("icon");
    }

    /**
     * 固定标签栏上，仅对菜单有效
     */
    @NewChain
    public PermissionFetcher affixTab() {
        return add("affixTab");
    }

    /**
     * 固定标签栏上，仅对菜单有效
     */
    @NewChain
    public PermissionFetcher affixTab(boolean enabled) {
        return enabled ? add("affixTab") : remove("affixTab");
    }

    /**
     * 忽略权限，没有权限或者未登录的时候可以直接访问该页面，仅对菜单有效
     */
    @NewChain
    public PermissionFetcher ignoreAuth() {
        return add("ignoreAuth");
    }

    /**
     * 忽略权限，没有权限或者未登录的时候可以直接访问该页面，仅对菜单有效
     */
    @NewChain
    public PermissionFetcher ignoreAuth(boolean enabled) {
        return enabled ? add("ignoreAuth") : remove("ignoreAuth");
    }

    /**
     * 是否缓存菜单，仅对菜单有效
     */
    @NewChain
    public PermissionFetcher keepAlive() {
        return add("keepAlive");
    }

    /**
     * 是否缓存菜单，仅对菜单有效
     */
    @NewChain
    public PermissionFetcher keepAlive(boolean enabled) {
        return enabled ? add("keepAlive") : remove("keepAlive");
    }

    /**
     * 内嵌地址，仅对菜单有效
     */
    @NewChain
    public PermissionFetcher iframeSrc() {
        return add("iframeSrc");
    }

    /**
     * 内嵌地址，仅对菜单有效
     */
    @NewChain
    public PermissionFetcher iframeSrc(boolean enabled) {
        return enabled ? add("iframeSrc") : remove("iframeSrc");
    }

    /**
     * 是否自定义内嵌组件，仅对菜单有效且 iframeSrc 不为空
     */
    @NewChain
    public PermissionFetcher customizeIframeComponent() {
        return add("customizeIframeComponent");
    }

    /**
     * 是否自定义内嵌组件，仅对菜单有效且 iframeSrc 不为空
     */
    @NewChain
    public PermissionFetcher customizeIframeComponent(boolean enabled) {
        return enabled ? add("customizeIframeComponent") : remove("customizeIframeComponent");
    }

    /**
     * 隐藏菜单，但是可以通过路由访问
     */
    @NewChain
    public PermissionFetcher hideMenu() {
        return add("hideMenu");
    }

    /**
     * 隐藏菜单，但是可以通过路由访问
     */
    @NewChain
    public PermissionFetcher hideMenu(boolean enabled) {
        return enabled ? add("hideMenu") : remove("hideMenu");
    }

    /**
     * 禁用菜单，不能通过路由访问
     */
    @NewChain
    public PermissionFetcher disabledMenu() {
        return add("disabledMenu");
    }

    /**
     * 禁用菜单，不能通过路由访问
     */
    @NewChain
    public PermissionFetcher disabledMenu(boolean enabled) {
        return enabled ? add("disabledMenu") : remove("disabledMenu");
    }

    /**
     * 排序
     */
    @NewChain
    public PermissionFetcher sortNum() {
        return add("sortNum");
    }

    /**
     * 排序
     */
    @NewChain
    public PermissionFetcher sortNum(boolean enabled) {
        return enabled ? add("sortNum") : remove("sortNum");
    }

    /**
     * 逻辑删除
     */
    @NewChain
    public PermissionFetcher deleted() {
        return add("deleted");
    }

    /**
     * 逻辑删除
     */
    @NewChain
    public PermissionFetcher deleted(boolean enabled) {
        return enabled ? add("deleted") : remove("deleted");
    }

    /**
     * 父权限
     */
    @NewChain
    public PermissionFetcher parent() {
        return add("parent");
    }

    /**
     * 父权限
     */
    @NewChain
    public PermissionFetcher parent(boolean enabled) {
        return enabled ? add("parent") : remove("parent");
    }

    @NewChain
    public PermissionFetcher parent(Fetcher<Permission> childFetcher) {
        return add("parent", childFetcher);
    }

    @NewChain
    public PermissionFetcher parent(IdOnlyFetchType idOnlyFetchType) {
        return add("parent", idOnlyFetchType);
    }

    @NewChain
    public PermissionFetcher parent(Fetcher<Permission> childFetcher,
            Consumer<ReferenceFieldConfig<Permission, PermissionTable>> fieldConfig) {
        return add("parent", childFetcher, fieldConfig);
    }

    @NewChain
    public PermissionFetcher parent(ReferenceFetchType fetchType,
            Fetcher<Permission> childFetcher) {
        return parent(childFetcher, cfg -> cfg.fetchType(fetchType));
    }

    @NewChain
    public PermissionFetcher recursiveParent() {
        return addRecursion("parent", null);
    }

    @NewChain
    public PermissionFetcher recursiveParent(
            Consumer<RecursiveReferenceFieldConfig<Permission, PermissionTable>> fieldConfig) {
        return addRecursion("parent", fieldConfig);
    }

    @Override
    protected PermissionFetcher createFetcher(ImmutableProp prop, boolean negative,
            IdOnlyFetchType idOnlyFetchType) {
        return new PermissionFetcher(this, prop, negative, idOnlyFetchType);
    }

    @Override
    protected PermissionFetcher createFetcher(ImmutableProp prop,
            FieldConfig<?, ? extends Table<?>> fieldConfig) {
        return new PermissionFetcher(this, prop, fieldConfig);
    }
}
