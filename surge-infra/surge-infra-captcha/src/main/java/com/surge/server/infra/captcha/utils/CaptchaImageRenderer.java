package com.surge.server.infra.captcha.utils;

import com.surge.server.infra.captcha.model.CaptchaImageOptions;
import com.surge.server.infra.captcha.model.CaptchaRenderData;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.SecureRandom;

/**
 * 图形验证码绘制器
 */
public final class CaptchaImageRenderer {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private CaptchaImageRenderer() {
    }

    /**
     * 将验证码文本绘制为图片
     *
     * @param renderData 渲染数据
     * @return 图片字节数组
     */
    public static byte[] render(CaptchaRenderData renderData) {
        validate(renderData);
        String displayText = renderData.getDisplayText();
        CaptchaImageOptions options = renderData.getOptions();

        BufferedImage image = new BufferedImage(options.getWidth(), options.getHeight(), BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = image.createGraphics();
        try {
            enableQualityRendering(graphics);
            drawBackground(graphics, options);
            drawDecoration(graphics, options);
            drawCode(graphics, options, displayText);
        } finally {
            graphics.dispose();
        }
        return writeImage(image);
    }

    private static void validate(CaptchaRenderData renderData) {
        if (renderData == null) {
            throw new IllegalArgumentException("图形验证码渲染参数不能为空");
        }

        String displayText = renderData.getDisplayText();
        String answer = renderData.getAnswer();
        CaptchaImageOptions options = renderData.getOptions();
        if (displayText == null || displayText.isBlank()) {
            throw new IllegalArgumentException("验证码展示文本不能为空");
        }
        if (answer == null || answer.isBlank()) {
            throw new IllegalArgumentException("验证码答案不能为空");
        }
        if (options == null) {
            throw new IllegalArgumentException("图形验证码参数不能为空");
        }
        if (options.getWidth() < 100) {
            throw new IllegalArgumentException("图形验证码宽度不能小于 100");
        }
        if (options.getHeight() < 36) {
            throw new IllegalArgumentException("图形验证码高度不能小于 36");
        }
    }

    private static void enableQualityRendering(Graphics2D graphics) {
        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        graphics.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
    }

    /**
     * 使用浅灰背景和细边框，保持简洁的视觉风格。
     */
    private static void drawBackground(Graphics2D graphics, CaptchaImageOptions options) {
        graphics.setColor(new Color(248, 250, 252));
        graphics.fillRoundRect(0, 0, options.getWidth(), options.getHeight(), 14, 14);

        graphics.setColor(new Color(226, 232, 240));
        graphics.setStroke(new BasicStroke(1f));
        graphics.drawRoundRect(0, 0, options.getWidth() - 1, options.getHeight() - 1, 14, 14);
    }

    /**
     * 保留少量干扰元素，尽量避免传统验证码那种噪点过多的风格。
     */
    private static void drawDecoration(Graphics2D graphics, CaptchaImageOptions options) {
        graphics.setStroke(new BasicStroke(1.2f));
        for (int i = 0; i < 2; i++) {
            graphics.setColor(new Color(203, 213, 225, 140));
            int y1 = SECURE_RANDOM.nextInt(options.getHeight());
            int y2 = SECURE_RANDOM.nextInt(options.getHeight());
            graphics.drawLine(10, y1, options.getWidth() - 10, y2);
        }

        for (int i = 0; i < 12; i++) {
            graphics.setColor(new Color(148, 163, 184, 90));
            int x = SECURE_RANDOM.nextInt(options.getWidth());
            int y = SECURE_RANDOM.nextInt(options.getHeight());
            graphics.fillOval(x, y, 2, 2);
        }
    }

    private static void drawCode(Graphics2D graphics, CaptchaImageOptions options, String displayText) {
        int length = displayText.length();
        int fontSize = Math.max(24, options.getHeight() - 18);
        int cellWidth = options.getWidth() / length;

        for (int i = 0; i < length; i++) {
            char c = displayText.charAt(i);
            Font font = new Font(Font.SANS_SERIF, Font.BOLD, fontSize + SECURE_RANDOM.nextInt(3));
            graphics.setFont(font);
            graphics.setColor(pickForegroundColor());

            FontMetrics metrics = graphics.getFontMetrics();
            int charWidth = metrics.charWidth(c);
            int x = i * cellWidth + (cellWidth - charWidth) / 2;
            int y = options.getHeight() / 2 + metrics.getAscent() / 2 - 4;

            AffineTransform oldTransform = graphics.getTransform();
            double angle = Math.toRadians(SECURE_RANDOM.nextInt(-12, 13));
            graphics.rotate(angle, x + charWidth / 2.0, y - metrics.getAscent() / 2.0);
            graphics.drawString(String.valueOf(c), x, y);
            graphics.setTransform(oldTransform);
        }
    }

    private static Color pickForegroundColor() {
        Color[] palette = {
                new Color(30, 41, 59),
                new Color(15, 23, 42),
                new Color(51, 65, 85),
                new Color(71, 85, 105)
        };
        return palette[SECURE_RANDOM.nextInt(palette.length)];
    }

    private static byte[] writeImage(BufferedImage image) {
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            ImageIO.write(image, "png", outputStream);
            return outputStream.toByteArray();
        } catch (IOException e) {
            throw new IllegalStateException("图形验证码生成失败", e);
        }
    }
}
