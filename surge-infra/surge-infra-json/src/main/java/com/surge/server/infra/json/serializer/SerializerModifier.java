package com.surge.server.infra.json.serializer;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.BeanSerializerModifier;

import java.io.IOException;
import java.util.Collection;
import java.util.List;

/**
 * 序列化修改器
 */
public class SerializerModifier extends BeanSerializerModifier {
    
    private final JsonSerializer<Object> nullCollectionSerializer = new NullCollectionSerializer();
    private final JsonSerializer<Object> nullStringSerializer = new NullStringSerializer();
    
    @Override
    public List<BeanPropertyWriter> changeProperties(
            SerializationConfig config,
            BeanDescription beanDesc,
            List<BeanPropertyWriter> beanProperties
    ) {
        // 根据属性类型分配对应的 null 序列化器
        for (BeanPropertyWriter writer : beanProperties) {
            if (isCollectionOrArray(writer)) {
                writer.assignNullSerializer(this.nullCollectionSerializer);
            } else if (isString(writer)) {
                writer.assignNullSerializer(this.nullStringSerializer);
            }
        }
        return beanProperties;
    }
    
    private boolean isCollectionOrArray(BeanPropertyWriter writer) {
        Class<?> rawClass = writer.getType().getRawClass();
        return Collection.class.isAssignableFrom(rawClass) || rawClass.isArray();
    }
    
    private boolean isString(BeanPropertyWriter writer) {
        Class<?> rawClass = writer.getType().getRawClass();
        return CharSequence.class.isAssignableFrom(rawClass);
    }
    
    /**
     * 空集合序列化器
     */
    private static class NullCollectionSerializer extends JsonSerializer<Object> {
        @Override
        public void serialize(Object value, JsonGenerator gen, SerializerProvider provider) throws IOException {
            gen.writeStartArray();
            gen.writeEndArray();
        }
    }
    
    /**
     * 空字符串序列化器
     */
    private static class NullStringSerializer extends JsonSerializer<Object> {
        @Override
        public void serialize(Object value, JsonGenerator gen, SerializerProvider provider) throws IOException {
            gen.writeString("");
        }
    }
}