package com.learning.auth.utility;

import java.lang.reflect.Field;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import lombok.experimental.UtilityClass;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;
import org.springframework.stereotype.Component;

@Component
public final class Utility {


    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");


    public static ModelMapper  modelMapper = new ModelMapper();
    static {
        modelMapper.getConfiguration().setSkipNullEnabled(true);
    }

    public <T> T copyNonNullProperties(T src, T target, String[] ignoreAttributes) {
        if (Objects.isNull(src)) {
            return target;
        }

        if (Objects.isNull(target)) {
            return src;
        }
       // todo BeanUtils.copyProperties(src, target, ArrayUtils.addAll(getNullPropertyNames(src), ignoreAttributes));
        return target;
    }

    public boolean isEmptyObj(Object object) {
        if (Objects.isNull(object)) {
            return true;
        }
        try {
            for (Field f : object.getClass().getDeclaredFields()) {
                f.setAccessible(true);
                if (f.get(object) != null)
                    return false;
            }
            return true;
        } catch (Exception ex) {
            return false;
        }

    }

    /**
     * Get null property names string [ ].
     *
     * @param source the source
     * @return the string [ ]
     */
    public static String[] getNullPropertyNames(Object source) {
        final BeanWrapper src = new BeanWrapperImpl(source);
        java.beans.PropertyDescriptor[] pds = src.getPropertyDescriptors();

        Set<String> emptyNames = new HashSet<>();
        for (java.beans.PropertyDescriptor pd : pds) {
            Object srcValue = src.getPropertyValue(pd.getName());
            if (Objects.isNull(srcValue) || (srcValue == "")) {
                emptyNames.add(pd.getName());
            }
        }
        String[] result = new String[emptyNames.size()];
        return emptyNames.toArray(result);
    }


    public static LocalDateTime convert(long timeInMillis, TimeUnit timeUnit, ZoneId zoneId) {
        Instant instant = TimeUnit.MILLISECONDS.equals(timeUnit)
                ? Instant.ofEpochMilli(timeInMillis) : Instant.ofEpochSecond(timeInMillis);

        return LocalDateTime.ofInstant(instant, zoneId);
    }

    public static String convertEpoch(long timeInMillis, TimeUnit timeUnit, ZoneId zoneId) {
        return convert(timeInMillis, timeUnit, zoneId).format(dateTimeFormatter);
    }

    public static String convertEpoch(long timeInMillis, TimeUnit timeUnit) {
        return convertEpoch(timeInMillis, timeUnit, ZoneId.of("UTC"));
    }
    public static LocalDateTime convertEpochToLocalDate(long timeInMillis) {
        return convert(timeInMillis, TimeUnit.MILLISECONDS, ZoneId.of("UTC"));
    }

    public static String convertEpoch(long timeInMillis) {
        return convertEpoch(timeInMillis, TimeUnit.MILLISECONDS, ZoneId.of("UTC"));
    }

    public static String convertTime(String dateTime) {
        return convert(dateTime).toString();
    }

    public static LocalDateTime convert(String dateTime) {
        return convert(dateTime, dateTimeFormatter);
    }

    public static LocalDateTime convert(String dateTime, DateTimeFormatter formatter) {
        return LocalDateTime.parse(dateTime, formatter);
    }
}
