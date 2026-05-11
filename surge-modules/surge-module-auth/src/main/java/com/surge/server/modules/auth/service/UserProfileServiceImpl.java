package com.surge.server.modules.auth.service;

import cn.dev33.satoken.stp.StpUtil;
import com.surge.server.common.exception.BusinessException;
import com.surge.server.infra.auth.config.AuthProperties;
import com.surge.server.modules.auth.dto.UpdatePasswordDto;
import com.surge.server.modules.auth.dto.UpdateProfileDto;
import com.surge.server.modules.auth.dto.UserDetailDto;
import com.surge.server.modules.auth.dto.UserProfileDto;
import com.surge.server.modules.auth.enums.AuthCode;
import com.surge.server.modules.system.dto.PermissionSelfView;
import com.surge.server.modules.system.entity.User;
import com.surge.server.modules.system.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserProfileServiceImpl implements UserProfileService {

    private final UserService userService;
    private final AuthProperties authProperties;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public UserProfileDto getCurrentUser() {
        long userId = StpUtil.getLoginIdAsLong();
        User user = userService.getUserById(userId);
        return toUserProfileDto(user);
    }

    @Override
    public UserDetailDto getCurrentUserDetail() {
        long userId = StpUtil.getLoginIdAsLong();

        // 用户信息
        UserProfileDto userProfile = getCurrentUser();

        // 角色列表
        List<String> roleCodes = userService.getRoleCodesByUserId(userId);

        // 按钮权限
        List<String> permissions = userService.getButtonPermissionsByUserId(userId);

        // 菜单树
        List<PermissionSelfView> menus = userService.getMenusByUserId(userId, PermissionSelfView.class);

        UserDetailDto detail = new UserDetailDto();
        detail.setUser(userProfile);
        detail.setRoleCodes(roleCodes);
        detail.setPermissions(permissions);
        detail.setMenus(menuTree);
        return detail;
    }

    @Override
    public void updateProfile(UpdateProfileDto dto) {
        long userId = StpUtil.getLoginIdAsLong();
        
        userService.updateProfile(userId, dto);
    }

    @Override
    public void updatePassword(UpdatePasswordDto dto) {
        long userId = StpUtil.getLoginIdAsLong();
        User user = userService.getUserById(userId);

        // 验证旧密码
        boolean passwordMatch = authProperties.isPasswordEncrypt()
                ? passwordEncoder.matches(dto.getOldPassword(), user.password())
                : dto.getOldPassword().equals(user.password());
        if (!passwordMatch)
            throw new BusinessException(AuthCode.ACCOUNT_OR_PASSWORD_ERROR);

        // 更新新密码
        String newPassword = authProperties.isPasswordEncrypt()
                ? passwordEncoder.encode(dto.getNewPassword())
                : dto.getNewPassword();
        userService.updatePassword(userId, newPassword);
    }
}
