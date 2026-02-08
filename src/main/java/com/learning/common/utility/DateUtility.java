package com.learning.common.utility;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.TimeUnit;

public class DateUtility {

    private static final DateTimeFormatter dateTimeFormatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static LocalDateTime convert(long timeInMillis, TimeUnit timeUnit, ZoneId zoneId) {
        Instant instant =
                TimeUnit.MILLISECONDS.equals(timeUnit)
                        ? Instant.ofEpochMilli(timeInMillis)
                        : Instant.ofEpochSecond(timeInMillis);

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
