package com.surge.server.common.utils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class TreeUtils {

    /**
     * 扁平列表转树
     *
     * @param list           扁平列表
     * @param idGetter       获取节点 ID
     * @param parentIdGetter 获取父节点 ID
     * @param childrenGetter 获取子节点列表
     * @param childrenSetter 设置子节点列表
     * @param <T>            节点类型
     * @return 树形结构
     */
    public static <T> List<T> buildTree(
            List<T> list,
            Function<T, Long> idGetter,
            Function<T, Long> parentIdGetter,
            Function<T, List<T>> childrenGetter,
            BiConsumer<T, List<T>> childrenSetter
    ) {
        Map<Long, T> nodeMap = new LinkedHashMap<>();
        List<T> roots = new ArrayList<>();

        list.forEach(item -> nodeMap.put(idGetter.apply(item), item));

        list.forEach(item -> {
            Long parentId = parentIdGetter.apply(item);
            if (parentId == null) {
                roots.add(item);
            } else {
                T parent = nodeMap.get(parentId);
                if (parent != null) {
                    List<T> children = childrenGetter.apply(parent);
                    if (children == null) {
                        children = new ArrayList<>();
                        childrenSetter.accept(parent, children);
                    }
                    children.add(item);
                }
            }
        });
        return roots;
    }
}
