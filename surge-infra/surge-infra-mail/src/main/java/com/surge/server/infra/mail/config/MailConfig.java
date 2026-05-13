package com.surge.server.infra.mail.config;

import com.surge.server.infra.mail.service.MailService;
import com.surge.server.infra.mail.service.SmtpMailServiceImpl;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;

@Configuration
@EnableConfigurationProperties(MailProperties.class)
public class MailConfig {

    @Bean
    @ConditionalOnBean(JavaMailSender.class)
    @ConditionalOnMissingBean(MailService.class)
    @ConditionalOnProperty(prefix = "infra.mail", name = "enabled", havingValue = "true", matchIfMissing = true)
    public MailService mailService(JavaMailSender javaMailSender, MailProperties mailProperties) {
        return new SmtpMailServiceImpl(javaMailSender, mailProperties);
    }
}
