package com.surge.server.support;

import com.surge.server.SurgeServerApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * 统一的 Spring 集成测试基类。
 * 需要数据库、Redis、Jimmer 等完整上下文的测试统一继承这里，
 * 避免每个业务模块单独维护测试启动类。
 */
@SpringBootTest(
        classes = SurgeServerApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.NONE
)
@ActiveProfiles("dev")
public abstract class IntegrationTest {
}
