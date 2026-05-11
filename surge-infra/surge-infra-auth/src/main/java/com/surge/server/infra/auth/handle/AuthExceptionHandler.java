package com.surge.server.infra.auth.handle;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.exception.NotPermissionException;
import cn.dev33.satoken.exception.NotRoleException;
import com.surge.server.common.entity.R;
import com.surge.server.common.enums.CommonCode;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
@Order(1)
public class AuthExceptionHandler {

    @ExceptionHandler(NotLoginException.class)
    public R<Void> handleNotLoginException(NotLoginException e, HttpServletRequest request) {
        log.warn("请求地址'{}',未登录或登录已过期: {}", request.getRequestURI(), e.getMessage());
        return R.error(CommonCode.UNAUTHORIZED.getCode(), "未登录或登录已过期，请重新登录");
    }

    @ExceptionHandler(NotPermissionException.class)
    public R<Void> handleNotPermissionException(NotPermissionException e, HttpServletRequest request) {
        log.warn("请求地址'{}',无操作权限: {}", request.getRequestURI(), e.getPermission());
        return R.error(CommonCode.FORBIDDEN.getCode(), "无操作权限");
    }

    @ExceptionHandler(NotRoleException.class)
    public R<Void> handleNotRoleException(NotRoleException e, HttpServletRequest request) {
        log.warn("请求地址'{}',无角色权限: {}", request.getRequestURI(), e.getRole());
        return R.error(CommonCode.FORBIDDEN.getCode(), "无角色权限");
    }
}
