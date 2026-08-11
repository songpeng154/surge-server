package com.surge.server.modules.system.model.vo;

import com.surge.server.modules.system.dto.PermissionSummaryView;
import com.surge.server.modules.system.dto.RoleSummaryView;
import com.surge.server.modules.system.dto.UserDetailView;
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
    private UserDetailView user;
    
    /**
     * 细粒度权限
     */
    private List<String> permissions;
    
    /**
     * 菜单列表
     */
    private List<PermissionSummaryView> menus;
    
    /**
     * 角色列表
     */
    private List<RoleSummaryView> roles;
}
