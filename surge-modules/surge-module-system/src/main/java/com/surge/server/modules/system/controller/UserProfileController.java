package com.surge.server.modules.system.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.surge.server.common.entity.R;
import com.surge.server.modules.system.dto.UserUpdateProfileDto;
import com.surge.server.modules.system.dto.UserView;
import com.surge.server.modules.system.model.dto.UpdatePasswordDto;
import com.surge.server.modules.system.model.vo.UserProfileView;
import com.surge.server.modules.system.service.user.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 个人用户相关接口
 *
 */
@RestController
@RequestMapping("/user-profile")
@RequiredArgsConstructor
public class UserProfileController {
    final private UserService userService;

    /**
     * 获取当前用户信息
     */
    @GetMapping("/me")
    public R<UserProfileView> getCurrentUser() {
        long userId = StpUtil.getLoginIdAsLong();
        
        UserView userinfo = userService.getDetailById(userId);

        UserProfileView profileView = new UserProfileView();
        
        profileView.setUser(userinfo);
        profileView.setPermissions(userService.getButtonPermissionsByUserId(userId));
        profileView.setMenus(userService.getMenusByUserId(userId));
        return R.success(profileView);
    }

    /**
     * 获取当前用户详情（用户信息 + 角色 + 权限 + 菜单）
     */
    @GetMapping("/detail")
    public R<UserProfileView> getCurrentUserDetail() {
        return getCurrentUser();
    }

    /**
     * 修改个人信息
     */
    @PutMapping
    public R<Void> updateProfile(@Valid @RequestBody UserUpdateProfileDto dto) {
        long userId = StpUtil.getLoginIdAsLong();
        userService.updateProfile(userId, dto);
        return R.success();
    }

    /**
     * 修改密码
     */
    @PutMapping("/password")
    public R<Void> updatePassword(@Valid @RequestBody UpdatePasswordDto dto) {
        long userId = StpUtil.getLoginIdAsLong();
        userService.updatePassword(userId, dto);
        return R.success();
    }
}
