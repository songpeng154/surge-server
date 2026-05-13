package com.surge.server.infra.mail.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 邮件基础配置
 */
@Data
@ConfigurationProperties(prefix = "infra.mail")
public class MailProperties {

    /**
     * 是否启用邮件能力
     */
    private boolean enabled = true;

    /**
     * 默认发件人邮箱
     */
    private String from;

    /**
     * 默认发件人名称
     */
    private String fromName;

    /**
     * 默认编码
     */
    private String defaultEncoding = "UTF-8";
}
