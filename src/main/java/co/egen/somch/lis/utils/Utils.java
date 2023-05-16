package co.egen.somch.lis.utils;

import org.apache.commons.io.IOUtils;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Utils {
    public static String getAge(LocalDate dob) {
        Period period = Period.between(dob, LocalDate.now());
        StringBuilder sb = new StringBuilder().append(period.getYears() + "Y ")
                .append(period.getMonths() + "M ")
                .append(period.getDays() + "D");
        return sb.toString();
    }

    public static <T> java.util.function.Predicate<T> distinctByKeys(final Function<? super T, ?>... keyExtractors) {
        final Map<List<?>, Boolean> seen = new ConcurrentHashMap<>();

        return t ->
        {
            final List<?> keys = Arrays.stream(keyExtractors)
                    .map(ke -> ke.apply(t))
                    .collect(Collectors.toList());

            return seen.putIfAbsent(keys, Boolean.TRUE) == null;
        };
    }

    public static LocalDateTime convertToLocalDateTimeViaInstant(Date dateToConvert) {
        return dateToConvert.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
    }

    public static String getResouceAsBase64String(String filePath) {
        Resource resource = new ClassPathResource(filePath);
        try {
            if (resource.exists() && resource.isFile()) {
                byte[] bytes = IOUtils.toByteArray(resource.getInputStream());
                return Base64.getEncoder().encodeToString(bytes);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static String getResouceAsBase64String(InputStream inputStream) {
        try {
            if (Objects.nonNull(inputStream)) {
                byte[] bytes = IOUtils.toByteArray(inputStream);
                return Base64.getEncoder().encodeToString(bytes);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

}
