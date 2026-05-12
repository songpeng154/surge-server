package com.surge.server.modules.auth.service;

import com.surge.server.modules.auth.model.dto.AccountLoginDto;

public interface AuthService {

    /**
     * 账号密码登录
     */
    String loginByAccount(AccountLoginDto dto);

    /**
     * 登出
     */
    void logout();
}
