package com.learning.common.utility;


public class ObjectMapperUtility {

    public static void copyNonNullProperties(Object src, Object dest) {
        java.beans.BeanInfo beanInfo;
        try {
            beanInfo = java.beans.Introspector.getBeanInfo(src.getClass());
            for (java.beans.PropertyDescriptor pd : beanInfo.getPropertyDescriptors()) {
                java.lang.reflect.Method getter = pd.getReadMethod();
                java.lang.reflect.Method setter = null;
                try {
                    setter = dest.getClass().getMethod(pd.getWriteMethod().getName(), pd.getPropertyType());
                } catch (Exception ignore) {}
                if (getter != null && setter != null) {
                    Object value = getter.invoke(src);
                    if (value != null) {
                        setter.invoke(dest, value);
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to copy non-null properties", e);
        }
    }
}
