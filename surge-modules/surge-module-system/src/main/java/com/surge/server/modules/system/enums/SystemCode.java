package com.surge.server.modules.system.enums;

import com.surge.server.common.enums.BaseCodeEnum;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 系统模块相关枚举
 */
@RequiredArgsConstructor
@Getter
public enum SystemCode implements BaseCodeEnum {
    /**
     * 10000 用户相关
     */
    USER_NOT_FOUND(10001, "无法找到该用户"),
    USER_ACCOUNT_EXISTS(10002, "账号已存在"),
    USER_EMAIL_EXISTS(10003, "邮箱已存在"),
    USER_PHONE_NUMBER_EXISTS(10004, "手机号已存在"),
    USER_ILLEGAL_ORG_ID(10005, "无法设置非法组织，ID 为: %s"),
    USER_ILLEGAL_ROLE_ID(10006, "无法设置非法角色，ID 为: %s"),
    USER_OLD_PASSWORD_ERROR(10007, "旧密码错误"),
    
    /**
     * 20000 角色相关
     */
    ROLE_NOT_FOUND(20001, "无法找到该角色"),
    ROLE_NAME_EXISTS(20002, "角色名已存在"),
    ROLE_CODE_EXISTS(20003, "角色标识已存在"),
    ROLE_ILLEGAL_USER_ID(20004, "无法设置非法用户，ID 为: %s"),
    ROLE_ILLEGAL_ORG_ID(20005, "无法设置非法组织，ID 为: %s"),
    
    /**
     * 30000 组织相关
     */
    
    ORG_NOT_FOUND(30001, "无法找到该组织"),
    ORG_NAME_EXISTS(30002, "组织名已存在"),
    ORG_CODE_EXISTS(30003, "组织标识已存在"),
    
    /**
     * 40000 权限相关
     */
    PERMISSION_NOT_FOUND(40001, "无法找到该权限"),
    
    /**
     * 50000 字典相关
     */
    DICT_NOT_FOUND(50001, "无法找到该字典"),
    DICT_NAME_EXISTS(50002, "字典名已存在"),
    DICT_CODE_EXISTS(50003, "字典标识已存在"),
    DICT_ITEM_NOT_FOUND(50004, "无法找到该字典项"),
    DICT_ITEM_LABEL_EXISTS(50005, "字典项名已存在"),
    DICT_ITEM_VALUE_EXISTS(50006, "字典项标识已存在"),
    DICT_ITEM_ILLEGAL_PARENT_DICT_ID(50007, "无法设置非法父字典项，ID 为: %s");
    
    private final int code;
    private final String message;
}
