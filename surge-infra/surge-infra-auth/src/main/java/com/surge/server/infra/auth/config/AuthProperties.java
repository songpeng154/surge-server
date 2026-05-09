package com.surge.server.infra.auth.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * auth 外部化配置映射类
 */
@Data
@Component
@ConfigurationProperties(prefix = "infra.auth")
public class AuthProperties {
    /**
     * 白名单
     */
    private List<String> whitelist;

    /**
     * 是否启用密码加密
     */
    private boolean passwordEncrypt = false;
}
