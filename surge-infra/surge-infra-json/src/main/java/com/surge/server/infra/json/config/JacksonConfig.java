package com.surge.server.infra.json.config;

import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.surge.server.common.constant.DateConstant;
import com.surge.server.infra.json.serializer.SerializerModifier;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Jackson 配置
 */
@Slf4j
@Configuration
public class JacksonConfig {
    @Bean
    public Jackson2ObjectMapperBuilderCustomizer customizer() {
        System.out.println("加载了序列");
        return builder -> {
            builder.postConfigurer(objectMapper -> {
                // 注册自定义的序列化修改器
                objectMapper.setSerializerFactory(objectMapper.getSerializerFactory().withSerializerModifier(new SerializerModifier()));
                
                // 配置 Jackson 对枚举类型 (Enum) 的强制类型转换 (Coercion) 规则。
                // 作用：当遇到目标类型是枚举 (LogicalType.Enum)，且前端传入的是空字符串 "" (CoercionInputShape.EmptyString) 时，
                // 执行的动作是将其当作 null 处理 (CoercionAction.AsNull)。
                // 目的：防止前端传 "" 导致系统抛出 InvalidFormatException (Cannot coerce empty String to Enum) 异常。
                // objectMapper.coercionConfigFor(LogicalType.Enum)
                //         .setCoercion(CoercionInputShape.EmptyString, CoercionAction.AsNull);
            });
            
            // 在反序列化时，忽略在JSON字符串中存在但Java对象实际没有的属性，防止报错
            builder.failOnUnknownProperties(false);
            
            builder.serializerByType(BigInteger.class, ToStringSerializer.instance);
            builder.serializerByType(BigDecimal.class, ToStringSerializer.instance);
            
            // 为 Java 8 的日期时间类型提供统一的格式化支持
            JavaTimeModule javaTimeModule = new JavaTimeModule();
            
            // LocalDateTime 序列化与反序列化格式
            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(DateConstant.DATE_TIME_PATTERN);
            javaTimeModule.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(dateTimeFormatter));
            javaTimeModule.addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(dateTimeFormatter));
            
            builder.modules(javaTimeModule);
            
            builder.timeZone(DateConstant.DATE_TIME_ZONE);
        };
    }
}
