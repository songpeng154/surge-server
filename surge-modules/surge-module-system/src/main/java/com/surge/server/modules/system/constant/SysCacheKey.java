package com.surge.server.modules.system.constant;

/**
 * 系统模块的 Redis 缓存 Key 常量池
 * <p>
 * 规范格式: surge:[模块名]:[实体对象]:[具体字段/业务标识]
 */
public interface SysCacheKey {
    
    /**
     * 用户昵称映射缓存 (Hash 结构)
     * <p>
     * Hash field: 用户 ID (Long -> String)
     * Hash value: 昵称 (String)
     */
    String USER_NICKNAME = "surge:sys:user:nickname";
    
    /**
     * 字典项分组映射缓存 (Hash 结构)
     * <p>
     * Hash field: 字典编码 dictCode (String)
     * Hash value: 包含该字典下所有字典项的 Map (Map<String, String>, value -> label)
     */
    String DICT_GROUP = "surge:sys:dict:group";
    
}
