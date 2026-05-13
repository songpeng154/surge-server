package com.surge.server.infra.mail.service;

import com.surge.server.infra.mail.model.MailAttachment;
import com.surge.server.infra.mail.model.MailMessage;

import java.util.List;

/**
 * 邮件发送服务
 */
public interface MailService {

    /**
     * 发送邮件
     *
     * @param message 邮件内容
     */
    void send(MailMessage message);

    /**
     * 发送纯文本邮件
     *
     * @param to      收件人
     * @param subject 主题
     * @param content 内容
     */
    default void sendText(String to, String subject, String content) {
        send(MailMessage.builder()
                .to(List.of(to))
                .subject(subject)
                .content(content)
                .html(false)
                .build());
    }

    /**
     * 发送 HTML 邮件
     *
     * @param to      收件人
     * @param subject 主题
     * @param content 内容
     */
    default void sendHtml(String to, String subject, String content) {
        send(MailMessage.builder()
                .to(List.of(to))
                .subject(subject)
                .content(content)
                .html(true)
                .build());
    }

    /**
     * 发送纯文本邮件给多个收件人
     *
     * @param to      收件人列表
     * @param subject 主题
     * @param content 内容
     */
    default void sendText(List<String> to, String subject, String content) {
        send(MailMessage.builder()
                .to(to)
                .subject(subject)
                .content(content)
                .html(false)
                .build());
    }

    /**
     * 发送 HTML 邮件给多个收件人
     *
     * @param to      收件人列表
     * @param subject 主题
     * @param content 内容
     */
    default void sendHtml(List<String> to, String subject, String content) {
        send(MailMessage.builder()
                .to(to)
                .subject(subject)
                .content(content)
                .html(true)
                .build());
    }

    /**
     * 发送带附件的纯文本邮件
     *
     * @param to          收件人
     * @param subject     主题
     * @param content     内容
     * @param attachments 附件列表
     */
    default void sendTextWithAttachments(String to, String subject, String content, List<MailAttachment> attachments) {
        send(MailMessage.builder()
                .to(List.of(to))
                .subject(subject)
                .content(content)
                .html(false)
                .attachments(attachments)
                .build());
    }

    /**
     * 发送带附件的 HTML 邮件
     *
     * @param to          收件人
     * @param subject     主题
     * @param content     内容
     * @param attachments 附件列表
     */
    default void sendHtmlWithAttachments(String to, String subject, String content, List<MailAttachment> attachments) {
        send(MailMessage.builder()
                .to(List.of(to))
                .subject(subject)
                .content(content)
                .html(true)
                .attachments(attachments)
                .build());
    }
}
