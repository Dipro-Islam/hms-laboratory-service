package co.egen.somch.lis.utils;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Date;

public class ConverterUtils {

    private static LocalDateTime dateToLocalDateTime(Date date) {
        return LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
    }

    private static Date localDateTimeToDate(LocalDateTime localDateTime) {
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    public static Date convertStringToDate(String dateStr, String pattern) {
        try {
            return new SimpleDateFormat(pattern).parse(dateStr);
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    public static Date atStartOfDayFromString(String stringDate, String pattern) {
        Date date = convertStringToDate(stringDate, pattern);
        LocalDateTime localDateTime = dateToLocalDateTime(date);
        LocalDateTime startOfDay = localDateTime.with(LocalTime.MIN);
        return localDateTimeToDate(startOfDay);
    }

    public static Date atEndOfDayFromString(String stringDate, String pattern) {
        Date date = convertStringToDate(stringDate, pattern);
        LocalDateTime localDateTime = dateToLocalDateTime(date);
        LocalDateTime startOfDay = localDateTime.with(LocalTime.MAX);
        return localDateTimeToDate(startOfDay);
    }

    public static LocalDateTime atStartOfDateTimeFromString(String stringDate, String pattern) {
        Date date = convertStringToDate(stringDate, pattern);
        LocalDateTime localDateTime = dateToLocalDateTime(date);
        return localDateTime.with(LocalTime.MIN);

    }

    public static LocalDateTime atEndOfDateTimeFromString(String stringDate, String pattern) {
        Date date = convertStringToDate(stringDate, pattern);
        LocalDateTime localDateTime = dateToLocalDateTime(date);
        return localDateTime.with(LocalTime.MAX);
    }

    public static LocalDateTime localDateTimeFromStartOfCounting() {
        return Instant.ofEpochMilli(0L).atOffset(ZoneOffset.UTC).toLocalDateTime();
    }

}
