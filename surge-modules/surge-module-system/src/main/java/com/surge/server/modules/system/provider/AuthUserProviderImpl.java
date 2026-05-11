package com.surge.server.modules.system.provider;

import com.surge.server.infra.auth.provider.AuthUserInfo;
import com.surge.server.infra.auth.provider.AuthUserProvider;
import com.surge.server.modules.system.entity.User;
import com.surge.server.modules.system.enums.UserStatus;
import com.surge.server.modules.system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthUserProviderImpl implements AuthUserProvider {

    private final UserRepository userRepository;

    @Override
    public AuthUserInfo getByAccount(String account) {
        User user = userRepository.findByAccount(account);
        if (user == null) {
            return null;
        }
        return new AuthUserInfo(user.id(), user.password(), user.status() == UserStatus.ENABLED);
    }
}
