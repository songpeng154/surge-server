package com.surge.server.modules.system.service.user;

import com.surge.server.infra.orm.entity.PageParam;
import com.surge.server.infra.orm.entity.PageResult;
import com.surge.server.modules.system.dto.*;
import com.surge.server.modules.system.model.dto.UpdatePasswordDto;
import com.surge.server.modules.system.model.entity.User;
import org.babyfish.jimmer.Specification;

import java.util.List;
import java.util.Map;

public interface UserService {
    
    /**
     * 根据条件获取用户列表
     *
     * @param specification 查询参数
     * @param sorts         排序字段
     * @return 用户列表
     */
    List<UserSelfView> getListBySpec(Specification<User> specification, String sorts);
    
    
    /**
     * 根据条件获取用户分页列表
     *
     * @param pageParam     分页参数
     * @param specification 查询参数
     * @return 用户列表
     */
    PageResult<UserSelfView> getPageListSpec(PageParam pageParam, Specification<User> specification, String sorts);
    
    /**
     * 根据 ID 列表获取用户昵称映射
     *
     * @param ids 用户 id 列表
     * @return 用户昵称映射
     */
    Map<Long, String> getNicknameMapByIds(List<Long> ids);
    
    /**
     * 根据 ID 获取用户详情
     *
     * @param id 用户 id
     * @return 用户详情
     */
    UserView getDetailById(Long id);

    /**
     * 根据账号获取用户认证信息
     *
     * @param account 账号
     * @return 用户认证信息，不存在返回 null
     */
    UserAuthView findAuthInfoByAccount(String account);

    /**
     * 根据邮箱获取用户认证信息
     *
     * @param email 邮箱
     * @return 用户认证信息，不存在返回 null
     */
    UserAuthView findAuthInfoByEmail(String email);
    
    /**
     * 创建用户
     *
     * @param userDto 用户参数
     * @return 用户 id
     */
    long create(UserSaveDto userDto);
    
    /**
     * 更新用户
     *
     * @param id      用户 id
     * @param userDto 用户参数
     */
    void update(long id, UserSaveDto userDto);
    
    /**
     * 更新用户状态
     *
     * @param id                  用户 id
     * @param userUpdateStatusDto 用户参数
     */
    void updateStatus(long id, UserUpdateStatusDto userUpdateStatusDto);
    
    /**
     * 删除用户
     *
     * @param id 用户 id
     */
    void deleteById(long id);
    
    /**
     * 分配角色
     *
     * @param userAssignRolesDto 用户分配角色参数
     */
    void assignRoles(long id,UserAssignRolesDto userAssignRolesDto);
    
    /**
     * 根据用户 id 查询用户的角色 code 列表
     *
     * @param userId 用户 id
     * @return 角色 code 列表
     */
    List<String> getRoleCodesByUserId(long userId);

    /**
     * 根据用户 id 查询用户的按钮权限列表
     *
     * @param userId 用户 id
     * @return 按钮权限列表
     */
    List<String> getButtonPermissionsByUserId(long userId);

    /**
     * 根据用户 id 查询用户的菜单列表（排除按钮权限）
     *
     * @param userId   用户 id
     * @return 菜单扁平列表
     */
    List<PermissionSelfView> getMenusByUserId(long userId);
    
    /**
     * 根据用户 id 查询用户的角色列表
     *
     * @param userId 用户 id
     * @return 角色列表
     */
    List<RoleSelfView> getRolesByUserId(long userId);

    /**
     * 更新用户个人信息
     *
     * @param userId 用户 id
     * @param dto    个人信息参数
     */
    void updateProfile(long userId, UserUpdateProfileDto dto);

    /**
     * 更新用户密码
     *
     * @param userId      用户 id
     * @param updatePasswordDto 更新密码dto
     */
    void updatePassword(long userId, UpdatePasswordDto updatePasswordDto);
    
    
    /**
     * 更新用户密码
     *
     * @param userId      用户 id
     * @param newPassword 新密码
     */
    void updatePasswordByAdmin(long userId, String newPassword);

    /**
     * 确保用户存在
     *
     * @param id 用户 id
     */
    void ensureUserExist(long id);
}
