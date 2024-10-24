package ru.b.q.utils;

import static java.time.ZoneId.systemDefault;
import static java.time.format.DateTimeFormatter.ofPattern;
import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;
import static lombok.AccessLevel.PRIVATE;
import static ru.b.q.utils.Constants.EMPTY;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = PRIVATE)
public final class DateTimeUtils {

  public static final String DASH_DATE_PATTERN = "dd-MM-yyyy";
  public static final String DOT_DATE_PATTERN = "dd.MM.yyyy";
  public static final String DATE_TIME_PATTERN = "dd.MM.yyyy HH:mm:ss";
  public static final DateTimeFormatter DASH_DATE_FORMATTER = ofPattern(DASH_DATE_PATTERN);
  public static final DateTimeFormatter DOT_DATE_FORMATTER = ofPattern(DOT_DATE_PATTERN);
  public static final DateTimeFormatter DATE_TIME_FORMATTER = ofPattern(DATE_TIME_PATTERN);

  public static Instant toInstant(LocalDateTime dateTime) {
    if (isNull(dateTime)) {
      return null;
    }
    return dateTime.atZone(systemDefault()).toInstant();
  }

  public static LocalDateTime toLocalDateTime(Instant instant) {
    if (isNull(instant)) {
      return null;
    }
    return LocalDateTime.ofInstant(instant, systemDefault());
  }

  public static boolean isBeforeOrEqual(LocalDate date1, LocalDate date2) {
    return date1.isEqual(date2) || date1.isBefore(date2);
  }

  public static boolean isAfterOrEqual(LocalDate date1, LocalDate date2) {
    return date1.isEqual(date2) || date1.isAfter(date2);
  }

  /**
   * Проверка вхождения даты в период с граничными значениями включительно
   */
  public static boolean dateBetweenInclusive(LocalDate date, LocalDate fromDate, LocalDate toDate) {
    if (isNull(date)) {
      return false;
    } else if (nonNull(fromDate) && nonNull(toDate)) {
      return isAfterOrEqual(date, fromDate) && isBeforeOrEqual(date, toDate);
    } else if (nonNull(fromDate)) {
      return isAfterOrEqual(date, fromDate);
    } else if (nonNull(toDate)) {
      return isBeforeOrEqual(date, toDate);
    }
    return false;
  }

  /**
   * Проверка вхождения даты в период без граничных значений
   */
  public static boolean dateBetweenExclusive(LocalDate date, LocalDate fromDate, LocalDate toDate) {
    if (isNull(date)) {
      return false;
    } else if (nonNull(fromDate) && nonNull(toDate)) {
      return date.isAfter(fromDate) && date.isBefore(toDate);
    } else if (nonNull(fromDate)) {
      return date.isAfter(fromDate);
    } else if (nonNull(toDate)) {
      return date.isBefore(toDate);
    }
    return false;
  }

  public static String formatDateDash(LocalDate date) {
    return isNull(date) ? EMPTY : date.format(DASH_DATE_FORMATTER);
  }

  public static String formatDateDash(LocalDateTime dateTime) {
    return isNull(dateTime) ? EMPTY : dateTime.format(DASH_DATE_FORMATTER);
  }

  public static String formatDateDot(LocalDate date) {
    return isNull(date) ? EMPTY : date.format(DOT_DATE_FORMATTER);
  }

  public static String formatDateDot(LocalDateTime dateTime) {
    return isNull(dateTime) ? EMPTY : dateTime.format(DOT_DATE_FORMATTER);
  }

  public static String formatDateTime(LocalDateTime dateTime) {
    return isNull(dateTime) ? EMPTY : dateTime.format(DATE_TIME_FORMATTER);
  }
}
