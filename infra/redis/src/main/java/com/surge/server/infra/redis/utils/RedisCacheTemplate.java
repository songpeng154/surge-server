package com.surge.server.infra.redis.utils;

import com.surge.server.infra.redis.config.RedisProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RMap;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/**
 * Redis 缓存核心工具类
 * <p>
 * 基于 Redisson 客户端封装，提供生产级的缓存操作 API。
 * 核心特性：
 * <ul>
 *     <li>标准 KV、Hash、Set、List 结构支持</li>
 *     <li>内置分布式锁机制，有效防止高并发下的缓存击穿</li>
 *     <li>支持整体过期时间 (TTL) 自动管理</li>
 *     <li>集成原子计数器与分布式锁快捷操作</li>
 * </ul>
 *
 * @author Antigravity
 * @since 1.0.0
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class RedisCacheTemplate {
    
    private final RedissonClient redissonClient;
    private final RedisProperties redisProperties;
    
    // ================= String (Value) 操作 =================
    
    /**
     * 写入缓存 (永不过期)
     *
     * @param key   缓存键
     * @param value 缓存值
     * @param <V>   值类型
     */
    public <V> void set(String key, V value) {
        redissonClient.getBucket(key).set(value);
    }
    
    /**
     * 写入缓存并设置过期时间
     *
     * @param key     缓存键
     * @param value   缓存值
     * @param timeout 过期时间长度
     * @param <V>     值类型
     */
    public <V> void set(String key, V value, Duration timeout) {
        redissonClient.getBucket(key).set(value, timeout);
    }
    
    /**
     * 获取缓存数据
     *
     * @param key 缓存键
     * @param <V> 返回值类型
     * @return 缓存数据，若不存在则返回 null
     */
    @SuppressWarnings("unchecked")
    public <V> V get(String key) {
        return (V) redissonClient.getBucket(key).get();
    }
    
    /**
     * 获取缓存，若未命中则通过加载器加载回写 (带分布式锁保护)
     * <p>
     * 该方法内置分布式锁，可有效防止高并发场景下大量请求穿透至数据库（缓存击穿）。
     *
     * @param key     缓存键
     * @param loader  数据加载回调函数
     * @param timeout 缓存过期时间
     * @param <V>     返回值类型
     * @return 加载后的数据
     */
    public <V> V getOrLoad(String key, Function<String, V> loader, Duration timeout) {
        V value = get(key);
        if (value != null) return value;
        
        String lockKey = key + ":lock";
        RLock lock = redissonClient.getLock(lockKey);
        try {
            if (lock.tryLock(redisProperties.getLock().getWaitTime(), redisProperties.getLock().getLeaseTime(), TimeUnit.SECONDS)) {
                // 二次检查，防止重复加载
                value = get(key);
                if (value != null) return value;
                
                value = loader.apply(key);
                if (value != null) {
                    set(key, value, timeout);
                }
            }
        } catch (InterruptedException e) {
            log.error("获取分布式锁中断, key: {}", key, e);
            Thread.currentThread().interrupt();
        } finally {
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
        return value;
    }
    
    // ================= Hash 操作 =================
    
    /**
     * 写入 Hash 项 (field-value)
     *
     * @param cacheName Hash 缓存名 (Redis Key)
     * @param key       Hash 内部字段名 (Field)
     * @param value     字段值
     * @param <K>       Key 类型
     * @param <V>       Value 类型
     */
    public <K, V> void hashPut(String cacheName, K key, V value) {
        redissonClient.getMap(cacheName).fastPut(key, value);
    }
    
    /**
     * 批量写入 Hash 数据
     *
     * @param cacheName Hash 缓存名 (Redis Key)
     * @param map       要存入的键值对 Map
     * @param <K>       Key 类型
     * @param <V>       Value 类型
     */
    public <K, V> void hashPutAll(String cacheName, Map<K, V> map) {
        redissonClient.getMap(cacheName).putAll(map);
    }
    
    /**
     * 获取 Hash 指定字段的值
     *
     * @param cacheName Hash 缓存名 (Redis Key)
     * @param key       Hash 内部字段名 (Field)
     * @param <K>       Key 类型
     * @param <V>       返回值类型
     * @return 字段值，不存在则返回 null
     */
    @SuppressWarnings("unchecked")
    public <K, V> V hashGet(String cacheName, K key) {
        return (V) redissonClient.getMap(cacheName).get(key);
    }
    
    /**
     * 获取 Hash 中所有的键值映射
     *
     * @param cacheName Hash 缓存名 (Redis Key)
     * @param <K>       Key 类型
     * @param <V>       Value 类型
     * @return 完整的 Map 对象
     */
    @SuppressWarnings("unchecked")
    public <K, V> Map<K, V> hashGetAll(String cacheName) {
        return (Map<K, V>) redissonClient.getMap(cacheName).readAllMap();
    }
    
    /**
     * 批量删除 Hash 中的指定字段
     *
     * @param cacheName Hash 缓存名 (Redis Key)
     * @param keys      要删除的字段列表
     * @param <K>       Key 类型
     */
    @SafeVarargs
    public final <K> void hashDelete(String cacheName, K... keys) {
        redissonClient.getMap(cacheName).fastRemove(keys);
    }
    
    /**
     * 万能批量 Hash 提取器：先查缓存，未命中的部分回库查询并自动写回
     *
     * @param cacheName 缓存名 (Redis Key)
     * @param keys      所有要查询的字段列表
     * @param dbLoader  数据库加载回调
     * @param <K>       Key 类型
     * @param <V>       Value 类型
     * @return 包含所有请求 Key 的结果 Map
     */
    public <K, V> Map<K, V> hashBatchGetOrLoad(String cacheName, List<K> keys, Function<List<K>, Map<K, V>> dbLoader) {
        return hashBatchGetOrLoad(cacheName, keys, dbLoader, null);
    }
    
    /**
     * 万能批量 Hash 提取器 (支持设置整体过期时间)
     * <p>
     * 流程：
     * 1. 批量从 Redis 尝试获取命中数据
     * 2. 对未命中的 Key 列表进行加锁保护
     * 3. 查库得到数据后批量写回 Redis
     * 4. 设置整体 Key 的过期时间 (TTL)
     *
     * @param cacheName 缓存名 (Redis Key)
     * @param keys      所有要查询的字段列表
     * @param dbLoader  数据库加载回调
     * @param timeout   为整个 Hash 设置的过期时间 (仅在触发写回时生效)
     * @param <K>       Key 类型
     * @param <V>       Value 类型
     * @return 包含所有请求 Key 的结果 Map
     */
    public <K, V> Map<K, V> hashBatchGetOrLoad(
            String cacheName,
            List<K> keys,
            Function<List<K>, Map<K, V>> dbLoader,
            Duration timeout
    ) {
        if (keys == null || keys.isEmpty()) return Collections.emptyMap();
        
        Map<K, V> resultMap = new HashMap<>();
        List<K> missingKeys = new ArrayList<>();
        
        RMap<K, V> cacheMap = redissonClient.getMap(cacheName);
        Map<K, V> cachedData = cacheMap.getAll(new HashSet<>(keys));
        
        for (K key : keys) {
            if (cachedData.containsKey(key)) {
                resultMap.put(key, cachedData.get(key));
            } else {
                missingKeys.add(key);
            }
        }
        
        if (!missingKeys.isEmpty() && dbLoader != null) {
            String lockKey = cacheName + ":lock";
            RLock lock = redissonClient.getLock(lockKey);
            try {
                if (lock.tryLock(redisProperties.getLock().getWaitTime(), redisProperties.getLock().getLeaseTime(), TimeUnit.SECONDS)) {
                    // 二次检查缓存，防止并发查库
                    cachedData = cacheMap.getAll(new HashSet<>(missingKeys));
                    List<K> stillMissing = new ArrayList<>();
                    for (K key : missingKeys) {
                        if (cachedData.containsKey(key)) {
                            resultMap.put(key, cachedData.get(key));
                        } else {
                            stillMissing.add(key);
                        }
                    }
                    
                    if (!stillMissing.isEmpty()) {
                        Map<K, V> dbMap = dbLoader.apply(stillMissing);
                        if (dbMap != null && !dbMap.isEmpty()) {
                            resultMap.putAll(dbMap);
                            cacheMap.putAll(dbMap);
                        }
                    }
                    
                    if (timeout != null) {
                        cacheMap.expire(timeout);
                    }
                }
            } catch (InterruptedException e) {
                log.error("获取批处理分布式锁中断, cache: {}", cacheName, e);
                Thread.currentThread().interrupt();
            } finally {
                if (lock.isHeldByCurrentThread()) {
                    lock.unlock();
                }
            }
        }
        return resultMap;
    }
    
    // ================= Set (集合) 操作 =================
    
    /**
     * 向 Set 集合中添加元素
     *
     * @param key    缓存键
     * @param values 要添加的元素
     * @param <V>    值类型
     * @return 成功添加的新元素数量
     */
    @SafeVarargs
    public final <V> long setAdd(String key, V... values) {
        return redissonClient.getSet(key).addAll(Arrays.asList(values)) ? values.length : 0;
    }
    
    /**
     * 移除 Set 集合中的指定元素
     *
     * @param key    缓存键
     * @param values 要移除的元素
     * @param <V>    值类型
     * @return 是否成功移除
     */
    @SafeVarargs
    public final <V> boolean setRemove(String key, V... values) {
        return redissonClient.getSet(key).removeAll(new HashSet<>(Arrays.asList(values)));
    }
    
    /**
     * 获取 Set 集合当前的成员总数
     *
     * @param key 缓存键
     * @return 成员数量
     */
    public long setCount(String key) {
        return redissonClient.getSet(key).size();
    }
    
    /**
     * 判断元素是否存在于指定 Set 集合中
     *
     * @param key   缓存键
     * @param value 待检查元素
     * @param <V>   值类型
     * @return 存在返回 true
     */
    public <V> boolean setContains(String key, V value) {
        return redissonClient.getSet(key).contains(value);
    }
    
    /**
     * 获取 Set 集合的所有成员列表
     *
     * @param key 缓存键
     * @param <V> 值类型
     * @return 包含所有成员的集合
     */
    @SuppressWarnings("unchecked")
    public <V> Set<V> setGetAll(String key) {
        return (Set<V>) redissonClient.getSet(key).readAll();
    }
    
    // ================= List (列表) 操作 =================
    
    /**
     * 列表左侧推入 (LPSUH)
     *
     * @param key   缓存键
     * @param value 推入元素
     * @param <V>   值类型
     */
    public <V> void listPush(String key, V value) {
        redissonClient.getList(key).addFirst(value);
    }
    
    /**
     * 列表右侧推入 (RPUSH)
     *
     * @param key   缓存键
     * @param value 推入元素
     * @param <V>   值类型
     */
    public <V> void listPushRight(String key, V value) {
        redissonClient.getList(key).add(value);
    }
    
    /**
     * 列表右侧弹出 (RPOP)
     *
     * @param key 缓存键
     * @param <V> 返回值类型
     * @return 弹出的元素，列表为空则返回 null
     */
    @SuppressWarnings("unchecked")
    public <V> V listPop(String key) {
        return (V) redissonClient.getDeque(key).pollLast();
    }
    
    /**
     * 获取列表当前的长度
     *
     * @param key 缓存键
     * @return 长度
     */
    public long listCount(String key) {
        return redissonClient.getList(key).size();
    }
    
    // ================= 原子操作 =================
    
    /**
     * 递增 1 并返回自增后的值
     *
     * @param key 缓存键
     * @return 递增后的最新值
     */
    public long increment(String key) {
        return redissonClient.getAtomicLong(key).incrementAndGet();
    }
    
    /**
     * 递减 1 并返回自减后的值
     *
     * @param key 缓存键
     * @return 递减后的最新值
     */
    public long decrement(String key) {
        return redissonClient.getAtomicLong(key).decrementAndGet();
    }
    
    // ================= 通用操作 =================
    
    /**
     * 删除指定的 Redis Key
     *
     * @param key 缓存键
     * @return 是否成功删除
     */
    public boolean delete(String key) {
        return redissonClient.getBucket(key).delete();
    }
    
    /**
     * 判断指定的 Redis Key 是否存在
     *
     * @param key 缓存键
     * @return 存在返回 true
     */
    public boolean exists(String key) {
        return redissonClient.getBucket(key).isExists();
    }
    
    /**
     * 设置或刷新 Redis Key 的过期时间
     *
     * @param key     缓存键
     * @param timeout 过期时长
     */
    public void expire(String key, Duration timeout) {
        redissonClient.getBucket(key).expire(timeout);
    }
    
    // ================= 分布式锁快捷操作 =================
    
    /**
     * 获取分布式锁对象
     * <p>
     * 获取后需手动调用 lock() 或 tryLock()，并在使用完毕后手动 unlock()。
     *
     * @param key 锁键值
     * @return RLock 对象
     */
    public RLock getLock(String key) {
        return redissonClient.getLock(key);
    }
    
}
