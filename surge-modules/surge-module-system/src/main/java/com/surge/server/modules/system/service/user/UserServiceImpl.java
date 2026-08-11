package com.surge.server.modules.system.service.user;

import com.surge.server.common.exception.BusinessException;
import com.surge.server.common.utils.StringUtils;
import com.surge.server.infra.auth.config.AuthProperties;
import com.surge.server.infra.orm.entity.PageParam;
import com.surge.server.infra.orm.entity.PageResult;
import com.surge.server.infra.redis.config.RedisProperties;
import com.surge.server.infra.redis.utils.RedisCacheTemplate;
import com.surge.server.modules.system.constant.SysCacheKey;
import com.surge.server.modules.system.dto.*;
import com.surge.server.modules.system.enums.SystemCode;
import com.surge.server.modules.system.model.dto.UpdatePasswordDto;
import com.surge.server.modules.system.model.entity.User;
import com.surge.server.modules.system.repository.RoleRepository;
import com.surge.server.modules.system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.babyfish.jimmer.Specification;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
@Validated
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final RedisCacheTemplate redisCacheTemplate;
    private final RedisProperties redisProperties;
    private final AuthProperties authProperties;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    /**
     * 获取用户全部列表
     *
     * @param specification 查询参数
     * @param sorts         排序字段
     * @return 用户列表
     */
    @Override
    public List<UserSummaryView> getListBySpec(Specification<User> specification, String sorts) {
        return userRepository.findListBySpec(specification, sorts, UserSummaryView.class);
    }
    
    /**
     * 获取用户分页列表
     *
     * @param pageParam     分页参数
     * @param specification 查询参数
     * @return 用户列表
     */
    @Override
    public PageResult<UserSummaryView> getPageListSpec(
            @Validated PageParam pageParam,
            Specification<User> specification,
            String sorts
    ) {
        return userRepository.findPageListBySpec(pageParam, specification, sorts, UserSummaryView.class);
    }
    
    /**
     * 根据 ID 列表获取用户昵称映射
     *
     * @param ids 用户 id 列表
     * @return 用户昵称映射
     */
    @Override
    public Map<Long, String> getNicknameMapByIds(List<Long> ids) {
        return redisCacheTemplate.hashBatchGetOrLoad(
                SysCacheKey.USER_NICKNAME,
                ids,
                userRepository::findNicknameMapByIds,
                redisProperties.getTtl().getDay()
        );
    }
    
    /**
     * 获取用户详情
     *
     * @param id 用户 id
     * @return 用户详情
     */
    @Override
    public UserDetailView getDetailById(Long id) {
        UserDetailView user = userRepository.findById(id, UserDetailView.class);
        if (user == null)
            throw new BusinessException(SystemCode.USER_NOT_FOUND);
        return user;
    }

    /**
     * 根据账号获取用户认证信息
     *
     * @param account 账号
     * @return 用户认证信息，不存在返回 null
     */
    @Override
    public UserAuthView findAuthInfoByAccount(String account) {
        return userRepository.findByAccount(account, UserAuthView.class);
    }

    /**
     * 根据邮箱获取用户认证信息
     *
     * @param email 邮箱
     * @return 用户认证信息，不存在返回 null
     */
    @Override
    public UserAuthView findAuthInfoByEmail(String email) {
        return userRepository.findByEmail(email, UserAuthView.class);
    }
    
    /**
     * 创建用户
     *
     * @param userDto 用户参数
     */
    @Override
    @Transactional
    public long create(@Validated UserCreateDto userDto) {
        ensureRolesEnabled(userDto.getRoleIds());
        userDto.setEmail(StringUtils.emptyToNull(userDto.getEmail()));
        userDto.setPhoneNumber(StringUtils.emptyToNull(userDto.getPhoneNumber()));
        return userRepository
                .insertAndCheckAssociations(userDto)
                .getModifiedEntity()
                .id();
    }
    
    /**
     * 更新用户
     *
     * @param id      用户 id
     * @param userDto 用户参数
     */
    @Override
    @Transactional
    public void update(long id, @Validated UserUpdateDto userDto) {
        // 确保用户存在
        ensureUserExist(id);
        ensureRolesEnabled(userDto.getRoleIds());
        userDto.setEmail(StringUtils.emptyToNull(userDto.getEmail()));
        userDto.setPhoneNumber(StringUtils.emptyToNull(userDto.getPhoneNumber()));
        userRepository.updateAndCheckAssociations(userDto.toEntityById(id));
        
        redisCacheTemplate.hashPut(SysCacheKey.USER_NICKNAME, id, userDto.getNickname());
    }
    
    /**
     * 更新用户状态
     *
     * @param userUpdateStatusDto 用户参数
     */
    @Override
    public void updateStatus(long id,@Validated UserUpdateStatusDto userUpdateStatusDto) {
        ensureUserExist(id);
        userRepository.updateUserStatus(id, userUpdateStatusDto.getStatus());
    }
    
    /**
     * 分配角色
     *
     * @param id 用户 id
     * @param userAssignRolesDto 用户分配角色参数
     */
    @Override
    @Transactional
    public void assignRoles(long id,@Validated UserAssignRolesDto userAssignRolesDto) {
        ensureUserExist(id);
        ensureRolesEnabled(userAssignRolesDto.getRoleIds());
        userRepository.updateAndCheckAssociations(userAssignRolesDto.toEntityById(id));
    }

    /**
     * 确保待分配的角色均存在且已启用
     *
     * @param roleIds 角色 ID 列表
     */
    private void ensureRolesEnabled(List<Long> roleIds) {
        if (roleIds == null || roleIds.isEmpty()) return;

        Set<Long> illegalRoleIds = new LinkedHashSet<>(roleIds);
        List<Long> nonNullRoleIds = illegalRoleIds.stream()
                .filter(Objects::nonNull)
                .toList();
        if (!nonNullRoleIds.isEmpty()) {
            illegalRoleIds.removeAll(roleRepository.findEnabledIds(nonNullRoleIds));
        }
        if (!illegalRoleIds.isEmpty()) {
            throw new BusinessException(SystemCode.USER_ILLEGAL_ROLE_ID, illegalRoleIds);
        }
    }
    
    /**
     * 删除用户
     *
     * @param id 用户 id
     */
    @Override
    public void deleteById(long id) {
        // 确保用户存在
        ensureUserExist(id);
        userRepository.deleteById(id);
        
        // 【缓存一致性】清理缓存
        redisCacheTemplate.hashDelete(SysCacheKey.USER_NICKNAME, id);
    }
    
    
    /**
     * 根据用户 id 查询用户的角色 code 列表
     *
     * @param userId 用户 id
     * @return 角色 code 列表
     */
    @Override
    public List<String> getRoleCodesByUserId(long userId) {
        return userRepository.findRoleCodesByUserId(userId);
    }

    /**
     * 根据用户 id 查询用户的按钮权限列表
     *
     * @param userId 用户 id
     * @return 按钮权限列表
     */
    @Override
    public List<String> getButtonPermissionsByUserId(long userId) {
        return userRepository.findButtonPermissionsByUserId(userId);
    }

    /**
     * 根据用户 id 查询用户的菜单列表（排除按钮权限）
     *
     * @param userId   用户 id
     * @return 菜单扁平列表
     */
    @Override
    public List<PermissionSummaryView> getMenusByUserId(long userId) {
        return userRepository.findMenusByUserId(userId,PermissionSummaryView.class);
    }
    
    /**
     * 根据用户 id 查询用户的角色列表
     *
     * @param userId 用户 id
     * @return 角色列表
     */
    @Override
    public List<RoleSummaryView> getRolesByUserId(long userId) {
        return userRepository.findRolesByUserId(userId,RoleSummaryView.class);
    }
    
    /**
     * 更新用户个人信息
     *
     * @param userId 用户 id
     * @param dto    个人信息参数
     */
    @Override
    public void updateProfile(long userId, UserUpdateProfileDto dto) {
        ensureUserExist(userId);
        userRepository.update(dto.toEntityById(userId));
    }

    /**
     * 更新用户密码
     *
     * @param userId      用户 id
     * @param updatePasswordDto      更新用户dto
     *
     */
    @Override
    public void updatePassword(long userId, UpdatePasswordDto updatePasswordDto) {
        User user = userRepository.findById(userId);
        if (user == null)
            throw new BusinessException(SystemCode.USER_NOT_FOUND);

        boolean passwordMatch = authProperties.isPasswordEncrypt()
                ? passwordEncoder.matches(updatePasswordDto.getOldPassword(), user.password())
                : Objects.equals(user.password(), updatePasswordDto.getOldPassword());
        if (!passwordMatch)
            throw new BusinessException(SystemCode.USER_OLD_PASSWORD_ERROR);

        String newPassword = authProperties.isPasswordEncrypt()
                ? passwordEncoder.encode(updatePasswordDto.getNewPassword())
                : updatePasswordDto.getNewPassword();
        userRepository.updatePassword(userId, newPassword);
    }

    @Override
    public void resetPasswordByAdmin(long userId) {
        ensureUserExist(userId);
        String defaultPassword = authProperties.getUserDefaultPassword();
        String encodedPassword = authProperties.isPasswordEncrypt()
                ? passwordEncoder.encode(defaultPassword)
                : defaultPassword;
        userRepository.updatePassword(userId, encodedPassword);
    }

    /**
     * 确保用户存在, 如果不存在则抛出异常
     *
     * @param id 用户 id
     */
    @Override
    public void ensureUserExist(long id) {
        boolean b = userRepository.validateUserExists(id);
        if (!b)
            throw new BusinessException(SystemCode.USER_NOT_FOUND);
    }

}
