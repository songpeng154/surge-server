package com.surge.server.modules.auth.constant;

/**
 * 认证模块缓存 key
 */
public final class AuthCacheKey {

    private AuthCacheKey() {
    }

    /**
     * 邮箱登录验证码
     */
    public static final String EMAIL_LOGIN_CODE = "auth:email:login:code:";

    /**
     * 邮箱登录验证码发送冷却
     */
    public static final String EMAIL_LOGIN_CODE_COOLDOWN = "auth:email:login:cooldown:";
}
