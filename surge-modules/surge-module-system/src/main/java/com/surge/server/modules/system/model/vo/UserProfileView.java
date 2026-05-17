package com.surge.server.modules.system.model.vo;

import com.surge.server.modules.system.dto.PermissionSelfView;
import com.surge.server.modules.system.dto.RoleSelfView;
import com.surge.server.modules.system.dto.UserView;
import lombok.Builder;
import lombok.Data;
import org.jspecify.annotations.NullMarked;

import java.util.List;

@Data
@Builder
@NullMarked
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
    
    /**
     * 角色列表
     */
    private List<RoleSelfView> roles;
}
