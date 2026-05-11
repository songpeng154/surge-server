package com.surge.server.modules.auth.dto;

import com.surge.server.common.enums.Gender;
import com.surge.server.modules.system.enums.UserStatus;
import lombok.Data;

@Data
public class UserProfileDto {
    private Long id;
    private String account;
    private String nickname;
    private String email;
    private String phoneNumber;
    private String avatar;
    private Gender gender;
    private UserStatus status;
}
