package com.surge.server.common.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum CommonCode implements BaseCodeEnum {
    SUCCESS(200, "操作成功"),
    VALIDATION_ERROR(400, "参数校验失败"),
    UNAUTHORIZED(401, "未授权"),
    FORBIDDEN(403, "禁止访问"),
    NOT_FOUND(404, "资源不存在"),
    DATA_NOT_FOUND(404, "该数据不存在"),
    METHOD_NOT_ALLOWED(405, "方法不允许"),
    ERROR(500, "系统异常，请稍后重试");
    
    private final int code;
    private final String message;
}