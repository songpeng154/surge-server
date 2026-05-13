package com.surge.server.infra.captcha.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 图形验证码渲染入参
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CaptchaRenderData {

    /**
     * 图片中实际展示的文本
     */
    private String displayText;

    /**
     * 最终用于服务端校验的答案
     */
    private String answer;

    /**
     * 是否忽略大小写
     */
    private boolean ignoreCase;

    /**
     * 图形参数
     */
    private CaptchaImageOptions options;
}
