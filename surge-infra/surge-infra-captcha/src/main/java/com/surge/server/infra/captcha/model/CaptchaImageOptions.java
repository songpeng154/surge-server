package com.surge.server.infra.captcha.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 图形验证码生成参数
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CaptchaImageOptions {

    /**
     * 图片宽度
     */
    @Builder.Default
    private int width = 160;

    /**
     * 图片高度
     */
    @Builder.Default
    private int height = 56;

    /**
     * 验证码长度
     */
    @Builder.Default
    private int length = 4;

    /**
     * 图形验证码类型
     */
    @Builder.Default
    private ImageCaptchaMode mode = ImageCaptchaMode.ALPHA_NUMERIC;

    /**
     * 是否忽略大小写，仅对字母数字验证码有效。
     * 为空时使用全局配置。
     */
    private Boolean ignoreCase;
}
