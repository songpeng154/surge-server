package com.surge.server.modules.system.controller;

import com.surge.server.common.entity.R;
import com.surge.server.modules.system.entity.dto.*;
import com.surge.server.modules.system.service.organization.OrganizationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 组织相关接口
 */
@RestController
@RequestMapping("/system/organization")
@RequiredArgsConstructor
@Validated
public class OrganizationController {
    private final OrganizationService organizationService;
    
    /**
     * 获取全部组织
     *
     * @return 组织列表
     */
    @GetMapping("/")
    public R<List<OrganizationSelfView>> getOrganizationList() {
        return R.success(organizationService.getList());
    }
    
    /**
     * 获取组织详情
     *
     * @param id 组织 id
     * @return 组织详情
     */
    @GetMapping("/{id}")
    public R<OrganizationView> getOrganizationDetail(@NotNull @PathVariable Long id) {
        return R.success(organizationService.getDetailById(id));
    }
    
    /**
     * 创建组织
     *
     * @param dto 组织参数
     * @return 组织 id
     */
    @PostMapping("/")
    public R<Long> create(@Valid @RequestBody OrganizationSaveDto dto) {
        return R.success(organizationService.create(dto));
    }
    
    /**
     * 更新组织
     *
     * @param dto 组织参数
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public R<Void> update(
            @NotNull @PathVariable Long id,
            @Valid @RequestBody OrganizationSaveDto dto
    ) {
        organizationService.update(id, dto);
        return R.success();
    }
    
    /**
     * 删除组织
     *
     * @param id 组织 id
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public R<Void> deleteById(@NotNull @PathVariable Long id) {
        organizationService.deleteById(id);
        return R.success();
    }
    
    /**
     * 获取组织树
     */
    @GetMapping("/tree")
    public R<List<OrganizationTreeView>> getTree() {
        return R.success(organizationService.getTree());
    }
    
    /**
     * 获取带用户的组织树
     */
    @GetMapping("/user-tree")
    public R<List<OrganizationUserTreeView>> getUserTree() {
        return R.success(organizationService.getUserTree());
    }
    
}
