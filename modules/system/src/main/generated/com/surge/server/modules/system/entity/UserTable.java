package com.surge.server.modules.system.entity;

import com.surge.server.common.enums.Gender;
import com.surge.server.modules.system.enums.UserStatus;
import java.lang.Boolean;
import java.lang.Deprecated;
import java.lang.Long;
import java.lang.Override;
import java.lang.String;
import java.time.LocalDateTime;
import java.util.function.Function;
import org.babyfish.jimmer.internal.GeneratedBy;
import org.babyfish.jimmer.sql.JoinType;
import org.babyfish.jimmer.sql.ast.Predicate;
import org.babyfish.jimmer.sql.ast.PropExpression;
import org.babyfish.jimmer.sql.ast.impl.base.BaseTableOwner;
import org.babyfish.jimmer.sql.ast.impl.table.TableImplementor;
import org.babyfish.jimmer.sql.ast.table.TableEx;
import org.babyfish.jimmer.sql.ast.table.spi.AbstractTypedTable;

@GeneratedBy(
        type = User.class
)
public class UserTable extends AbstractTypedTable<User> implements UserProps {
    public static final UserTable $ = new UserTable();

    public UserTable() {
        super(User.class);
    }

    public UserTable(AbstractTypedTable.DelayedOperation<User> delayedOperation) {
        super(User.class, delayedOperation);
    }

    public UserTable(TableImplementor<User> table) {
        super(table);
    }

    protected UserTable(UserTable base, String joinDisabledReason) {
        super(base, joinDisabledReason);
    }

    protected UserTable(UserTable base, BaseTableOwner baseTableOwner) {
        super(base, baseTableOwner);
    }

    /**
     * 用户 ID
     */
    @Override
    public PropExpression.Num<Long> id() {
        return __get(UserProps.ID.unwrap());
    }

    @Override
    public PropExpression.Num<Long> createBy() {
        return __get(UserProps.CREATE_BY.unwrap());
    }

    @Override
    public PropExpression.Tp<LocalDateTime> createTime() {
        return __get(UserProps.CREATE_TIME.unwrap());
    }

    @Override
    public PropExpression.Num<Long> updateBy() {
        return __get(UserProps.UPDATE_BY.unwrap());
    }

    @Override
    public PropExpression.Tp<LocalDateTime> updateTime() {
        return __get(UserProps.UPDATE_TIME.unwrap());
    }

    /**
     * 账号
     */
    @Override
    public PropExpression.Str account() {
        return __get(UserProps.ACCOUNT.unwrap());
    }

    /**
     * 邮箱
     */
    @Override
    public PropExpression.Str email() {
        return __get(UserProps.EMAIL.unwrap());
    }

    /**
     * 手机号
     */
    @Override
    public PropExpression.Str phoneNumber() {
        return __get(UserProps.PHONE_NUMBER.unwrap());
    }

    /**
     * 密码
     */
    @Override
    public PropExpression.Str password() {
        return __get(UserProps.PASSWORD.unwrap());
    }

    /**
     * 用户状态（ENABLED:启用 DISABLED:停用）,默认 ENABLED
     */
    @Override
    public PropExpression.Cmp<UserStatus> status() {
        return __get(UserProps.STATUS.unwrap());
    }

    /**
     * 昵称
     */
    @Override
    public PropExpression.Str nickname() {
        return __get(UserProps.NICKNAME.unwrap());
    }

    /**
     * 头像
     */
    @Override
    public PropExpression.Str avatar() {
        return __get(UserProps.AVATAR.unwrap());
    }

    /**
     * 性别（MALE:男 FEMALE:女 UNKNOWN:未知），默认 UNKNOWN
     */
    @Override
    public PropExpression.Cmp<Gender> gender() {
        return __get(UserProps.GENDER.unwrap());
    }

    /**
     * 逻辑删除
     */
    @Override
    public PropExpression<Boolean> deleted() {
        return __get(UserProps.DELETED.unwrap());
    }

    /**
     * 组织
     */
    @Override
    public OrganizationTable organization() {
        __beforeJoin();
        if (raw != null) {
            return new OrganizationTable(raw.joinImplementor(UserProps.ORGANIZATION.unwrap()));
        }
        return new OrganizationTable(joinOperation(UserProps.ORGANIZATION.unwrap()));
    }

    /**
     * 组织
     */
    @Override
    public OrganizationTable organization(JoinType joinType) {
        __beforeJoin();
        if (raw != null) {
            return new OrganizationTable(raw.joinImplementor(UserProps.ORGANIZATION.unwrap(), joinType));
        }
        return new OrganizationTable(joinOperation(UserProps.ORGANIZATION.unwrap(), joinType));
    }

    @Override
    public PropExpression.Num<Long> organizationId() {
        return __getAssociatedId(UserProps.ORGANIZATION.unwrap());
    }

    @Override
    public Predicate roles(Function<RoleTableEx, Predicate> block) {
        return exists(UserProps.ROLES.unwrap(), block);
    }

    @Override
    public UserTableEx asTableEx() {
        return new UserTableEx(this, (String)null);
    }

    @Override
    public UserTable __disableJoin(String reason) {
        return new UserTable(this, reason);
    }

    @Override
    public UserTable __baseTableOwner(BaseTableOwner baseTableOwner) {
        return new UserTable(this, baseTableOwner);
    }

    @GeneratedBy(
            type = User.class
    )
    public static class Remote extends AbstractTypedTable<User> {
        public Remote(AbstractTypedTable.DelayedOperation delayedOperation) {
            super(User.class, delayedOperation);
        }

        public Remote(TableImplementor<User> table) {
            super(table);
        }

        public Remote(Remote base, BaseTableOwner baseTableOwner) {
            super(base, baseTableOwner);
        }

        public PropExpression.Num<Long> id() {
            return (org.babyfish.jimmer.sql.ast.PropExpression.Num<java.lang.Long>)this.<Long>get(UserProps.ID.unwrap());
        }

        @Override
        @Deprecated
        public TableEx<User> asTableEx() {
            throw new UnsupportedOperationException();
        }

        @Override
        public Remote __disableJoin(String reason) {
            return this;
        }

        @Override
        public Remote __baseTableOwner(BaseTableOwner baseTableOwner) {
            return new Remote(this, baseTableOwner);
        }
    }
}
