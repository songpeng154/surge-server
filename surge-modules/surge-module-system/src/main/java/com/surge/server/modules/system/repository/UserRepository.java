package com.surge.server.modules.system.repository;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.infra.orm.repository.BaseRepository;
import com.surge.server.modules.system.enums.PermissionType;
import com.surge.server.modules.system.enums.UserStatus;
import com.surge.server.modules.system.model.entity.*;
import org.babyfish.jimmer.View;
import org.babyfish.jimmer.sql.JSqlClient;
import org.babyfish.jimmer.sql.ast.tuple.Tuple2;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Repository
public class UserRepository extends BaseRepository<User> {
    private final UserTable table = Tables.USER_TABLE;
    
    public UserRepository(JSqlClient sql) {
        super(sql, User.class, Tables.USER_TABLE);
    }
    
    /**
     * 根据 id 列表查询昵称
     *
     * @param ids id 列表
     * @return 昵称 map
     */
    
    public Map<Long, String> findNicknameMapByIds(List<Long> ids) {
        return sql.createQuery(table)
                .where(table.id().in(ids))
                .select(table.id(), table.nickname())
                .execute()
                .stream()
                .collect(Collectors.toMap(Tuple2::get_1, Tuple2::get_2));
    }
    
    /**
     * 根据账号查询用户
     *
     * @param account 账号
     * @return 用户实体，不存在返回 null
     */
    public <V extends View<User>> V findByAccount(String account, Class<V> viewType) {
        return findByCondition(table.account().eq(account), viewType);
    }

    /**
     * 根据邮箱查询用户
     *
     * @param email    邮箱
     * @param viewType 视图类型
     * @param <V>      视图类型
     * @return 用户视图，不存在返回 null
     */
    public <V extends View<User>> V findByEmail(String email, Class<V> viewType) {
        return findByCondition(table.email().eq(email), viewType);
    }
    
    /**
     * 根据用户 id 查询用户的角色 code 列表
     *
     * @param userId 用户 id
     * @return 角色 code 列表
     */
    public List<String> findRoleCodesByUserId(long userId) {
        return new ArrayList<>(
                sql.createQuery(table)
                        .where(table.id().eq(userId))
                        .select(table.asTableEx().roles().code())
                        .execute()
        );
    }
    
    /**
     * 根据用户 id 查询用户的按钮权限列表
     *
     * @param userId 用户 id
     * @return 按钮权限列表
     */
    public List<String> findButtonPermissionsByUserId(long userId) {
        PermissionTableEx permissions = table.asTableEx().roles().permissions();
        return new ArrayList<>(
                sql.createQuery(table)
                        .where(table.id().eq(userId))
                        .where(permissions.type().eq(PermissionType.BUTTON))
                        .where(permissions.permission().isNotNull())
                        .select(permissions.permission())
                        .execute()
        );
    }
    
    /**
     * 根据用户 id 查询用户的菜单列表，排除按钮权限
     *
     * @param userId   用户 id
     * @param viewType 视图类型
     * @return 菜单扁平列表
     */
    public <V extends View<Permission>> List<V> findMenusByUserId(long userId, Class<V> viewType) {
        PermissionTableEx permissions = table.asTableEx().roles().permissions();
        return new ArrayList<>(
                sql.createQuery(table)
                        .where(table.id().eq(userId))
                        .where(permissions.type().ne(PermissionType.BUTTON))
                        .select(permissions.fetch(viewType))
                        .execute()
        );
    }
    
    /**
     * 根据用户 id 查询用户的角色列表，排除按钮权限
     *
     * @param userId   用户 id
     * @param viewType 视图类型
     * @return 菜单扁平列表
     */
    public <V extends View<Role>> List<V> findRolesByUserId(long userId, Class<V> viewType) {
        RoleTableEx roles = table.asTableEx().roles();
        
        return new ArrayList<>(
                sql.createQuery(table)
                        .where(table.id().eq(userId))
                        .where(roles.status().eq(CommonStatus.ENABLED))
                        .select(roles.fetch(viewType))
                        .execute()
        );
    }
    
    /**
     * 更新用户状态
     *
     * @param id     用户 id
     * @param status 状态
     */
    public void updateUserStatus(long id, UserStatus status) {
        updatePropertyById(id, table.status(), status);
    }

    /**
     * 修改用户密码
     *
     * @param userId      用户 id
     * @param newPassword 新密码
     */
    public void updatePassword(long userId, String newPassword) {
        updatePropertyById(userId, table.password(), newPassword);
    }
    
    /**
     * 验证用户是否存在
     *
     * @param id 用户 id
     * @return 存在 true 不存在 false
     */
    public boolean validateUserExists(long id) {
        return existsBy(table.id(), id);
    }
    
    /**
     * 验证账号是否存在
     *
     * @param account 账号
     * @return 存在 true 不存在 false
     */
    public boolean validateAccountExists(String account) {
        return existsBy(table.account(), account);
    }
    
    /**
     * 验证手机号是否存在
     *
     * @param phone 手机号
     * @return 存在 true 不存在 false
     */
    public boolean validatePhoneNumberExists(String phone) {
        return existsBy(table.phoneNumber(), phone);
    }
    
    /**
     * 验证邮箱是否存在
     *
     * @param email 邮箱
     * @return 存在 true 不存在 false
     */
    public boolean validateEmailExists(String email) {
        return existsBy(table.email(), email);
    }
}
