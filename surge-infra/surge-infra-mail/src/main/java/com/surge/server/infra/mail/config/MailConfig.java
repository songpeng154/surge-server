package com.surge.server.infra.mail.config;

import com.surge.server.infra.mail.service.MailService;
import com.surge.server.infra.mail.service.SmtpMailServiceImpl;
import org.springframework.beans.factory.SmartInitializingSingleton;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.util.StringUtils;

@Configuration
@EnableConfigurationProperties(MailProperties.class)
public class MailConfig {

    @Bean
    @ConditionalOnMissingBean(MailService.class)
    public MailService mailService(JavaMailSender javaMailSender, MailProperties mailProperties) {
        return new SmtpMailServiceImpl(javaMailSender, mailProperties);
    }

    /**
     * 邮件能力属于基础设施，只要引入模块就要求配置完整。
     * 缺少发件人或 spring.mail 配置时，启动阶段直接 fail fast。
     */
    @Bean
    public SmartInitializingSingleton mailConfigurationValidator(
            JavaMailSender javaMailSender,
            MailProperties mailProperties
    ) {
        return () -> {
            if (!StringUtils.hasText(mailProperties.getFrom())) {
                throw new IllegalStateException("未配置 infra.mail.from");
            }
            // 强制触发依赖检查，确保 JavaMailSender 已正确装配
            javaMailSender.createMimeMessage();
        };
    }
}
