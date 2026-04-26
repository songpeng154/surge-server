package com.surge.server.infra.redis.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.time.Duration;

/**
 * Redis 外部化配置映射类
 * <p>
 * 在 application.yaml 中通过 redis.config 前缀进行配置
 */
@Data
@Component
@ConfigurationProperties(prefix = "redis.config")
public class RedisProperties {

    /**
     * 过期时间配置 (TTL)
     */
    private Ttl ttl = new Ttl();

    /**
     * 分布式锁配置
     */
    private Lock lock = new Lock();

    @Data
    public static class Ttl {
        /**
         * 短期缓存 (默认 5 分钟)
         */
        private Duration shortTime = Duration.ofMinutes(5);

        /**
         * 小时级缓存 (默认 1 小时)
         */
        private Duration hour = Duration.ofHours(1);

        /**
         * 天级缓存 (默认 1 天)
         */
        private Duration day = Duration.ofDays(1);
    }

    @Data
    public static class Lock {
        /**
         * 获取锁的最大等待时间 (秒)
         */
        private long waitTime = 5;

        /**
         * 锁的过期租赁时间 (秒)
         */
        private long leaseTime = 10;
    }
}
