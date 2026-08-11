package com.surge.server.modules.system.service.permission;

import com.surge.server.common.exception.BusinessException;
import com.surge.server.modules.system.dto.*;
import com.surge.server.modules.system.enums.SystemCode;
import com.surge.server.modules.system.repository.PermissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PermissionServiceImpl implements PermissionService {
    private final PermissionRepository permissionRepository;
    
    /**
     * 获取权限列表
     *
     * @return 权限列表
     */
    @Override
    public List<PermissionSummaryView> getList() {
        return permissionRepository.findAll(PermissionSummaryView.class);
    }

    /**
     * 获取权限树
     *
     * @return 权限树
     */
    @Override
    public List<PermissionTreeView> getTree() {
        return permissionRepository.findTree(PermissionTreeView.class);
    }
    
    /**
     * 根据 id 获取权限详情
     *
     * @param id 权限 id
     * @return 权限详情
     */
    @Override
    public PermissionDetailView getDetailById(long id) {
        PermissionDetailView permission = permissionRepository.findById(id, PermissionDetailView.class);
        if (permission == null)
            throw new BusinessException(SystemCode.PERMISSION_NOT_FOUND);
        return permission;
    }
    
    /**
     * 创建权限
     *
     * @param permissionSaveDto 权限创建参数
     * @return 权限 id
     */
    @Override
    public long create(PermissionSaveDto permissionSaveDto) {
        return permissionRepository.insert(permissionSaveDto).getModifiedEntity().id();
    }
    
    /**
     * 更新权限
     *
     * @param id                权限 id
     * @param permissionSaveDto 权限更新参数
     */
    @Override
    public void update(long id, PermissionSaveDto permissionSaveDto) {
        ensurePermissionExist(id);
        permissionRepository.update(permissionSaveDto.toEntityById(id));
    }
    
    /**
     * 删除权限
     *
     * @param id 权限 id
     */
    @Override
    public void deleteById(long id) {
        ensurePermissionExist(id);
        permissionRepository.deleteById(id);
    }

    @Override
    public void ensurePermissionExist(long id) {
        if (!permissionRepository.validatePermissionExists(id))
            throw new BusinessException(SystemCode.PERMISSION_NOT_FOUND);
    }
}
