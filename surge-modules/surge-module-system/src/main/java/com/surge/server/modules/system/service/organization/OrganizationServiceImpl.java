package com.surge.server.modules.system.service.organization;

import com.surge.server.common.exception.BusinessException;
import com.surge.server.modules.system.entity.dto.*;
import com.surge.server.modules.system.enums.SystemCode;
import com.surge.server.modules.system.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrganizationServiceImpl implements OrganizationService {
    private final OrganizationRepository organizationRepository;
    
    /**
     * 获取组织列表
     *
     * @return 组织列表
     */
    @Override
    public List<OrganizationSummaryView> getList() {
        return organizationRepository.findAll(OrganizationSummaryView.class);
    }
    
    /**
     * 获取组织详情
     *
     * @param id 组织 id
     * @return 组织详情
     */
    @Override
    public OrganizationDetailView getDetailById(Long id) {
        OrganizationDetailView org = organizationRepository.findById(id, OrganizationDetailView.class);
        if (org == null) throw new BusinessException(SystemCode.ORG_NOT_FOUND);
        return org;
    }
    
    /**
     * 创建组织
     *
     * @param dto 组织参数
     */
    @Override
    @Transactional
    public long create(OrganizationSaveDto dto) {
        return organizationRepository.insertAndCheckAssociations(dto).getModifiedEntity().id();
    }
    
    /**
     * 更新组织
     *
     * @param id  组织 id
     * @param dto 组织参数
     */
    @Override
    @Transactional
    public void update(long id, OrganizationSaveDto dto) {
        ensureOrganizationExist(id);
        organizationRepository.updateAndCheckAssociations(dto.toEntityById(id));
    }
    
    /**
     * 删除组织
     *
     * @param id 组织 id
     */
    @Override
    public void deleteById(long id) {
        ensureOrganizationExist(id);
        organizationRepository.deleteById(id);
    }
    
    /**
     * 确保组织存在, 如果不存在则抛出异常
     *
     * @param id 组织 id
     */
    @Override
    public void ensureOrganizationExist(long id) {
        if (!organizationRepository.validateOrganizationExists(id))
            throw new BusinessException(SystemCode.ORG_NOT_FOUND);
    }
    
    /**
     * 获取组织树
     */
    @Override
    public List<OrganizationTreeView> getTree() {
        return organizationRepository.findTree(OrganizationTreeView.class);
    }
    
    /**
     * 获取带用户的组织树
     */
    @Override
    public List<OrganizationUserTreeView> getUserTree() {
        return organizationRepository.findTree(OrganizationUserTreeView.class);
    }
}
