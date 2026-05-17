package com.surge.server.modules.system.model.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdatePasswordDto {
    /**
     * 旧密码
     */
    @NotNull
    private String oldPassword;
    /**
     * 新密码
     */
    @NotNull
    private String newPassword;
}
