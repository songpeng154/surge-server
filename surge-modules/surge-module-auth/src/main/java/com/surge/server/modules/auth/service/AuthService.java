package com.surge.server.modules.auth.service;

import com.surge.server.modules.auth.dto.AccountLoginDto;
import com.surge.server.modules.auth.dto.LoginResultDto;

public interface AuthService {

    /**
     * 账号密码登录
     */
    LoginResultDto loginByAccount(AccountLoginDto dto);

    /**
     * 登出
     */
    void logout();
}
