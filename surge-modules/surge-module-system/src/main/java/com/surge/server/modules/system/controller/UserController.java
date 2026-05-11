package com.surge.server.modules.system.controller;

import com.surge.server.common.entity.R;
import com.surge.server.infra.orm.entity.PageParam;
import com.surge.server.infra.orm.entity.PageResult;
import com.surge.server.modules.system.dto.UserSpec;
import com.surge.server.modules.system.dto.UserSelfView;
import com.surge.server.modules.system.dto.UserView;
import com.surge.server.modules.system.dto.UserSaveDto;
import com.surge.server.modules.system.dto.UserUpdateStatusDto;
import com.surge.server.modules.system.dto.UserAssignRolesDto;
import com.surge.server.modules.system.service.user.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.redisson.api.RedissonClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户相关接口
 */
@RestController
@RequestMapping("/system/user")
@RequiredArgsConstructor
@Validated
public class UserController {
    private final UserService userService;
    
    /**
     * 获取全部用户
     *
     * @param userSpec 用户查询参数
     * @param sorts    排序参数
     * @return 用户列表
     */
    @GetMapping("/")
    public R<List<UserSelfView>> getUserList(
            @Valid UserSpec userSpec,
            @RequestParam(required = false) String sorts
    ) {
        return R.success(userService.getListBySpec(userSpec, sorts));
    }
    
    /**
     * 获取用户分页列表
     *
     * @param pageParam 分页参数
     * @param userSpec  用户查询参数
     * @param sorts     排序字段
     * @return 用户分页列表
     */
    @GetMapping("/page")
    public R<PageResult<UserSelfView>> getUserPageList(
            @Validated PageParam pageParam,
            UserSpec userSpec,
            @RequestParam(required = false) String sorts
    ) {
        return R.success(userService.getPageListSpec(pageParam, userSpec, sorts));
    }
    
    /**
     * 获取用户详情
     *
     * @param id 用户 id
     * @return 用户详情
     */
    @GetMapping("/{id}")
    public R<UserView> getUserDetail(@PathVariable @NotNull Long id) {
        return R.success(userService.getDetailById(id));
    }
    
    /**
     * 创建用户
     *
     * @param userDto 用户参数
     * @return 用户 id
     */
    @PostMapping("/")
    public R<Long> createUser(@Valid @RequestBody UserSaveDto userDto) {
        return R.success(userService.create(userDto));
    }
    
    /**
     * 更新用户
     *
     * @param id      用户 id
     * @param userDto 用户参数
     * @return 更新结果
     */
    @PutMapping("/{id}")
    public R<Void> updateUser(@PathVariable @NotNull long id, @Valid @RequestBody UserSaveDto userDto) {
        userService.update(id, userDto);
        return R.success();
    }
    
    /**
     * 更新用户状态
     *
     * @param id                  用户 id
     * @param userUpdateStatusDto 用户状态参数
     * @return 更新结果
     */
    @PutMapping("/{id}/status")
    public R<Void> updateUserStatus(
            @PathVariable @NotNull long id,
            @Valid @RequestBody UserUpdateStatusDto userUpdateStatusDto
    ) {
        userService.updateStatus(id, userUpdateStatusDto);
        return R.success();
    }
    
    /**
     * 分配角色
     *
     * @param id                  用户 id
     * @param userAssignRolesDto 用户状态参数
     * @return 更新结果
     */
    @PutMapping("/{id}/roles")
    public R<Void> assignRoles(
            @PathVariable @NotNull long id,
            @Valid @RequestBody UserAssignRolesDto userAssignRolesDto
    ) {
        userService.assignRoles(id, userAssignRolesDto);
        return R.success();
    }
    
    /**
     * 删除用户
     *
     * @param id 用户 id
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public R<Void> deleteUser(@PathVariable @NotNull Long id) {
        userService.deleteById(id);
        return R.success();
    }

    /**
     * 获取用户角色 code 列表
     *
     * @param id 用户 id
     * @return 角色 code 列表
     */
    @GetMapping("/{id}/role-codes")
    public R<List<String>> getRoleCodesByUserId(@PathVariable @NotNull Long id) {
        return R.success(userService.getRoleCodesByUserId(id));
    }

    /**
     * 获取用户按钮权限列表
     *
     * @param id 用户 id
     * @return 按钮权限列表
     */
    @GetMapping("/{id}/button-permissions")
    public R<List<String>> getButtonPermissionsByUserId(@PathVariable @NotNull Long id) {
        return R.success(userService.getButtonPermissionsByUserId(id));
    }
}
