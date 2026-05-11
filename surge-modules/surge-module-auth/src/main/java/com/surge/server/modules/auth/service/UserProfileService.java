package com.surge.server.modules.auth.service;

import com.surge.server.modules.auth.dto.UpdatePasswordDto;
import com.surge.server.modules.auth.dto.UpdateProfileDto;
import com.surge.server.modules.auth.dto.UserDetailDto;
import com.surge.server.modules.auth.dto.UserProfileDto;

public interface UserProfileService {

    /**
     * 获取当前用户信息
     *
     * @return 用户信息
     */
    UserProfileDto getCurrentUser();

    /**
     * 获取当前用户详情（用户信息 + 角色 + 权限 + 菜单）
     *
     * @return 用户详情
     */
    UserDetailDto getCurrentUserDetail();

    /**
     * 修改个人信息
     *
     * @param dto 修改参数
     */
    void updateProfile(UpdateProfileDto dto);

    /**
     * 修改密码
     *
     * @param dto 修改密码参数
     */
    void updatePassword(UpdatePasswordDto dto);
}
