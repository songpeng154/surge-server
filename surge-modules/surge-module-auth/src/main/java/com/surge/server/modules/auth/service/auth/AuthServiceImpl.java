package com.surge.server.modules.auth.service.auth;

import cn.dev33.satoken.stp.StpUtil;
import com.surge.server.common.exception.BusinessException;
import com.surge.server.infra.auth.config.AuthProperties;
import com.surge.server.infra.redis.config.RedisProperties;
import com.surge.server.infra.redis.utils.RedisCacheTemplate;
import com.surge.server.modules.auth.constant.AuthCacheKey;
import com.surge.server.modules.auth.enums.AuthCode;
import com.surge.server.modules.auth.model.dto.AccountLoginDto;
import com.surge.server.modules.auth.model.dto.EmailCodeLoginDto;
import com.surge.server.modules.auth.model.dto.EmailLoginDto;
import com.surge.server.modules.auth.model.dto.SendEmailLoginCodeDto;
import com.surge.server.modules.auth.service.mail.AuthMailService;
import com.surge.server.modules.system.dto.UserAuthView;
import com.surge.server.modules.system.enums.UserStatus;
import com.surge.server.modules.system.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthProperties authProperties;
    private final UserService userService;
    private final AuthMailService authMailService;
    private final RedisCacheTemplate redisCacheTemplate;
    private final RedisProperties redisProperties;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public String loginByAccount(AccountLoginDto dto) {
        UserAuthView user = userService.findAuthInfoByAccount(dto.getAccount());
        return doPasswordLogin(dto.getPassword(), dto.getRememberMe(), user);
    }

    @Override
    public String loginByEmail(EmailLoginDto dto) {
        UserAuthView user = userService.findAuthInfoByEmail(dto.getEmail());
        return doPasswordLogin(dto.getPassword(), dto.getRememberMe(), user);
    }

    @Override
    public void sendEmailLoginCode(SendEmailLoginCodeDto dto) {
        UserAuthView user = userService.findAuthInfoByEmail(dto.getEmail());
        if (user == null) {
            throw new BusinessException(AuthCode.EMAIL_NOT_REGISTERED);
        }
        if (user.getStatus() != UserStatus.ENABLED) {
            throw new BusinessException(AuthCode.ACCOUNT_DISABLED);
        }

        String cooldownKey = AuthCacheKey.EMAIL_LOGIN_CODE_COOLDOWN + dto.getEmail();
        if (Boolean.TRUE.equals(redisCacheTemplate.get(cooldownKey))) {
            throw new BusinessException(AuthCode.EMAIL_CODE_SEND_TOO_FREQUENT);
        }

        String codeKey = AuthCacheKey.EMAIL_LOGIN_CODE + dto.getEmail();
        String code = generateCode();
        try {
            redisCacheTemplate.set(codeKey, code, redisProperties.getTtl().getShortTime());
            redisCacheTemplate.set(cooldownKey, true, Duration.ofSeconds(60));
            authMailService.sendLoginCode(dto.getEmail(), code);
        } catch (RuntimeException e) {
            redisCacheTemplate.delete(codeKey);
            redisCacheTemplate.delete(cooldownKey);
            throw e;
        }
    }

    @Override
    public String loginByEmailCode(EmailCodeLoginDto dto) {
        UserAuthView user = userService.findAuthInfoByEmail(dto.getEmail());
        if (user == null) {
            throw new BusinessException(AuthCode.EMAIL_NOT_REGISTERED);
        }
        if (user.getStatus() != UserStatus.ENABLED) {
            throw new BusinessException(AuthCode.ACCOUNT_DISABLED);
        }

        String codeKey = AuthCacheKey.EMAIL_LOGIN_CODE + dto.getEmail();
        String cachedCode = redisCacheTemplate.get(codeKey);
        if (!StringUtils.hasText(cachedCode) || !cachedCode.equals(dto.getCode())) {
            throw new BusinessException(AuthCode.EMAIL_CODE_ERROR);
        }

        redisCacheTemplate.delete(codeKey);
        StpUtil.login(user.getId(), Boolean.TRUE.equals(dto.getRememberMe()));
        return StpUtil.getTokenValue();
    }

    @Override
    public void logout() {
        StpUtil.logout();
    }
    
    /**
     * 账号密码登录
     * @param password 密码
     * @param rememberMe 是否记住我
     * @param user 用户
     */
    private String doPasswordLogin(String password, Boolean rememberMe, UserAuthView user) {
        if (user == null)
            throw new BusinessException(AuthCode.ACCOUNT_OR_PASSWORD_ERROR);
        
        boolean passwordMatch = authProperties.isPasswordEncrypt()
                ? passwordEncoder.matches(password, user.getPassword())
                : password.equals(user.getPassword());
        if (!passwordMatch)
            throw new BusinessException(AuthCode.ACCOUNT_OR_PASSWORD_ERROR);
        
        if (user.getStatus() != UserStatus.ENABLED)
            throw new BusinessException(AuthCode.ACCOUNT_DISABLED);
        
        StpUtil.login(user.getId(), Boolean.TRUE.equals(rememberMe));
        return StpUtil.getTokenValue();
    }

    private String generateCode() {
        int value = ThreadLocalRandom.current().nextInt(100000, 1000000);
        return Integer.toString(value);
    }
}
