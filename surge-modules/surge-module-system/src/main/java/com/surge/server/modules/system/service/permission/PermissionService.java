package com.surge.server.modules.system.service.permission;

import com.surge.server.modules.system.dto.*;

import java.util.List;

public interface PermissionService {
    /**
     * 获取权限列表
     *
     * @return 权限列表
     */
    List<PermissionSummaryView> getList();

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
    PermissionDetailView getDetailById(long id);
    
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
     * @param id                权限 id
     * @param permissionSaveDto 权限更新参数
     */
    void update(long id, PermissionSaveDto permissionSaveDto);
    
    /**
     * 根据 ID 删除权限
     *
     * @param id 权限 id
     */
    void deleteById(long id);

    /**
     * 确保权限存在, 如果不存在则抛出异常
     *
     * @param id 权限 id
     */
    void ensurePermissionExist(long id);
}
