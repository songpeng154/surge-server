package com.surge.server.modules.system.service.permission;

import com.surge.server.modules.system.dto.PermissionCreateDto;
import com.surge.server.modules.system.dto.PermissionSelfView;
import com.surge.server.modules.system.dto.PermissionUpdateDto;
import com.surge.server.modules.system.dto.PermissionView;
import com.surge.server.modules.system.entity.Permission;
import org.babyfish.jimmer.Specification;

import java.util.List;

public interface PermissionService {
    /**
     * 根据条件查询权限列表
     *
     * @param specification 查询条件
     * @return 权限列表
     */
    List<PermissionSelfView> getListSpec(Specification<Permission> specification);
    
    
    /**
     * 根据 id 获取权限详情
     *
     * @param id 权限 id
     * @return 权限详情
     */
    PermissionView getDetailById(long id);
    
    /**
     * 创建权限
     *
     * @param permissionCreateDto 权限创建参数
     * @return 权限 id
     */
    long create(PermissionCreateDto permissionCreateDto);
    
    /**
     * 更新权限
     *
     * @param permissionUpdateDto 权限更新参数
     */
    void update(PermissionUpdateDto permissionUpdateDto);
    
    /**
     * 根据 ID 删除权限
     *
     * @param id 权限 id
     */
    void deleteById(long id);
}
