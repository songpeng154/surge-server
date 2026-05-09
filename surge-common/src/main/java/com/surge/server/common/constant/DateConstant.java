package com.surge.server.common.constant;

import lombok.experimental.UtilityClass;

/**
 * 时间常量
 */
@UtilityClass
public final class DateConstant {
    /**
     * 时区
     */
    public final String DATE_TIME_ZONE = "Asia/Shanghai";
    
    /**
     * [年月日：时分秒] 格式
     */
    public final String DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm:ss";
    
    
    /**
     * [年月日] 格式
     */
    public final String DATE_PATTERN = "yyyy-MM-dd";
    
    
    /**
     * [时分秒] 格式
     */
    public final String TIME_PATTERN = "HH:mm:ss";
}
