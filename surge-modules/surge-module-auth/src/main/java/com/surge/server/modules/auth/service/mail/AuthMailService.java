package com.surge.server.modules.auth.service.mail;

/**
 * 认证模块邮件服务
 */
public interface AuthMailService {

    /**
     * 发送邮箱登录验证码
     *
     * @param email 邮箱
     * @param code  验证码
     */
    void sendLoginCode(String email, String code);
}
