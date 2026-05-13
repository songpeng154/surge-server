package com.surge.server.modules.auth.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.surge.server.common.entity.R;
import com.surge.server.modules.auth.model.dto.AccountLoginDto;
import com.surge.server.modules.auth.model.dto.EmailCodeLoginDto;
import com.surge.server.modules.auth.model.dto.EmailLoginDto;
import com.surge.server.modules.auth.model.dto.SendEmailLoginCodeDto;
import com.surge.server.modules.auth.service.auth.AuthService;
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
     * @param dto 登录信息
     * @return token
     */
    @PostMapping("/login/account")
    public R<String> loginByAccount(@RequestBody @Valid AccountLoginDto dto) {
        return R.success(authService.loginByAccount(dto));
    }
    
    
    /**
     * 邮箱登录
     * @param dto 登录信息
     * @return token
     */
    @PostMapping("/login/email")
    public R<String> loginByEmail(@RequestBody @Valid EmailLoginDto dto) {
        return R.success(authService.loginByEmail(dto));
    }

    /**
     * 发送邮箱登录验证码
     *
     * @param dto 邮箱参数
     */
    @PostMapping("/login/email/code/send")
    public R<Void> sendEmailLoginCode(@RequestBody @Valid SendEmailLoginCodeDto dto) {
        authService.sendEmailLoginCode(dto);
        return R.success();
    }

    /**
     * 邮箱验证码登录
     *
     * @param dto 登录信息
     * @return token
     */
    @PostMapping("/login/email/code")
    public R<String> loginByEmailCode(@RequestBody @Valid EmailCodeLoginDto dto) {
        return R.success(authService.loginByEmailCode(dto));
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
