package com.surge.server.modules.system.service.permission;

import com.surge.server.modules.system.dto.PermissionCreateDto;
import com.surge.server.modules.system.dto.PermissionSelfView;
import com.surge.server.modules.system.dto.PermissionUpdateDto;
import com.surge.server.modules.system.dto.PermissionView;
import com.surge.server.modules.system.entity.Permission;
import com.surge.server.modules.system.repository.PermissionRepository;
import lombok.RequiredArgsConstructor;
import org.babyfish.jimmer.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PermissionServiceImpl implements PermissionService {
    private final PermissionRepository permissionRepository;
    
    /**
     * 根据条件查询权限列表
     *
     * @param specification 查询条件
     * @return 权限列表
     */
    @Override
    public List<PermissionSelfView> getListSpec(Specification<Permission> specification) {
        return permissionRepository.findListBySpec(specification, PermissionSelfView.class);
    }
    
    /**
     * 根据 id 获取权限详情
     *
     * @param id 权限 id
     * @return 权限详情
     */
    @Override
    public PermissionView getDetailById(long id) {
        return permissionRepository.findById(id, PermissionView.class);
    }
    
    /**
     * 创建权限
     *
     * @param permissionCreateDto 权限创建参数
     * @return 权限 id
     */
    @Override
    public long create(PermissionCreateDto permissionCreateDto) {
        return permissionRepository.insert(permissionCreateDto).getModifiedEntity().id();
    }
    
    /**
     * 更新权限
     *
     * @param permissionUpdateDto 权限更新参数
     */
    @Override
    public void update(PermissionUpdateDto permissionUpdateDto) {
        permissionRepository.update(permissionUpdateDto);
    }
    
    /**
     * 删除权限
     *
     * @param id 权限 id
     */
    @Override
    public void deleteById(long id) {
        permissionRepository.deleteById(id);
    }
}
