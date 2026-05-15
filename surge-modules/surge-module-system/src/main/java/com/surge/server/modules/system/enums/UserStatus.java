package com.surge.server.modules.system.enums;

import org.babyfish.jimmer.sql.EnumType;

/**
 * 用户状态
 */
@EnumType(EnumType.Strategy.NAME)
public enum UserStatus {
    /**
     * 禁用
     */
    DISABLED,
    /**
     * 启用
     */
    ENABLED;
}
