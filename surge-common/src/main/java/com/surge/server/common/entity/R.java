package com.surge.server.common.entity;

import com.surge.server.common.enums.BaseCodeEnum;
import com.surge.server.common.enums.CommonCode;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Data
@NoArgsConstructor
public class R<T> implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    
    /**
     * 状态
     */
    private int code;
    /**
     * 信息
     */
    private String msg;
    /**
     * 结果
     */
    private T result;
    
    public static <T> R<T> success() {
        CommonCode success = CommonCode.SUCCESS;
        return restResult(null, success.getCode(), success.getMessage());
    }
    
    public static <T> R<T> success(BaseCodeEnum baseCodeEnum) {
        return restResult(null, baseCodeEnum.getCode(), baseCodeEnum.getMessage());
    }
    
    public static <T> R<T> success(BaseCodeEnum baseCodeEnum, T result) {
        return restResult(result, baseCodeEnum.getCode(), baseCodeEnum.getMessage());
    }
    
    public static <T> R<T> success(T result) {
        CommonCode success = CommonCode.SUCCESS;
        return restResult(result, success.getCode(), success.getMessage());
    }
    
    public static <T> R<T> success(T result, String msg) {
        return restResult(result, CommonCode.SUCCESS.getCode(), msg);
    }
    
    public static <T> R<T> error() {
        CommonCode error = CommonCode.ERROR;
        return restResult(null, error.getCode(), error.getMessage());
    }
    
    public static <T> R<T> error(CommonCode codeEnum) {
        return restResult(null, codeEnum.getCode(), codeEnum.getMessage());
    }
    
    public static <T> R<T> error(CommonCode codeEnum, T result) {
        return restResult(result, codeEnum.getCode(), codeEnum.getMessage());
    }
    
    
    public static <T> R<T> error(T result) {
        CommonCode error = CommonCode.ERROR;
        return restResult(result, error.getCode(), error.getMessage());
    }
    
    public static <T> R<T> error(int code) {
        return restResult(null, code, CommonCode.ERROR.getMessage());
    }
    
    public static <T> R<T> error(String msg) {
        return restResult(null, CommonCode.ERROR.getCode(), msg);
    }
    
    public static <T> R<T> error(int code, String msg) {
        return restResult(null, code, msg);
    }
    
    public static <T> R<T> restResult(T result, int code, String msg) {
        R<T> r = new R<>();
        r.setCode(code);
        r.setResult(result);
        r.setMsg(msg);
        return r;
    }
    
}