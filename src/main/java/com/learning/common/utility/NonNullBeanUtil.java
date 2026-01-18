package com.learning.common.utility;

import java.lang.reflect.Field;

public final class NonNullBeanUtil {

    private NonNullBeanUtil() {}

    // Copy non-null fields from src to dest for fields with same name and assignable types
    public static <T> void copyNonNull(T src, T dest) {
        if (src == null || dest == null) return;
        Class<?> clazz = src.getClass();
        while (clazz != null && clazz != Object.class) {
            Field[] fields = clazz.getDeclaredFields();
            for (Field f : fields) {
                try {
                    f.setAccessible(true);
                    Object val = f.get(src);
                    if (val != null) {
                        Field d = findField(dest.getClass(), f.getName());
                        if (d != null) {
                            d.setAccessible(true);
                            d.set(dest, val);
                        }
                    }
                } catch (IllegalAccessException ignored) {
                }
            }
            clazz = clazz.getSuperclass();
        }
    }

    private static Field findField(Class<?> clazz, String name) {
        Class<?> c = clazz;
        while (c != null && c != Object.class) {
            try {
                return c.getDeclaredField(name);
            } catch (NoSuchFieldException e) {
                c = c.getSuperclass();
            }
        }
        return null;
    }
}

