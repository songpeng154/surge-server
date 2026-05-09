package com.surge.server.modules.auth.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.surge.server.common.entity.R;
import com.surge.server.modules.auth.dto.AccountLoginDto;
import com.surge.server.modules.auth.dto.LoginResultDto;
import com.surge.server.modules.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 认证中心
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    
    /**
     * 账号密码登录
     */
    @PostMapping("/login/account")
    public R<LoginResultDto> loginByAccount(@RequestBody @Valid AccountLoginDto dto) {
        return R.success(authService.loginByAccount(dto));
    }
    
    /**
     * 登出
     */
    @PostMapping("/logout")
    @SaCheckLogin
    public R<Void> logout() {
        authService.logout();
        return R.success();
    }
}
