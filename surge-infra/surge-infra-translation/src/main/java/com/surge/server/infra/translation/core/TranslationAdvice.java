package com.surge.server.infra.translation.core;

import com.surge.server.infra.translation.annotation.Translator;
import com.surge.server.infra.translation.enums.TranslationType;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.core.MethodParameter;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.converter.ByteArrayHttpMessageConverter;
import org.springframework.http.converter.ResourceHttpMessageConverter;
import org.springframework.http.converter.ResourceRegionHttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.util.ClassUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.ReflectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import java.lang.reflect.Field;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 翻译引擎。
 * <p>
 * 拦截所有 Controller 响应，在 JSON 序列化前自动完成翻译回填。
 * <p>
 * 处理流程：
 * <ol>
 * <li>递归扫描响应对象，收集 {@link Translator} 标注的待翻译 Key</li>
 * <li>按类型批量调用 {@link TranslationProvider} 执行翻译</li>
 * <li>将翻译结果反射写回目标字段</li>
 * </ol>
 */
@ControllerAdvice
@RequiredArgsConstructor
@Slf4j
public class TranslationAdvice implements ResponseBodyAdvice<Object> {

    /**
     * 跳过的消息转换器（文件下载、二进制流等）
     */
    private static final Class<?>[] IGNORED_CONVERTERS = {
            ResourceHttpMessageConverter.class,
            ResourceRegionHttpMessageConverter.class,
            ByteArrayHttpMessageConverter.class
    };

    /**
     * 跳过的返回类型
     */
    private static final Class<?>[] IGNORED_RETURN_TYPES = {
            Resource.class, StreamingResponseBody.class, byte[].class, void.class, Void.class
    };

    /**
     * 类元数据缓存，避免重复解析注解
     */
    private static final Map<Class<?>, List<FieldMeta>> CLASS_META_CACHE = new ConcurrentHashMap<>();

    private final TranslationRegistry registry;

    @Override
    public boolean supports(@NonNull MethodParameter returnType, @NonNull Class converterType) {
        Class<?> bodyClass = returnType.getParameterType();

        for (Class<?> ignoredClass : IGNORED_CONVERTERS) {
            if (ignoredClass.isAssignableFrom(converterType))
                return false;
        }

        for (Class<?> ignoredClass : IGNORED_RETURN_TYPES) {
            if (ignoredClass.isAssignableFrom(bodyClass))
                return false;
        }

        return !BeanUtils.isSimpleValueType(bodyClass);
    }

    @Override
    public Object beforeBodyWrite(
            Object body,
            @NonNull MethodParameter returnType,
            @NonNull MediaType selectedContentType,
            @NonNull Class selectedConverterType,
            @NonNull ServerHttpRequest request,
            @NonNull ServerHttpResponse response) {
        if (body == null)
            return null;

        TranslationContext context = new TranslationContext();
        List<TranslationAction> callbackList = new ArrayList<>(128);

        // 第一遍：递归扫描，收集待翻译 Key 并生成回填动作
        recursiveCollect(
                body,
                context,
                callbackList,
                Collections.newSetFromMap(new IdentityHashMap<>()));

        if (callbackList.isEmpty())
            return body;

        // 批量翻译（查库次数 = 翻译类型数，而非字段数）
        for (TranslationType type : TranslationType.values()) {
            registry.executeTranslate(type, context);
        }

        // 第二遍：执行所有回填动作
        callbackList.forEach(callback -> callback.fill(context));

        return body;
    }

    /**
     * 递归遍历对象树，拆开集合、数组、Map 后处理每个单体对象。
     * 使用 IdentityHashMap 作为 visited 集合，防止循环引用导致栈溢出。
     *
     * @param obj          对象
     * @param context      翻译上下文
     * @param callbackList 回填动作列表
     * @param visited      访问控制，防止循环引用
     */
    private void recursiveCollect(
            Object obj,
            TranslationContext context,
            List<TranslationAction> callbackList,
            Set<Object> visited) {
        if (obj == null || BeanUtils.isSimpleValueType(obj.getClass()) || !visited.add(obj)) {
            return;
        }

        switch (obj) {
            case Collection<?> c -> c.forEach(item -> recursiveCollect(item, context, callbackList, visited));
            case Object[] arr ->
                Arrays.stream(arr).forEach(item -> recursiveCollect(item, context, callbackList, visited));
            case Map<?, ?> map -> map.values().forEach(item -> recursiveCollect(item, context, callbackList, visited));
            default -> processSingleObject(obj, context, callbackList, visited);
        }
    }

