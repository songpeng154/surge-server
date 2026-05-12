package com.surge.server.modules.auth.service;

import cn.dev33.satoken.stp.StpUtil;
import com.surge.server.common.exception.BusinessException;
import com.surge.server.infra.auth.config.AuthProperties;
import com.surge.server.modules.auth.model.dto.AccountLoginDto;
import com.surge.server.modules.auth.enums.AuthCode;
import com.surge.server.modules.system.dto.UserAuthView;
import com.surge.server.modules.system.enums.UserStatus;
import com.surge.server.modules.system.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthProperties authProperties;
    private final UserService userService;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public String loginByAccount(AccountLoginDto dto) {
        UserAuthView user = userService.findAuthInfoByAccount(dto.getAccount());
        if (user == null)
            throw new BusinessException(AuthCode.ACCOUNT_OR_PASSWORD_ERROR);

        boolean passwordMatch = authProperties.isPasswordEncrypt()
                ? passwordEncoder.matches(dto.getPassword(), user.getPassword())
                : dto.getPassword().equals(user.getPassword());
        if (!passwordMatch)
            throw new BusinessException(AuthCode.ACCOUNT_OR_PASSWORD_ERROR);

        if (user.getStatus() != UserStatus.ENABLED)
            throw new BusinessException(AuthCode.ACCOUNT_DISABLED);

        StpUtil.login(user.getId(), Boolean.TRUE.equals(dto.getRememberMe()));
        return StpUtil.getTokenValue();
    }

    @Override
    public void logout() {
        StpUtil.logout();
    }
}
