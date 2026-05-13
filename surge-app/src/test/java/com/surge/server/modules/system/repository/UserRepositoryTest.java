package com.surge.server.modules.system.repository;

import com.surge.server.modules.system.dto.UserView;
import com.surge.server.support.IntegrationTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class UserRepositoryTest extends IntegrationTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldQueryUserById() {
        UserView user = userRepository.findById(1L, UserView.class);
        assertNotNull(user);
    }
}
