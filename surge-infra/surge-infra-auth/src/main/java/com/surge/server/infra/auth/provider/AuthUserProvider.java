package com.surge.server.infra.auth.provider;

public interface AuthUserProvider {

    /**
     * 根据账号获取认证用户信息
     *
     * @param account 账号
     * @return 认证用户信息，不存在返回 null
     */
    AuthUserInfo getByAccount(String account);
}
