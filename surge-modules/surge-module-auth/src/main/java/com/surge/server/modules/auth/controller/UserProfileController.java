package com.surge.server.modules.auth.controller;

import com.surge.server.common.entity.R;
import com.surge.server.modules.auth.dto.UpdatePasswordDto;
import com.surge.server.modules.auth.dto.UpdateProfileDto;
import com.surge.server.modules.auth.dto.UserDetailDto;
import com.surge.server.modules.auth.dto.UserProfileDto;
import com.surge.server.modules.auth.service.UserProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user-profile")
@RequiredArgsConstructor
public class UserProfileController {
    private final UserProfileService userProfileService;

    /**
     * 获取当前用户信息
     */
    @GetMapping("/me")
    public R<UserProfileDto> getCurrentUser() {
        return R.success(userProfileService.getCurrentUser());
    }

    /**
     * 获取当前用户详情（用户信息 + 角色 + 权限 + 菜单）
     */
    @GetMapping("/detail")
    public R<UserDetailDto> getCurrentUserDetail() {
        return R.success(userProfileService.getCurrentUserDetail());
    }

    /**
     * 修改个人信息
     */
    @PutMapping
    public R<Void> updateProfile(@Valid @RequestBody UpdateProfileDto dto) {
        userProfileService.updateProfile(dto);
        return R.success();
    }

    /**
     * 修改密码
     */
    @PutMapping("/password")
    public R<Void> updatePassword(@Valid @RequestBody UpdatePasswordDto dto) {
        userProfileService.updatePassword(dto);
        return R.success();
    }
}
