package com.surge.server.infra.captcha.service;

import com.surge.server.infra.captcha.model.CaptchaImageOptions;
import com.surge.server.infra.captcha.model.CaptchaImageResult;
import com.surge.server.infra.captcha.model.ImageCaptchaMode;

/**
 * 验证码服务
 */
public interface CaptchaService {

    /**
     * 生成数字验证码
     *
     * @param length 验证码长度
     * @return 数字验证码
     */
    String generateNumericCode(int length);

    /**
     * 生成字母数字混合验证码
     *
     * @param length 验证码长度
     * @return 字母数字混合验证码
     */
    String generateAlphaNumericCode(int length);

    /**
     * 生成字母数字混合验证码
     *
     * @param length     验证码长度
     * @param ignoreCase 是否忽略大小写
     * @return 字母数字混合验证码
     */
    String generateAlphaNumericCode(int length, boolean ignoreCase);

    /**
     * 生成数字图形验证码
     *
     * @param length 验证码长度
     * @return 图形验证码结果
     */
    CaptchaImageResult generateNumericImageCaptcha(int length);

    /**
     * 生成字母数字图形验证码
     *
     * @param length 验证码长度
     * @return 图形验证码结果
     */
    CaptchaImageResult generateAlphaNumericImageCaptcha(int length);

    /**
     * 生成字母数字图形验证码
     *
     * @param length     验证码长度
     * @param ignoreCase 是否忽略大小写
     * @return 图形验证码结果
     */
    CaptchaImageResult generateAlphaNumericImageCaptcha(int length, boolean ignoreCase);

    /**
     * 生成算术图形验证码
     *
     * @return 图形验证码结果
     */
    CaptchaImageResult generateArithmeticImageCaptcha();

    /**
     * 生成自定义图形验证码
     *
     * @param options 图片参数
     * @return 图形验证码结果
     */
    CaptchaImageResult generateImageCaptcha(CaptchaImageOptions options);
}
