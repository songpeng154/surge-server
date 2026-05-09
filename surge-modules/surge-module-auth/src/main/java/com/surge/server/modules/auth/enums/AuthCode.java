package com.surge.server.modules.auth.enums;

import com.surge.server.common.enums.BaseCodeEnum;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum AuthCode implements BaseCodeEnum {

    ACCOUNT_OR_PASSWORD_ERROR(60001, "账号或密码错误"),
    ACCOUNT_DISABLED(60002, "账号已被禁用");

    private final int code;
    private final String message;
}
