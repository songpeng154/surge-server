package com.surge.server.modules.system.model.vo;

import com.surge.server.modules.system.dto.PermissionSelfView;
import com.surge.server.modules.system.dto.UserView;
import lombok.Data;

import java.util.List;

@Data
public class UserProfileView {
    /**
     * 用户信息
     */
    private UserView user;
    
    /**
     * 细粒度权限
     */
    private List<String> permissions;
    
    /**
     * 菜单列表
     */
    private List<PermissionSelfView> menus;
}
