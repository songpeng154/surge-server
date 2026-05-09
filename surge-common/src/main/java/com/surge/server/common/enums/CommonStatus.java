package com.surge.server.common.enums;

import org.babyfish.jimmer.sql.EnumType;

@EnumType(EnumType.Strategy.NAME)
public enum CommonStatus {
    /**
     * 禁用
     */
    DISABLED,
    /**
     * 启用
     */
    ENABLED;
}
