package com.surge.server.modules.system.service.permission;

import com.surge.server.modules.system.dto.*;
import com.surge.server.modules.system.entity.Permission;
import org.babyfish.jimmer.Specification;

import java.util.List;

public interface PermissionService {
    /**
     * 获取权限列表
     *
     * @return 权限列表
     */
    List<PermissionSelfView> getList();

    /**
     * 获取权限树
     *
     * @return 权限树
     */
    List<PermissionTreeView> getTree();
    
    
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
     * @param permissionSaveDto 权限创建参数
     * @return 权限 id
     */
    long create(PermissionSaveDto permissionSaveDto);
    
    /**
     * 更新权限
     *
     * @param permissionSaveDto 权限更新参数
     */
    void update(PermissionSaveDto permissionSaveDto);
    
    /**
     * 根据 ID 删除权限
     *
     * @param id 权限 id
     */
    void deleteById(long id);
}
