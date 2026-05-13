package com.surge.server.infra.captcha.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 验证码基础配置
 */
@Data
@ConfigurationProperties(prefix = "infra.captcha")
public class CaptchaProperties {

    /**
     * 默认是否忽略大小写。
     * 对字母数字验证码生效。
     */
    private boolean ignoreCase = true;
}
