package com.surge.server.infra.captcha.model;

/**
 * 验证码字符模式
 */
public enum ImageCaptchaMode {
    /**
     * 数字
     */
    NUMERIC,
    /**
     * 字母数字
     */
    ALPHA_NUMERIC,
    /**
     * 简单算术题
     */
    ARITHMETIC
}
