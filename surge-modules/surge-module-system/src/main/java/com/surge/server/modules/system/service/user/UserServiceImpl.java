package com.surge.server.modules.system.service.user;

import com.surge.server.common.enums.CommonCode;
import com.surge.server.common.exception.BusinessException;
import com.surge.server.infra.orm.entity.PageParam;
import com.surge.server.infra.orm.entity.PageResult;
import com.surge.server.infra.redis.config.RedisProperties;
import com.surge.server.infra.redis.utils.RedisCacheTemplate;
import com.surge.server.modules.system.constant.SysCacheKey;
import com.surge.server.modules.system.dto.*;
import com.surge.server.modules.system.entity.User;
import com.surge.server.modules.system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.babyfish.jimmer.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
@Validated
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final RedisCacheTemplate redisCacheTemplate;
    private final RedisProperties redisProperties;
    
    /**
     * 获取用户全部列表
     *
     * @param specification 查询参数
     * @param sorts         排序字段
     * @return 用户列表
     */
    @Override
    public List<UserSelfView> getListBySpec(Specification<User> specification, String sorts) {
        return userRepository.findListBySpec(specification, sorts, UserSelfView.class);
    }
    
    /**
     * 获取用户分页列表
     *
     * @param pageParam     分页参数
     * @param specification 查询参数
     * @return 用户列表
     */
    @Override
    public PageResult<UserSelfView> getPageListSpec(
            @Validated PageParam pageParam,
            Specification<User> specification,
            String sorts
    ) {
        return userRepository.findPageListBySpec(pageParam, specification, sorts, UserSelfView.class);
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
                userRepository::selectNicknameMapByIds,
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
    public UserView getDetailById(Long id) {
        UserView user = userRepository.findById(id, UserView.class);
        if (user == null)
            throw new BusinessException(CommonCode.DATA_NOT_FOUND);
        return user;
    }

    /**
     * 根据账号获取用户详情
     *
     * @param account 账号
     * @return 用户实体，不存在返回 null
     */
    @Override
    public User getDetailByAccount(String account) {
        return userRepository.findByAccount(account);
    }
    
    /**
     * 创建用户
     *
     * @param userDto 用户参数
     */
    @Override
    @Transactional
    public long create(@Validated UserSaveDto userDto) {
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
    public void update(long id, @Validated UserSaveDto userDto) {
        // 确保用户存在
        ensureUserExist(id);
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
        userRepository.updateAndCheckAssociations(userAssignRolesDto.toEntityById(id));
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
     * 确保用户存在, 如果不存在则抛出异常
     *
     * @param id 用户 id
     */
    @Override
    public void ensureUserExist(long id) {
        boolean b = userRepository.validateUserExists(id);
        if (!b)
            throw new BusinessException(CommonCode.DATA_NOT_FOUND);
    }
    
}
