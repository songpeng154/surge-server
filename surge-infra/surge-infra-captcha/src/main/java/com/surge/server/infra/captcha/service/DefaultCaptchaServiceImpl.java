package com.surge.server.infra.captcha.service;

import com.surge.server.infra.captcha.config.CaptchaProperties;
import com.surge.server.infra.captcha.model.CaptchaImageOptions;
import com.surge.server.infra.captcha.model.CaptchaImageResult;
import com.surge.server.infra.captcha.model.CaptchaRenderData;
import com.surge.server.infra.captcha.model.ImageCaptchaMode;
import com.surge.server.infra.captcha.utils.CaptchaCodeUtils;
import com.surge.server.infra.captcha.utils.CaptchaImageRenderer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 默认验证码服务实现
 */
@Service
@RequiredArgsConstructor
public class DefaultCaptchaServiceImpl implements CaptchaService {

    private final CaptchaProperties captchaProperties;

    @Override
    public String generateNumericCode(int length) {
        return CaptchaCodeUtils.generateNumericCode(length);
    }

    @Override
    public String generateAlphaNumericCode(int length) {
        return generateAlphaNumericCode(length, captchaProperties.isIgnoreCase());
    }

    @Override
    public String generateAlphaNumericCode(int length, boolean ignoreCase) {
        return CaptchaCodeUtils.generateAlphaNumericCode(length, ignoreCase);
    }

    @Override
    public CaptchaImageResult generateNumericImageCaptcha(int length) {
        return generateImageCaptcha(
                CaptchaImageOptions.builder()
                        .mode(ImageCaptchaMode.NUMERIC)
                        .length(length)
                        .build()
        );
    }

    @Override
    public CaptchaImageResult generateAlphaNumericImageCaptcha(int length) {
        return generateImageCaptcha(
                CaptchaImageOptions.builder()
                        .mode(ImageCaptchaMode.ALPHA_NUMERIC)
                        .length(length)
                        .build()
        );
    }

    @Override
    public CaptchaImageResult generateAlphaNumericImageCaptcha(int length, boolean ignoreCase) {
        return generateImageCaptcha(
                CaptchaImageOptions.builder()
                        .mode(ImageCaptchaMode.ALPHA_NUMERIC)
                        .length(length)
                        .ignoreCase(ignoreCase)
                        .build()
        );
    }

    @Override
    public CaptchaImageResult generateArithmeticImageCaptcha() {
        return generateImageCaptcha(
                CaptchaImageOptions.builder()
                        .mode(ImageCaptchaMode.ARITHMETIC)
                        .build()
        );
    }

    @Override
    public CaptchaImageResult generateImageCaptcha(CaptchaImageOptions options) {
        validateOptions(options);

        CaptchaRenderData renderData = buildRenderData(options);
        byte[] imageBytes = CaptchaImageRenderer.render(renderData);
        return CaptchaImageResult.builder()
                .answer(renderData.getAnswer())
                .ignoreCase(renderData.isIgnoreCase())
                .imageBytes(imageBytes)
                .build();
    }

    private void validateOptions(CaptchaImageOptions options) {
        if (options == null) {
            throw new IllegalArgumentException("图形验证码参数不能为空");
        }
        if (options.getWidth() < 100) {
            throw new IllegalArgumentException("图形验证码宽度不能小于 100");
        }
        if (options.getHeight() < 36) {
            throw new IllegalArgumentException("图形验证码高度不能小于 36");
        }
        if (options.getMode() != ImageCaptchaMode.ARITHMETIC && options.getLength() <= 0) {
            throw new IllegalArgumentException("图形验证码长度必须大于 0");
        }
    }

    private boolean resolveIgnoreCase(Boolean localIgnoreCase) {
        return localIgnoreCase != null ? localIgnoreCase : captchaProperties.isIgnoreCase();
    }

    private CaptchaRenderData buildRenderData(CaptchaImageOptions options) {
        return switch (options.getMode()) {
            case NUMERIC -> buildNumericRenderData(options);
            case ALPHA_NUMERIC -> buildAlphaNumericRenderData(options);
            case ARITHMETIC -> buildArithmeticRenderData(options);
        };
    }

    private CaptchaRenderData buildNumericRenderData(CaptchaImageOptions options) {
        String answer = generateNumericCode(options.getLength());
        return CaptchaRenderData.builder()
                .displayText(answer)
                .answer(answer)
                .ignoreCase(false)
                .options(options)
                .build();
    }

    private CaptchaRenderData buildAlphaNumericRenderData(CaptchaImageOptions options) {
        boolean ignoreCase = resolveIgnoreCase(options.getIgnoreCase());
        String answer = CaptchaCodeUtils.generateAlphaNumericCode(options.getLength(), ignoreCase);
        return CaptchaRenderData.builder()
                .displayText(answer)
                .answer(answer)
                .ignoreCase(ignoreCase)
                .options(copyOptionsWithIgnoreCase(options, ignoreCase))
                .build();
    }

    private CaptchaRenderData buildArithmeticRenderData(CaptchaImageOptions options) {
        CaptchaCodeUtils.ArithmeticCaptcha arithmeticCaptcha = CaptchaCodeUtils.generateArithmeticCaptcha();
        return CaptchaRenderData.builder()
                .displayText(arithmeticCaptcha.expression())
                .answer(arithmeticCaptcha.answer())
                .ignoreCase(false)
                .options(options)
                .build();
    }

    private CaptchaImageOptions copyOptionsWithIgnoreCase(CaptchaImageOptions options, boolean ignoreCase) {
        return CaptchaImageOptions.builder()
                .width(options.getWidth())
                .height(options.getHeight())
                .length(options.getLength())
                .mode(options.getMode())
                .ignoreCase(ignoreCase)
                .build();
    }
}
