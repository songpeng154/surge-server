package com.surge.server.common.enums;

import org.babyfish.jimmer.sql.EnumType;


/**
 * 性别
 */
@EnumType(EnumType.Strategy.NAME)
public enum Gender {
    /**
     * 男
     */
    MALE,
    /**
     * 女
     */
    FEMALE,
    /**
     * 未知
     */
    UNKNOWN;
}
