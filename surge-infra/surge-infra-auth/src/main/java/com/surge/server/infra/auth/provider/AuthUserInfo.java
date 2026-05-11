package com.surge.server.infra.auth.provider;

public record AuthUserInfo(Long id, String password, boolean enabled) {
}
