package com.surge.server.modules.auth.service.mail;

import com.surge.server.infra.mail.service.MailService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 认证模块邮件服务实现
 */
@Service
@RequiredArgsConstructor
public class AuthMailServiceImpl implements AuthMailService {

    private final MailService mailService;

    @Override
    public void sendLoginCode(String email, String code) {
        String content = "您的登录验证码是 " + code + "，5 分钟内有效。";
        mailService.sendText(email, "登录验证码", content);
    }
}
