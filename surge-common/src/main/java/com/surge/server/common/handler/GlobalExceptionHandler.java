package com.surge.server.common.handler;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.surge.server.common.entity.R;
import com.surge.server.common.enums.CommonCode;
import com.surge.server.common.exception.BusinessException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.babyfish.jimmer.sql.exception.SaveException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    // 使用 LinkedHashMap 是为了保证匹配有先后优先级（先 put 的先匹配）
    private static final Map<Pattern, String> JIMMER_ERROR_PATTERNS = new LinkedHashMap<>();
    
    static {
        // 处理缺失参数
        JIMMER_ERROR_PATTERNS.put(
                Pattern.compile("the property \"(\\w+)\" must be specified"),
                "参数校验失败: 缺失必需参数 [%s]"
        );
    }
    
    /**
     * 处理保存、删除存在关联数据的异常
     */
    @ExceptionHandler(SaveException.CannotDissociateTarget.class)
    public R<Void> handleCanotDissociateTargetException(
            SaveException.CannotDissociateTarget e,
            HttpServletRequest request
    ) {
        
        String uri = request.getRequestURI();
        log.error("请求地址'{}',发生业务异常,存在关联数据", uri);
        return R.error("操作失败，存在关联数据");
    }
    
    /**
     * 业务异常
     */
    @ExceptionHandler(BusinessException.class)
    public R<Void> handleBusinessException(BusinessException e, HttpServletRequest request) {
        String uri = request.getRequestURI();
        Integer code = e.getCode();
        String message = e.getMessage();
        log.error("请求地址'{}',发生业务异常", uri);
        return code == null ? R.error(message) : R.error(code, message);
    }
    
    /**
     * 请求方式不支持
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public R<Void> handleHttpRequestMethodNotSupportedException(
            HttpRequestMethodNotSupportedException e,
            HttpServletRequest request
    ) {
        String uri = request.getRequestURI();
        log.error("请求地址'{}',不支持'{}'请求", uri, e.getMethod());
        return R.error(CommonCode.METHOD_NOT_ALLOWED);
    }
    
    /**
     * 找不到路由
     */
    @ExceptionHandler(NoHandlerFoundException.class)
    public R<Void> handleNoHandlerFoundException(NoHandlerFoundException e, HttpServletRequest request) {
        String requestURI = request.getRequestURI();
        log.error("请求地址'{}'不存在.", requestURI);
        return R.error(CommonCode.NOT_FOUND.getCode(), "请求地址不存在");
    }
    
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public R<String> handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {
        Throwable cause = e.getCause();
        
        // 1. 处理 Jackson 明确抛出的类型或格式错误
        if (cause instanceof InvalidFormatException invalidFormat) {
            List<JsonMappingException.Reference> path = invalidFormat.getPath();
            if (!path.isEmpty()) {
                String fullPath = path.stream()
                        .map(JsonMappingException.Reference::getFieldName)
                        .collect(Collectors.joining("."));
                return R.error(CommonCode.VALIDATION_ERROR.getCode(), "参数校验失败：字段 [" + fullPath + "] 数据类型或格式错误");
            }
        }
        
        log.warn("请求参数解析失败 (HttpMessageNotReadableException): {}", e.getMessage());
        
        // 2. 遍历正则规则库，匹配 Jimmer 抛出的各种错误
        String message = e.getMessage();
        if (message != null) {
            for (Map.Entry<Pattern, String> entry : JIMMER_ERROR_PATTERNS.entrySet()) {
                Matcher matcher = entry.getKey().matcher(message);
                
                // 如果当前正则匹配成功
                if (matcher.find()) {
                    String fieldName = matcher.group(1); // 提取正则里的字段名
                    String errorMessage = String.format(entry.getValue(), fieldName); // 填入对应的模板
                    
                    return R.error(CommonCode.VALIDATION_ERROR.getCode(), errorMessage);
                }
            }
        }
        
        // 3. 兜底提示：所有正则都没命中时返回
        return R.error(CommonCode.VALIDATION_ERROR.getCode(), "请求参数格式错误，请检查您提交的数据！");
    }
    
    /**
     * 拦截未知的运行时异常
     */
    @ExceptionHandler(RuntimeException.class)
    public R<Void> handleRuntimeException(RuntimeException e, HttpServletRequest request) {
        String requestURI = request.getRequestURI();
        log.error("请求地址'{}',运行时发生未知异常.", requestURI, e);
        return R.error("运行时发生未知异常，请稍后重试");
    }
    
    /**
     * 系统异常
     */
    @ExceptionHandler(Exception.class)
    public R<Void> handleException(Exception e, HttpServletRequest request) {
        String requestURI = request.getRequestURI();
        log.error("请求地址'{}',发生系统异常.", requestURI, e);
        return R.error("发生系统异常，请稍后重试");
    }
    
    /**
     * servlet异常
     */
    @ExceptionHandler(ServletException.class)
    public R<Void> handleServletException(ServletException e, HttpServletRequest request) {
        log.error("请求地址'{}',发生未知异常.", request.getRequestURI(), e);
        return R.error("发生未知异常，请稍后重试");
    }
    
    /**
     * 请求路径中缺少必需的路径变量
     */
    @ExceptionHandler(MissingPathVariableException.class)
    public R<Void> handleMissingPathVariableException(MissingPathVariableException e, HttpServletRequest request) {
        String requestURI = request.getRequestURI();
        log.error("请求路径中缺少必需的路径变量'{}',发生系统异常.", requestURI);
        return R.error(String.format("请求路径中缺少必需的路径变量[%s]", e.getVariableName()));
    }
    
    /**
     * 请求参数类型不匹配
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public R<Void> handleMethodArgumentTypeMismatchException(
            MethodArgumentTypeMismatchException e,
            HttpServletRequest request
    ) {
        String requestURI = request.getRequestURI();
        log.error("请求参数类型不匹配'{}',发生系统异常.", requestURI);
        return R.error(String.format("请求参数类型不匹配，参数[%s]要求类型为：'%s'，但输入值为：'%s'", e.getName(), e.getRequiredType().getName(), e.getValue()));
    }
    
    /**
     * 处理 @RequestParam, @PathVariable, 以及Service层方法参数校验的异常
     */
    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public R<Void> handleConstraintViolationException(ConstraintViolationException e, HttpServletRequest request) {
        // 从异常中提取所有违反约束的信息，并格式化
        String errorMessage = e.getConstraintViolations().stream()
                .map(violation -> {
                    // 提取字段路径并获取最后的字段名
                    String path = violation.getPropertyPath().toString();
                    String field = path.substring(path.lastIndexOf('.') + 1);
                    // 拼接成 "字段名: 错误信息" 的格式
                    return field + ": " + violation.getMessage();
                })
                .collect(Collectors.joining("； "));
        log.warn("请求 '{} {}' 参数校验不通过. 详细信息: {}", request.getMethod(), request.getRequestURI(), errorMessage);
        return R.error(CommonCode.VALIDATION_ERROR.getCode(), errorMessage);
    }
    
    /**
     * 处理 @RequestBody 参数校验的异常
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public R<Void> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException e,
            HttpServletRequest request
    ) {
        // 从异常中提取所有字段错误，并格式化为 "字段名: 错误信息"
        String errorMessage = e.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining("； "));
        log.warn("请求 '{} {}' 参数校验不通过. 详细信息: {}", request.getMethod(), request.getRequestURI(), errorMessage);
        return R.error(CommonCode.VALIDATION_ERROR.getCode(), errorMessage);
    }
}