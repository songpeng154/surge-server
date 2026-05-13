package com.surge.server.modules.auth.service.auth;

import com.surge.server.modules.auth.model.dto.AccountLoginDto;
import com.surge.server.modules.auth.model.dto.EmailCodeLoginDto;
import com.surge.server.modules.auth.model.dto.EmailLoginDto;
import com.surge.server.modules.auth.model.dto.SendEmailLoginCodeDto;

public interface AuthService {

    /**
     * 账号密码登录
     */
    String loginByAccount(AccountLoginDto dto);

    /**
     * 邮箱密码登录
     */
    String loginByEmail(EmailLoginDto dto);

    /**
     * 发送邮箱登录验证码
     */
    void sendEmailLoginCode(SendEmailLoginCodeDto dto);

    /**
     * 邮箱验证码登录
     */
    String loginByEmailCode(EmailCodeLoginDto dto);

    /**
     * 登出
     */
    void logout();
}
