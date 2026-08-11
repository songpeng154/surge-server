package com.surge.server.modules.system.service.role;

import com.surge.server.common.exception.BusinessException;
import com.surge.server.infra.orm.entity.PageParam;
import com.surge.server.infra.orm.entity.PageResult;
import com.surge.server.modules.system.dto.RoleAssignUsersDto;
import com.surge.server.modules.system.dto.RoleSaveDto;
import com.surge.server.modules.system.dto.RoleSummaryView;
import com.surge.server.modules.system.dto.RoleDetailView;
import com.surge.server.modules.system.model.entity.Role;
import com.surge.server.modules.system.enums.SystemCode;
import com.surge.server.modules.system.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.babyfish.jimmer.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {
    private final RoleRepository roleRepository;
    
    /**
     * 获取全部角色
     *
     * @param specification 查询参数
     * @param sorts         排序字段
     * @return 角色列表
     */
    @Override
    public List<RoleSummaryView> getListBySpec(Specification<Role> specification, String sorts) {
        return roleRepository.findListBySpec(specification, sorts, RoleSummaryView.class);
    }
    
    /**
     * 获取角色分页列表
     *
     * @param pageParam     分页参数
     * @param specification 查询参数
     * @param sorts         排序字段
     * @return 角色列表
     */
    @Override
    public PageResult<RoleSummaryView> getPageListBySpec(
            PageParam pageParam,
            Specification<Role> specification,
            String sorts
    ) {
        return roleRepository.findPageListBySpec(pageParam, specification, sorts, RoleSummaryView.class);
    }
    
    /**
     * 获取角色详情
     *
     * @param id 角色 id
     * @return 角色详情
     */
    @Override
    public RoleDetailView getDetailById(Long id) {
        RoleDetailView role = roleRepository.findById(id, RoleDetailView.class);
        if (role == null) throw new BusinessException(SystemCode.ROLE_NOT_FOUND);
        return role;
    }
    
    /**
     * 创建角色
     *
     * @param roleDto 角色参数
     */
    @Override
    @Transactional
    public long create(RoleSaveDto roleDto) {
        return roleRepository.insertAndCheckAssociations(roleDto).getModifiedEntity().id();
    }
    
    /**
     * 更新角色
     *
     * @param id      角色 id
     * @param roleDto 角色参数
     */
    @Override
    @Transactional
    public void update(long id, RoleSaveDto roleDto) {
        ensureRoleExist(id);
        roleRepository.updateAndCheckAssociations(roleDto.toEntityById(id));
    }
    
    /**
     * 为角色分配用户
     *
     * @param id                 角色 id
     * @param roleAssignUsersDto 用户列表
     */
    @Override
    public void assignUsers(long id, RoleAssignUsersDto roleAssignUsersDto) {
        ensureRoleExist(id);
        roleRepository.updateAndCheckAssociations(roleAssignUsersDto.toEntityById(id));
    }
    
    /**
     * 删除角色
     *
     * @param id 角色 id
     */
    @Override
    public void deleteById(long id) {
        ensureRoleExist(id);
        roleRepository.deleteById(id);
    }
    
    /**
     * 确保角色存在, 如果不存在则抛出异常
     *
     * @param id 角色 id
     */
    @Override
    public void ensureRoleExist(long id) {
        boolean b = roleRepository.validateRoleExists(id);
        if (!b) throw new BusinessException(SystemCode.ROLE_NOT_FOUND);
    }
}
