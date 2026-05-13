package com.surge.server.infra.mail.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 邮件附件或内联资源
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MailAttachment {

    /**
     * 文件名
     */
    private String fileName;

    /**
     * 文件内容
     */
    private byte[] content;

    /**
     * 内容类型，例如 image/png、application/pdf
     */
    private String contentType;

    /**
     * 是否作为内联资源
     */
    private boolean inline;

    /**
     * 内联资源标识，HTML 中可通过 cid 引用
     */
    private String contentId;
}
