package com.surge.server.infra.mail.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * 邮件发送模型
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MailMessage {

    /**
     * 收件人邮箱列表
     */
    @Builder.Default
    private List<String> to = new ArrayList<>();

    /**
     * 抄送邮箱列表
     */
    @Builder.Default
    private List<String> cc = new ArrayList<>();

    /**
     * 密送邮箱列表
     */
    @Builder.Default
    private List<String> bcc = new ArrayList<>();

    /**
     * 自定义发件人邮箱，不传则使用默认配置
     */
    private String from;

    /**
     * 自定义发件人名称
     */
    private String fromName;

    /**
     * 回复地址
     */
    private String replyTo;

    /**
     * 邮件主题
     */
    private String subject;

    /**
     * 邮件内容
     */
    private String content;

    /**
     * 是否为 HTML 邮件
     */
    private boolean html;

    /**
     * 附件或内联资源
     */
    @Builder.Default
    private List<MailAttachment> attachments = new ArrayList<>();
}
