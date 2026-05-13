package com.surge.server.infra.mail.service;

import com.surge.server.infra.mail.config.MailProperties;
import com.surge.server.infra.mail.model.MailAttachment;
import com.surge.server.infra.mail.model.MailMessage;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.util.StringUtils;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 基于 SMTP 的邮件发送实现
 */
@Slf4j
@RequiredArgsConstructor
public class SmtpMailServiceImpl implements MailService {

    private final JavaMailSender javaMailSender;
    private final MailProperties mailProperties;

    @Override
    public void send(MailMessage message) {
        validateMailEnabled();
        validateMessage(message);

        try {
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, hasAttachments(message), mailProperties.getDefaultEncoding());
            setFrom(helper, message);
            applyRecipients(helper, message);
            applyReplyTo(helper, message);
            helper.setSubject(message.getSubject().trim());
            helper.setText(message.getContent(), message.isHtml());
            addAttachments(helper, message);
            javaMailSender.send(mimeMessage);

            log.info("邮件发送成功, 收件人: {}, 主题: {}, html: {}, 附件数: {}",
                    joinRecipients(message.getTo()),
                    message.getSubject(),
                    message.isHtml(),
                    message.getAttachments().size());
        } catch (Exception e) {
            log.error("邮件发送失败, 收件人: {}, 主题: {}", joinRecipients(message.getTo()), message.getSubject(), e);
            throw new IllegalStateException("邮件发送失败", e);
        }
    }

    /**
     * 校验邮件功能是否启用，以及是否完成基础发件人配置。
     */
    private void validateMailEnabled() {
        if (!mailProperties.isEnabled()) {
            throw new IllegalStateException("邮件功能未启用");
        }
        if (!StringUtils.hasText(mailProperties.getFrom())) {
            throw new IllegalStateException("未配置默认发件人邮箱");
        }
    }

    /**
     * 校验发件请求的关键字段，避免将参数问题交给底层邮件组件。
     */
    private void validateMessage(MailMessage message) {
        if (message == null) {
            throw new IllegalArgumentException("邮件内容不能为空");
        }
        if (isAllRecipientsEmpty(message)) {
            throw new IllegalArgumentException("至少需要一个收件人");
        }
        if (!StringUtils.hasText(message.getSubject())) {
            throw new IllegalArgumentException("邮件主题不能为空");
        }
        if (!StringUtils.hasText(message.getContent())) {
            throw new IllegalArgumentException("邮件内容不能为空");
        }
        for (MailAttachment attachment : message.getAttachments()) {
            validateAttachment(attachment);
        }
    }

    private void setFrom(MimeMessageHelper helper, MailMessage message) throws jakarta.mail.MessagingException, UnsupportedEncodingException {
        String from = StringUtils.hasText(message.getFrom()) ? message.getFrom() : mailProperties.getFrom();
        String fromName = StringUtils.hasText(message.getFromName()) ? message.getFromName() : mailProperties.getFromName();
        if (StringUtils.hasText(fromName)) {
            helper.setFrom(from, fromName);
            return;
        }
        helper.setFrom(from);
    }

    private void applyRecipients(MimeMessageHelper helper, MailMessage message) throws jakarta.mail.MessagingException {
        if (!message.getTo().isEmpty()) {
            helper.setTo(toArray(message.getTo()));
        }
        if (!message.getCc().isEmpty()) {
            helper.setCc(toArray(message.getCc()));
        }
        if (!message.getBcc().isEmpty()) {
            helper.setBcc(toArray(message.getBcc()));
        }
    }

    private void applyReplyTo(MimeMessageHelper helper, MailMessage message) throws jakarta.mail.MessagingException {
        if (StringUtils.hasText(message.getReplyTo())) {
            helper.setReplyTo(message.getReplyTo().trim());
        }
    }

    private void addAttachments(MimeMessageHelper helper, MailMessage message) throws jakarta.mail.MessagingException {
        for (MailAttachment attachment : message.getAttachments()) {
            ByteArrayResource resource = new ByteArrayResource(attachment.getContent());
            if (attachment.isInline()) {
                helper.addInline(attachment.getContentId(), resource, attachment.getContentType());
                continue;
            }
            if (StringUtils.hasText(attachment.getContentType())) {
                helper.addAttachment(attachment.getFileName(), resource, attachment.getContentType());
                continue;
            }
            helper.addAttachment(attachment.getFileName(), resource);
        }
    }

    private boolean hasAttachments(MailMessage message) {
        return !message.getAttachments().isEmpty();
    }

    private boolean isAllRecipientsEmpty(MailMessage message) {
        return message.getTo().isEmpty() && message.getCc().isEmpty() && message.getBcc().isEmpty();
    }

    private void validateAttachment(MailAttachment attachment) {
        if (attachment == null) {
            throw new IllegalArgumentException("附件不能为空");
        }
        if (!StringUtils.hasText(attachment.getFileName())) {
            throw new IllegalArgumentException("附件文件名不能为空");
        }
        if (attachment.getContent() == null || attachment.getContent().length == 0) {
            throw new IllegalArgumentException("附件内容不能为空");
        }
        if (attachment.isInline() && !StringUtils.hasText(attachment.getContentId())) {
            throw new IllegalArgumentException("内联资源必须提供 contentId");
        }
    }

    private String[] toArray(List<String> recipients) {
        List<String> normalizedRecipients = new ArrayList<>();
        for (String recipient : recipients) {
            if (StringUtils.hasText(recipient)) {
                normalizedRecipients.add(recipient.trim());
            }
        }
        return normalizedRecipients.toArray(String[]::new);
    }

    private String joinRecipients(List<String> recipients) {
        return recipients.stream()
                .filter(StringUtils::hasText)
                .map(String::trim)
                .filter(Objects::nonNull)
                .reduce((left, right) -> left + "," + right)
                .orElse("");
    }
}
