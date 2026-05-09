package com.surge.server.modules.auth.service;

import cn.dev33.satoken.stp.StpUtil;
import com.surge.server.common.exception.BusinessException;
import com.surge.server.infra.auth.config.AuthProperties;
import com.surge.server.modules.auth.dto.AccountLoginDto;
import com.surge.server.modules.auth.dto.LoginResultDto;
import com.surge.server.modules.auth.enums.AuthCode;
import com.surge.server.modules.system.entity.User;
import com.surge.server.modules.system.enums.UserStatus;
import com.surge.server.modules.system.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final AuthProperties authProperties;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public LoginResultDto loginByAccount(AccountLoginDto dto) {
        User user = userService.getDetailByAccount(dto.getAccount());
        if (user == null)
            throw new BusinessException(AuthCode.ACCOUNT_OR_PASSWORD_ERROR);

        boolean passwordMatch = authProperties.isPasswordEncrypt()
                ? passwordEncoder.matches(dto.getPassword(), user.password())
                : dto.getPassword().equals(user.password());
        if (!passwordMatch)
            throw new BusinessException(AuthCode.ACCOUNT_OR_PASSWORD_ERROR);

        if (user.status() == UserStatus.DISABLED)
            throw new BusinessException(AuthCode.ACCOUNT_DISABLED);

        StpUtil.login(user.id(), dto.getRememberMe() != null && dto.getRememberMe());
        return new LoginResultDto(StpUtil.getTokenValue());
    }

    @Override
    public void logout() {
        StpUtil.logout();
    }
}
