package com.surge.server.infra.captcha.utils;

import java.security.SecureRandom;

/**
 * 验证码字符生成工具
 */
public final class CaptchaCodeUtils {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final char[] NUMERIC_CHARS = "0123456789".toCharArray();
    private static final char[] ALPHA_NUMERIC_CHARS = "23456789ABCDEFGHJKLMNPQRSTUVWXYZ".toCharArray();

    private CaptchaCodeUtils() {
    }

    /**
     * 生成数字验证码
     *
     * @param length 验证码长度
     * @return 数字验证码
     */
    public static String generateNumericCode(int length) {
        return generateCode(length, NUMERIC_CHARS);
    }

    /**
     * 生成字母数字混合验证码
     *
     * @param length 验证码长度
     * @return 字母数字混合验证码
     */
    public static String generateAlphaNumericCode(int length) {
        return generateCode(length, ALPHA_NUMERIC_CHARS);
    }

    /**
     * 生成字母数字混合验证码。
     * 当忽略大小写时，统一返回小写答案，便于调用方直接保存后比较。
     *
     * @param length     验证码长度
     * @param ignoreCase 是否忽略大小写
     * @return 验证码文本
     */
    public static String generateAlphaNumericCode(int length, boolean ignoreCase) {
        String code = generateAlphaNumericCode(length);
        return ignoreCase ? code.toLowerCase() : code;
    }

    /**
     * 生成简单四则运算验证码。
     *
     * @return 算术验证码挑战
     */
    public static ArithmeticCaptcha generateArithmeticCaptcha() {
        int left = SECURE_RANDOM.nextInt(1, 10);
        int right = SECURE_RANDOM.nextInt(1, 10);
        boolean plus = SECURE_RANDOM.nextBoolean();

        if (plus) {
            return new ArithmeticCaptcha(left + " + " + right + " = ?", Integer.toString(left + right));
        }

        if (left < right) {
            int temp = left;
            left = right;
            right = temp;
        }
        return new ArithmeticCaptcha(left + " - " + right + " = ?", Integer.toString(left - right));
    }

    private static String generateCode(int length, char[] alphabet) {
        if (length <= 0) {
            throw new IllegalArgumentException("验证码长度必须大于 0");
        }

        StringBuilder builder = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            builder.append(alphabet[SECURE_RANDOM.nextInt(alphabet.length)]);
        }
        return builder.toString();
    }

    /**
     * 算术验证码内部结果
     */
    public record ArithmeticCaptcha(String expression, String answer) {
    }
}
