package com.mj.microservice.core.utils;

import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * @Project ms-core-framework
 * @Author Montaser.Sobaih
 * @Date 1/28/19
 */

public final class ObjectUtil {

    private ObjectUtil() {}

    public static <F, T> void copy(F from, T to, boolean ignoreNulls) {
        Map<String, Object> fromProp = FieldExtractor.getFields(from, ignoreNulls);
        Map<String, Field> toProp = getReflectedFields(to);

        Set<String> assignedFields = new HashSet<>();
        for (Map.Entry<String, Object> entry : fromProp.entrySet()) {
            String fieldName = entry.getKey();
            if (assignedFields.add(fieldName)) {
                Field FIELD = toProp.get(fieldName);
                if (Objects.nonNull(FIELD)) {
                    try {
                        boolean accessible = FIELD.isAccessible();
                        FIELD.setAccessible(true);
                        FIELD.set(to, entry.getValue());
                        FIELD.setAccessible(accessible);
                    } catch (IllegalAccessException ignored) {}
                }
            }
        }
    }

    public static <T> Map<String, Field> getReflectedFields(T object) {
        Map<String, Field> fields = new LinkedHashMap<>();

        Set<String> assignedFields = new HashSet<>();
        for (Class<?> cls = object.getClass(); Objects.nonNull(cls); cls = cls.getSuperclass()) {
            for (Field field : cls.getDeclaredFields()) {
                String fieldName = field.getName();
                if (assignedFields.add(fieldName)) {
                    fields.put(fieldName, field);
                }
            }
        }

        return fields;
    }

    public static <T> Map<String, Object> getValuesOfFields(T object) {
        Map<String, Object> fromFields = new LinkedHashMap<>();

        Set<String> set = new HashSet<>();
        for (Class<?> clz = object.getClass(); clz != null; clz = clz.getSuperclass()) {
            for (Field field : clz.getDeclaredFields()) {
                if (set.add(field.getName())) {
                    try {
                        boolean access = field.isAccessible();
                        field.setAccessible(true);
                        fromFields.put(field.getName(), field.get(object));
                        field.setAccessible(access);
                    } catch (IllegalAccessException ignored) {}
                }
            }
        }

        return fromFields;
    }
}