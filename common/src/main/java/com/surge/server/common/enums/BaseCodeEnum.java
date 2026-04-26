package com.surge.server.common.enums;

import java.util.Arrays;
import java.util.Optional;

public interface BaseCodeEnum {
    /**
     * 根据code获取枚举实例
     *
     * @param enumClass 枚举类
     * @param code      枚举code
     * @param <T>       枚举类型
     * @return 枚举实例
     */
    static <T extends Enum<T> & BaseCodeEnum> Optional<T> fromCode(Class<T> enumClass, int code) {
        return Arrays.stream(enumClass.getEnumConstants()).filter(e -> e.getCode() == code).findFirst();
    }
    
    /**
     * 根据code获取枚举message
     *
     * @param enumClass 枚举类
     * @param code      枚举code
     * @param <T>       枚举类型
     * @return 枚举 message,不存在则返回 null
     */
    static <T extends Enum<T> & BaseCodeEnum> String getMessageByCode(Class<T> enumClass, int code) {
        return fromCode(enumClass, code).map(BaseCodeEnum::getMessage).orElse(null);
    }
    
    int getCode();
    
    String getMessage();
}