package com.surge.server.modules.system.repository;

import com.surge.server.infra.orm.repository.BaseRepository;
import com.surge.server.modules.system.entity.Tables;
import com.surge.server.modules.system.entity.User;
import com.surge.server.modules.system.entity.UserTable;
import com.surge.server.modules.system.enums.UserStatus;
import org.babyfish.jimmer.sql.JSqlClient;
import org.babyfish.jimmer.sql.ast.tuple.Tuple2;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class UserRepository extends BaseRepository<User> {
    private final UserTable table = Tables.USER_TABLE;
    
    public UserRepository(JSqlClient sql) {
        super(sql, User.class, Tables.USER_TABLE);
    }
    
    public Map<Long, String> selectNicknameMapByIds(List<Long> ids) {
        return sql.createQuery(table)
                .where(table.id().in(ids))
                .select(table.id(), table.nickname())
                .execute()
                .stream()
                .collect(Collectors.toMap(Tuple2::get_1, Tuple2::get_2));
    }
    
    
    /**
     * 更新用户状态
     *
     * @param id     用户 id
     * @param status 状态
     */
    public void updateUserStatus(long id, UserStatus status) {
        updatePropertyById(id, table.status(), status);
    }
    
    /**
     * 更新用户角色
     *
     * @param id 用户 id
     * @return 被删除 true 未删除 false
     */
    public void updateUserRole(long id, List<Long> roleIds) {
        // updatePropertyById(id, table.roles(), roleIds);
        // sql.createQuery(table)
        //         .where(table.id().eq(id))
        //         .update()
        //         .set(table.roleIds(), roleIds)
        //         .execute();
    }
    
    /**
     * 验证用户是否存在
     *
     * @param id 用户 id
     * @return 存在 true 不存在 false
     */
    public boolean validateUserExists(long id) {
        return existsBy(table.id(), id);
    }
    
    /**
     * 验证账号是否存在
     *
     * @param account 账号
     * @return 存在 true 不存在 false
     */
    public boolean validateAccountExists(String account) {
        return existsBy(table.account(), account);
    }
    
    /**
     * 验证手机号是否存在
     *
     * @param phone 手机号
     * @return 存在 true 不存在 false
     */
    public boolean validatePhoneNumberExists(String phone) {
        return existsBy(table.phoneNumber(), phone);
    }
    
    /**
     * 验证邮箱是否存在
     *
     * @param email 邮箱
     * @return 存在 true 不存在 false
     */
    public boolean validateEmailExists(String email) {
        return existsBy(table.email(), email);
    }
}
