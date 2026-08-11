package com.surge.server.modules.system.service.role;

import com.surge.server.infra.orm.entity.PageParam;
import com.surge.server.infra.orm.entity.PageResult;
import com.surge.server.modules.system.dto.RoleAssignUsersDto;
import com.surge.server.modules.system.dto.RoleSaveDto;
import com.surge.server.modules.system.dto.RoleSummaryView;
import com.surge.server.modules.system.dto.RoleDetailView;
import com.surge.server.modules.system.model.entity.Role;
import org.babyfish.jimmer.Specification;

import java.util.List;

public interface RoleService {
    
    /**
     * 根据条件获取角色列表
     *
     * @param specification 查询参数
     * @param sorts         排序字段
     * @return 角色列表
     */
    List<RoleSummaryView> getListBySpec(Specification<Role> specification, String sorts);
    
    /**
     * 根据条件获取角色分页列表
     *
     * @param pageParam     分页参数
     * @param specification 查询参数
     * @param sorts         排序字段
     * @return 角色列表
     */
    PageResult<RoleSummaryView> getPageListBySpec(PageParam pageParam, Specification<Role> specification, String sorts);
    
    /**
     * 根据 ID 获取角色详情
     *
     * @param id 角色 id
     * @return 角色详情
     */
    RoleDetailView getDetailById(Long id);
    
    /**
     * 创建角色
     *
     * @param roleDto 角色参数
     */
    long create(RoleSaveDto roleDto);
    
    /**
     * 更新角色
     *
     * @param id      角色 id
     * @param roleDto 角色参数
     */
    void update(long id, RoleSaveDto roleDto);

    /**
     * 为角色分配用户
     *
     * @param id                    角色 id
     * @param roleAssignUsersDto    用户列表
     */
    void assignUsers(long id, RoleAssignUsersDto roleAssignUsersDto);
    
    /**
     * 根据 ID 删除角色
     *
     * @param id 角色 id
     */
    void deleteById(long id);
    
    /**
     * 确保角色存在, 如果不存在则抛出异常
     *
     * @param id 角色 id
     */
    void ensureRoleExist(long id);
}
