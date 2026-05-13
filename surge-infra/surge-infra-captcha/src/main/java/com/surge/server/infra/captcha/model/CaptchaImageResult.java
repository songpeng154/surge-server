package com.surge.server.infra.captcha.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 图形验证码结果
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CaptchaImageResult {

    /**
     * 正确答案。
     * 对于数字和字母数字验证码，答案就是验证码本身；
     * 对于计算验证码，答案是计算结果。
     */
    private String answer;

    /**
     * 是否忽略大小写。
     * 为 true 时，调用方在校验时应统一转为小写后再比较。
     */
    private boolean ignoreCase;

    /**
     * 图片字节数组
     */
    private byte[] imageBytes;

    /**
     * 图片 MIME 类型
     */
    @Builder.Default
    private String mimeType = "image/png";
}