    /**
     * 处理单个对象：读取缓存的字段元数据，收集待翻译 Key 和回填动作。
     *
     * @param obj          对象
     * @param context      翻译上下文
     * @param callbackList 回填动作列表
     * @param visited      访问控制，防止循环引用
     */
    private void processSingleObject(
            Object obj,
            TranslationContext context,
            List<TranslationAction> callbackList,
            Set<Object> visited) {
        Class<?> clazz = ClassUtils.getUserClass(obj);
        if (clazz.getName().startsWith("java."))
            return;

        List<FieldMeta> metas = CLASS_META_CACHE.computeIfAbsent(clazz, this::parseClassMeta);

        for (FieldMeta meta : metas) {
            if (meta.nested()) {
                // 嵌套对象：值不为 null 才需要递归进去
                Object nestedValue = ReflectionUtils.getField(meta.field(), obj);
                if (nestedValue != null) {
                    recursiveCollect(nestedValue, context, callbackList, visited);
                }
                continue;
            }

            // 翻译字段：读源字段的值（如 createBy），判断是否需要翻译
            Object sourceValue = ReflectionUtils.getField(meta.sourceField(), obj);
            if (ObjectUtils.isEmpty(sourceValue))
                continue;

            context.addKey(meta.type(), sourceValue, meta.param());
            callbackList.add(buildAssignAction(obj, meta.field(), meta.type(), sourceValue, meta.param()));
        }
    }

    /**
     * 解析类的翻译元数据并缓存。
     * <p>
     * 带 {@link Translator} 注解的字段记录为翻译规则，
     * 非基础类型且无注解的字段标记为嵌套对象，供后续递归扫描。
     *
     * @param clazz 类
     * @return 字段元数据列表
     */
    private List<FieldMeta> parseClassMeta(Class<?> clazz) {
        List<FieldMeta> metas = new ArrayList<>();

        ReflectionUtils.doWithFields(clazz, field -> {
            Translator translator = field.getAnnotation(Translator.class);

            if (translator == null) {
                // 无注解的非基础类型字段，标记为嵌套
                if (!BeanUtils.isSimpleValueType(field.getType())) {
                    ReflectionUtils.makeAccessible(field);
                    metas.add(FieldMeta.nested(field));
                }
                return;
            }

            // 目标字段必须是 String
            if (!String.class.isAssignableFrom(field.getType())) {
                throw new IllegalArgumentException(String.format(
                        "[Translation] 翻译目标字段类型必须是 String！类: %s, 字段: %s, 当前类型: %s",
                        clazz.getSimpleName(), field.getName(), field.getType().getSimpleName()));
            }

            // 校验 DICT 类型的 dictCode
            if (translator.type() == TranslationType.DICT && !StringUtils.hasText(translator.dictCode())) {
                throw new IllegalArgumentException(String.format(
                        "[Translation] 翻译类型为 DICT 时必须配置 dictCode！类: %s, 字段: %s",
                        clazz.getSimpleName(), field.getName()));
            }

            // 查找源字段
            Field sourceField = getSourceField(clazz, translator.mapper(), field.getName());
            if (sourceField == null) {
                throw new IllegalArgumentException(String.format(
                        "[Translation] 找不到翻译所依赖的源字段！类: %s, 目标字段: %s",
                        clazz.getSimpleName(), field.getName()));
            }

            ReflectionUtils.makeAccessible(field);
            ReflectionUtils.makeAccessible(sourceField);
            metas.add(FieldMeta.translate(field, sourceField, translator.type(), translator.dictCode()));

        }, ReflectionUtils.COPYABLE_FIELDS);

        return metas;
    }

    /**
     * 构建回填动作：闭包捕获目标对象和字段，延迟到翻译完成后执行赋值。
     *
     * @param targetObj   目标对象
     * @param targetField 目标字段
     * @param type        翻译类型
     * @param sourceValue 源字段值
     * @param param       翻译参数
     */
    private TranslationAction buildAssignAction(
            Object targetObj,
            Field targetField,
            TranslationType type,
            Object sourceValue,
            String param) {
        return context -> {
            String text = context.getResult(type, sourceValue, param);
            if (text != null) {
                ReflectionUtils.setField(targetField, targetObj, text);
            }
        };
    }

    /**
     * 获取源字段。优先使用 mapper 指定的字段名，否则从目标字段名推断（去掉 Name 后缀）。
     *
     * @param clazz      类
     * @param mapper     源字段名（可选）
     * @param targetName 目标字段名
     * @return 源字段
     */
    private Field getSourceField(Class<?> clazz, String mapper, String targetName) {
        String sourceName = StringUtils.hasText(mapper) ? mapper : inferSourceName(targetName);
        return StringUtils.hasText(sourceName) ? ReflectionUtils.findField(clazz, sourceName) : null;
    }

    /**
     * 从目标字段名推断源字段名（去掉 Name 后缀）。
     *
     * @param targetName 目标字段名
     * @return 源字段名
     */
    private String inferSourceName(String targetName) {
        return (targetName.endsWith("Name") && targetName.length() > 4)
                ? targetName.substring(0, targetName.length() - 4)
                : targetName;
    }

    /**
     * 字段元数据，分嵌套扫描和翻译填充两种模式。
     *
     * @param field       目标字段
     * @param sourceField 源字段
     * @param type        翻译类型
     * @param param       翻译参数
     * @param nested      是否嵌套对象
     */
    private record FieldMeta(
            Field field,
            Field sourceField,
            TranslationType type,
            String param,
            boolean nested) {
        static FieldMeta nested(Field field) {
            return new FieldMeta(field, null, null, "", true);
        }

        static FieldMeta translate(Field field, Field sourceField, TranslationType type, String param) {
            return new FieldMeta(field, sourceField, type, param, false);
        }
    }
}
