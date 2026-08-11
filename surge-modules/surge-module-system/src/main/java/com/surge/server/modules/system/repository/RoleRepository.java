package com.surge.server.modules.system.repository;

import com.surge.server.common.enums.CommonStatus;
import com.surge.server.infra.orm.repository.BaseRepository;
import com.surge.server.modules.system.model.entity.Role;
import com.surge.server.modules.system.model.entity.RoleTable;
import com.surge.server.modules.system.model.entity.Tables;
import org.babyfish.jimmer.sql.JSqlClient;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public class RoleRepository extends BaseRepository<Role> {
    private final RoleTable table = Tables.ROLE_TABLE;
    
    public RoleRepository(JSqlClient sql) {
        super(sql, Role.class, Tables.ROLE_TABLE);
    }

    /**
     * 查询指定 ID 中已启用的角色 ID
     *
     * @param ids 角色 ID 集合
     * @return 已启用的角色 ID
     */
    public List<Long> findEnabledIds(Collection<Long> ids) {
        return sql.createQuery(table)
                .where(table.id().in(ids))
                .where(table.status().eq(CommonStatus.ENABLED))
                .select(table.id())
                .execute();
    }
    
    /**
     * 验证角色是否存在
     *
     * @param id 角色 id
     * @return 存在 true 不存在 false
     */
    public boolean validateRoleExists(long id) {
        return existsBy(table.id(), id);
    }
}
