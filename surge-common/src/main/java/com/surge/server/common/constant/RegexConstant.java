package com.surge.server.common.constant;

import lombok.experimental.UtilityClass;

@UtilityClass
public class RegexConstant {
    /**
     * 账号: 8-16位，仅限字母和数字 (无空格)
     */
    public static final String ACCOUNT_REGEX = "^[a-zA-Z0-9]{8,16}$";
    
    /**
     * 昵称: 8-16位，仅限字母和数字 (无空格)
     */
    public static final String NICKNAME_REGEX = "^[a-zA-Z0-9]{2,8}$";
    
    
    /**
     * 手机号: 简单的 1 开头 11 位数字
     */
    public static final String PHONE_REGEX = "^1\\d{10}$";
}
