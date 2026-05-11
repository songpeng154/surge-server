package com.surge.server.modules.auth.dto;

import com.surge.server.modules.system.dto.PermissionSelfView;
import com.surge.server.modules.system.dto.UserSelfView;
import lombok.Data;

import java.util.List;

@Data
public class UserDetailDto {
    private UserSelfView user;
    private List<String> roleCodes;
    private List<String> permissions;
    private List<PermissionSelfView> menus;
}
