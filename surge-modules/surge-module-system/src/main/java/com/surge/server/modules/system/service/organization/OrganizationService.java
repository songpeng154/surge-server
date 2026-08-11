package com.surge.server.modules.system.service.organization;

import com.surge.server.modules.system.entity.dto.*;

import java.util.List;


public interface OrganizationService {
    
    /**
     * 根据条件获取组织列表
     *
     * @return 组织列表
     */
    List<OrganizationSummaryView> getList();
    
    /**
     * 根据 ID 获取组织详情
     *
     * @param id 组织 id
     * @return 组织详情
     */
    OrganizationDetailView getDetailById(Long id);
    
    /**
     * 创建组织
     *
     * @param dto 组织参数
     */
    long create(OrganizationSaveDto dto);
    
    /**
     * 更新组织
     *
     * @param id  组织 id
     * @param dto 组织参数
     */
    void update(long id, OrganizationSaveDto dto);
    
    /**
     * 根据 ID 删除组织
     *
     * @param id 组织 id
     */
    void deleteById(long id);
    
    /**
     * 确保组织存在, 如果不存在则抛出异常
     *
     * @param id 组织 id
     */
    void ensureOrganizationExist(long id);
    
    /**
     * 获取组织树
     */
    List<OrganizationTreeView> getTree();
    
    /**
     * 获取带用户的组织树
     */
    List<OrganizationUserTreeView> getUserTree();
}
