package com.surge.server.infra.auth.config;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import java.util.List;

/**
 * auth 外部化配置映射类
 */
@Data
@Component
@Validated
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

    /**
     * 管理员重置用户密码时使用的默认密码
     */
    @NotBlank
    private String userDefaultPassword;
}
