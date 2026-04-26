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
     * @param permissionSpec 查询参数
     * @return 权限列表
     */
    @GetMapping("/list")
    public R<List<PermissionSelfView>> getPermissionList(PermissionSpec permissionSpec) {
        List<PermissionSelfView> list = permissionService.getListSpec(permissionSpec);
        return R.success(list);
    }
    
    /**
     * 获取权限详情
     *
     * @param id 权限 id
     * @return 权限详情
     */
    @GetMapping("/detail")
    public R<PermissionView> getPermissionDetail(@NotNull Long id) {
        PermissionView detail = permissionService.getDetailById(id);
        return R.success(detail);
    }
    
    /**
     * 创建权限
     *
     * @param permissionCreateDto 权限创建参数
     * @return 权限 id
     */
    @PostMapping("/create")
    public R<Long> createPermission(@RequestBody @Validated PermissionCreateDto permissionCreateDto) {
        long id = permissionService.create(permissionCreateDto);
        return R.success(id);
    }
    
    /**
     * 更新权限
     *
     * @param permissionUpdateDto 权限更新参数
     */
    @PutMapping("/update")
    public R<Void> updatePermission(@RequestBody @Validated PermissionUpdateDto permissionUpdateDto) {
        permissionService.update(permissionUpdateDto);
        return R.success();
    }
    
    /**
     * 删除权限
     *
     * @param id 权限 id
     * @return 成功
     */
    @DeleteMapping("/delete")
    public R<Void> deletePermission(@NotNull Long id) {
        permissionService.deleteById(id);
        return R.success();
    }
}
