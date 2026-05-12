package com.surge.server.modules.system.repository;

import com.surge.server.infra.orm.repository.BaseRepository;
import com.surge.server.modules.system.model.entity.Organization;
import com.surge.server.modules.system.model.entity.OrganizationTable;
import com.surge.server.modules.system.model.entity.Tables;
import org.babyfish.jimmer.View;
import org.babyfish.jimmer.sql.JSqlClient;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrganizationRepository extends BaseRepository<Organization> {
    private final OrganizationTable table = Tables.ORGANIZATION_TABLE;

    public OrganizationRepository(JSqlClient sql) {
        super(sql, Organization.class, Tables.ORGANIZATION_TABLE);
    }

    /**
     * 验证组织是否存在
     *
     * @param id 组织 id
     * @return 存在 true 不存在 false
     */
    public boolean validateOrganizationExists(long id) {
        return existsBy(table.id(), id);
    }

    /**
     * 获取组织树
     *
     * @param viewType 视图类型
     * @return 组织树列表
     */
    public <V extends View<Organization>> List<V> findTree(Class<V> viewType) {
        return findTree(table.parentId(), viewType);
    }
}
