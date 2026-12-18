package com.mj.microservice.core.utils;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.springframework.util.StringUtils;

/**
 * @Project ms-core-framework
 * @Author Montaser.Sobaih
 * @Date 1/29/19
 */

@SuppressWarnings("unchecked")
public interface FieldExtractor {

    static Map<String, Object> getFields(final Object object, final boolean ignoreNulls) {
        Map<String, Object> fields = getFields(object);
        return ignoreNulls ? MapUtil.ignoreNullValues(fields) : fields;
    }

    static Map<String, Object> getFields(final Object object) {
        LinkedHashMap fields = new LinkedHashMap();

        Set<String> set = new HashSet();
        for (Class from = object.getClass(); Objects.nonNull(from); from = from.getSuperclass()) {
            for (Field field : from.getDeclaredFields()) {
                try {
                    String fieldName = field.getName();
                    String capitalizedName = StringUtils.capitalize(field.getName());

                    Method method;
                    try {
                        method = from.getDeclaredMethod("get".concat(capitalizedName));
                    } catch (Exception ex) {
                        method = from.getDeclaredMethod("is".concat(capitalizedName));
                    }

                    if (Modifier.isPublic(method.getModifiers())) {
                        if (set.add(fieldName)) {
                            boolean accessible = field.isAccessible();
                            field.setAccessible(true);
                            fields.put(fieldName, method.invoke(object));
                            field.setAccessible(accessible);
                        }
                    }
                } catch (Exception ignored) {}
            }
        }

        return fields;
    }

    default Map<String, Object> getFields(final boolean ignoreNulls) {
        Map<String, Object> fields = getFields(this);
        return ignoreNulls ? MapUtil.ignoreNullValues(fields) : fields;
    }
}
