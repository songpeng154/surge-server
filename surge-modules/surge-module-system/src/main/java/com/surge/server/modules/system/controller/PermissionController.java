package com.surge.server.modules.system.controller;

import com.surge.server.common.entity.R;
import com.surge.server.modules.system.dto.*;
import com.surge.server.modules.system.service.permission.PermissionService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 权限管理
 */
@RestController
@RequestMapping("/system/permission")
@RequiredArgsConstructor
@Validated
public class PermissionController {
    private final PermissionService permissionService;
    
    /**
     * 获取权限列表
     *
     * @return 权限列表
     */
    @GetMapping
    public R<List<PermissionSummaryView>> getPermissionList() {
        return R.success(permissionService.getList());
    }

    /**
     * 获取权限树
     *
     * @return 权限树
     */
    @GetMapping("/tree")
    public R<List<PermissionTreeView>> getTree() {
        return R.success(permissionService.getTree());
    }
    
    /**
     * 获取权限详情
     *
     * @param id 权限 id
     * @return 权限详情
     */
    @GetMapping("/{id}")
    public R<PermissionDetailView> getPermissionDetail(@PathVariable @NotNull Long id) {
        PermissionDetailView detail = permissionService.getDetailById(id);
        return R.success(detail);
    }
    
    /**
     * 创建权限
     *
     * @param permissionSaveDto 权限创建参数
     * @return 权限 id
     */
    @PostMapping
    public R<Long> createPermission(@RequestBody @Validated PermissionSaveDto permissionSaveDto) {
        long id = permissionService.create(permissionSaveDto);

        return R.success(id);
    }
    
    /**
     * 更新权限
     *
     * @param id                  权限 id
     * @param permissionUpdateDto 权限更新参数
     */
    @PutMapping("/{id}")
    public R<Void> updatePermission(
            @PathVariable @NotNull long id,
            @RequestBody @Validated PermissionSaveDto permissionUpdateDto
    ) {
        permissionService.update(id, permissionUpdateDto);
        return R.success();
    }
    
    /**
     * 删除权限
     *
     * @param id 权限 id
     * @return 成功
     */
    @DeleteMapping("/{id}")
    public R<Void> deletePermission(@PathVariable @NotNull Long id) {
        permissionService.deleteById(id);
        return R.success();
    }
}
