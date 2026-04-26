package com.surge.server.common.exception;

import com.surge.server.common.enums.BaseCodeEnum;
import com.surge.server.common.enums.CommonCode;
import lombok.Getter;

import java.io.Serial;

/**
 * 业务异常
 */
@Getter
public final class BusinessException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 1L;
    
    private final int code;
    
    public BusinessException(BaseCodeEnum baseCodeEnum) {
        super(baseCodeEnum.getMessage());
        this.code = baseCodeEnum.getCode();
    }
    
    public BusinessException(BaseCodeEnum baseCodeEnum, Object... args) {
        super(String.format(baseCodeEnum.getMessage(), args));
        this.code = baseCodeEnum.getCode();
    }
    
    public BusinessException(String message) {
        super(message);
        this.code = CommonCode.ERROR.getCode();
    }
}