package com.surge.server.modules.system.controller;

import com.surge.server.common.entity.R;
import com.surge.server.infra.orm.entity.PageParam;
import com.surge.server.infra.orm.entity.PageResult;
import com.surge.server.modules.system.dto.*;
import com.surge.server.modules.system.service.role.RoleService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 角色相关接口
 */
@RestController
@RequestMapping("/system/role")
@RequiredArgsConstructor
@Validated
public class RoleController {
    private final RoleService roleService;
    
    /**
     * 获取全部角色
     *
     * @param roleSpec 查询参数
     * @param sorts    排序字段
     * @return 角色列表
     */
    @GetMapping
    public R<List<RoleSummaryView>> getRoleList(
            RoleSpec roleSpec,
            @RequestParam(required = false) String sorts
    ) {
        return R.success(roleService.getListBySpec(roleSpec, sorts));
    }
    
    /**
     * 获取角色分页列表
     *
     * @param pageParam 分页参数
     * @param roleSpec  查询参数
     * @param sorts     排序字段
     * @return 角色列表
     */
    @GetMapping("/page")
    public R<PageResult<RoleSummaryView>> getRolePageList(
            @Validated PageParam pageParam,
            RoleSpec roleSpec,
            @RequestParam(required = false) String sorts
    ) {
        return R.success(roleService.getPageListBySpec(pageParam, roleSpec, sorts));
    }
    
    /**
     * 获取角色详情
     *
     * @param id 角色 id
     * @return 角色详情
     */
    @GetMapping("/{id}")
    public R<RoleDetailView> getRoleDetail(@NotNull @PathVariable Long id) {
        return R.success(roleService.getDetailById(id));
    }
    
    /**
     * 创建角色
     *
     * @param roleSaveDto 角色参数
     * @return 角色 id
     */
    @PostMapping
    public R<Long> create(@Valid @RequestBody RoleSaveDto roleSaveDto) {
        return R.success(roleService.create(roleSaveDto));
    }
    
    /**
     * 更新角色
     *
     * @param roleSaveDto 角色参数
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public R<Void> update(
            @NotNull @PathVariable Long id,
            @Valid @RequestBody RoleSaveDto roleSaveDto
    ) {
        roleService.update(id, roleSaveDto);
        return R.success();
    }
    
    /**
     * 分配用户
     *
     * @param id                角色 id
     * @param roleAssignUsersDto 分配用户参数
     * @return 分配结果
     */
    @PutMapping("/{id}/users")
    public R<Void> assignUsers(
            @NotNull @PathVariable Long id,
            @Valid @RequestBody RoleAssignUsersDto roleAssignUsersDto
    ) {
        roleService.assignUsers(id, roleAssignUsersDto);
        return R.success();
    }
    
    /**
     * 删除角色
     *
     * @param id 角色 id
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public R<Void> deleteById(@NotNull @PathVariable Long id) {
        roleService.deleteById(id);
        return R.success();
    }
    
}
