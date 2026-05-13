package com.surge.server.modules.auth.enums;

import com.surge.server.common.enums.BaseCodeEnum;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum AuthCode implements BaseCodeEnum {

    ACCOUNT_OR_PASSWORD_ERROR(60001, "账号或密码错误"),
    ACCOUNT_DISABLED(60002, "账号已被禁用"),
    EMAIL_CODE_ERROR(60003, "邮箱验证码错误"),
    EMAIL_CODE_SEND_TOO_FREQUENT(60004, "验证码发送过于频繁，请稍后再试"),
    EMAIL_NOT_REGISTERED(60005, "邮箱未绑定用户");

    private final int code;
    private final String message;
}
