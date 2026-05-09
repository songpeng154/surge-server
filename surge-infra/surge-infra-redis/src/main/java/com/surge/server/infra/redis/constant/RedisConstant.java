package com.surge.server.infra.redis.constant;

import java.time.Duration;

/**
 * Redis 相关常量 TODO: 配置到 application.yml 里
 */
public interface RedisConstant {

    /**
     * 默认过期时间：1小时
     */
    Duration TTL_1H = Duration.ofHours(1);

    /**
     * 默认过期时间：1天
     */
    Duration TTL_1D = Duration.ofDays(1);

    /**
     * 极短过期时间：5分钟 (常用于验证码或防穿透空值)
     */
    Duration TTL_5M = Duration.ofMinutes(5);

    /**
     * 分布式锁默认等待时间
     */
    long LOCK_WAIT_TIME = 5;

    /**
     * 分布式锁默认租赁时间
     */
    long LOCK_LEASE_TIME = 10;
}
