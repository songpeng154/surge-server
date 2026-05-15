# surge-infra-mail 使用手册

`surge-infra-mail` 是项目的邮件基础设施模块，提供统一的邮件发送能力。

## 1. 模块定位

本模块只负责：

- 连接 SMTP 服务
- 发送纯文本邮件
- 发送 HTML 邮件
- 发送抄送 / 密送 / 回复地址 / 附件 / 内联资源

## 2. 引入方式

在需要使用邮件能力的模块中添加依赖：

```xml
<dependency>
    <groupId>com.surge.server</groupId>
    <artifactId>surge-infra-mail</artifactId>
</dependency>
```

如果模块已经继承了根工程的 `dependencyManagement`，不需要额外指定版本号。

## 3. 必要配置

只要应用引入了 `surge-infra-mail`，就默认要求邮件配置完整。

### Spring Boot 原生邮件配置

```yaml
spring:
  mail:
    host: your-smtp-host
    port: 465
    username: your_account@example.com
    password: your_mail_auth_code_or_password
    protocol: smtp
    properties:
      mail:
        smtp:
          auth: true
          ssl:
            enable: true
```

### 模块自身配置

```yaml
infra:
  mail:
    from: your_account@example.com
    from-name: Surge Server
    default-encoding: UTF-8
```

### 常见说明

- `spring.mail.username` / `spring.mail.password` 用于连接 SMTP 服务器
- `infra.mail.from` 用于设置默认发件人邮箱
- `infra.mail.from-name` 用于设置默认发件人昵称
- `default-encoding` 默认建议使用 `UTF-8`

## 4. 启动行为

本模块属于基础设施模块，遵循“引入即启用”的约定。

也就是说：

- 如果引入了本模块但没有正确配置邮件能力，应用启动时会直接失败
- 不支持通过业务模块自行判断“邮件功能是否启用”

当前启动阶段会校验：

- `infra.mail.from` 是否存在
- `JavaMailSender` 是否已由 Spring Boot 正确装配

如果配置不完整，应用会在启动期 fail fast。

## 5. 对外能力

对外主接口：

- [MailService](src/main/java/com/surge/server/infra/mail/service/MailService.java)

核心模型：

- [MailMessage](src/main/java/com/surge/server/infra/mail/model/MailMessage.java)
- [MailAttachment](src/main/java/com/surge/server/infra/mail/model/MailAttachment.java)

## 6. 最简单的使用方式

### 发送纯文本邮件

```java
mailService.sendText(
        "user@example.com",
        "测试邮件",
        "这是一封测试邮件"
);
```

### 发送 HTML 邮件

```java
mailService.sendHtml(
        "user@example.com",
        "测试邮件",
        "<p>这是一封 <b>HTML</b> 测试邮件</p>"
);
```

### 发送多人邮件

```java
mailService.sendText(
        List.of("a@example.com", "b@example.com"),
        "批量通知",
        "这是一封批量通知邮件"
);
```

## 7. 完整模型发送示例

```java
MailMessage message = MailMessage.builder()
        .to(List.of("user@example.com"))
        .cc(List.of("copy@example.com"))
        .bcc(List.of("hidden@example.com"))
        .subject("系统通知")
        .content("<p>这是一封系统通知邮件</p>")
        .html(true)
        .replyTo("reply@example.com")
        .build();

mailService.send(message);
```

## 8. 附件示例

```java
MailAttachment attachment = MailAttachment.builder()
        .fileName("hello.txt")
        .content("hello".getBytes())
        .contentType("text/plain")
        .build();

MailMessage message = MailMessage.builder()
        .to(List.of("user@example.com"))
        .subject("附件测试")
        .content("请查收附件")
        .attachments(List.of(attachment))
        .build();

mailService.send(message);
```

## 9. 内联资源示例

```java
MailAttachment inlineImage = MailAttachment.builder()
        .fileName("logo.png")
        .content(imageBytes)
        .contentType("image/png")
        .inline(true)
        .contentId("logo")
        .build();

MailMessage message = MailMessage.builder()
        .to(List.of("user@example.com"))
        .subject("内联图片测试")
        .content("<p><img src='cid:logo' /></p>")
        .html(true)
        .attachments(List.of(inlineImage))
        .build();

mailService.send(message);
```

## 10. 设计建议

建议在业务模块中：

- 直接注入 `MailService`
- 业务模块负责生成邮件内容
- `surge-infra-mail` 只负责发送

例如在 `auth` 中：

- 业务模块先生成验证码
- 再拼接邮件正文
- 最后调用 `mailService.sendText(...)`

不要把验证码生成或业务规则放进 `surge-infra-mail`。
