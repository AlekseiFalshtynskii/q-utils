package ru.b.q.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static ru.b.q.utils.Constants.EMPTY;
import static ru.b.q.utils.DateTimeUtils.dateBetweenExclusive;
import static ru.b.q.utils.DateTimeUtils.dateBetweenInclusive;
import static ru.b.q.utils.DateTimeUtils.formatDateDash;
import static ru.b.q.utils.DateTimeUtils.formatDateDot;
import static ru.b.q.utils.DateTimeUtils.formatDateTime;
import static ru.b.q.utils.DateTimeUtils.isAfterOrEqual;
import static ru.b.q.utils.DateTimeUtils.isBeforeOrEqual;
import static ru.b.q.utils.DateTimeUtils.toInstant;
import static ru.b.q.utils.DateTimeUtils.toLocalDateTime;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class DateTimeUtilsTest {

  @Test
  void testToInstant_null() {
    assertNull(toInstant(null));
  }

  @Test
  void testToLocalDateTime_null() {
    assertNull(toLocalDateTime(null));
  }

  @ParameterizedTest
  @MethodSource("testIsBeforeOrEqual_arguments")
  void testIsBeforeOrEqual(LocalDate date1, LocalDate date2, boolean expected) {
    assertEquals(expected, isBeforeOrEqual(date1, date2));
  }

  private static Stream<Arguments> testIsBeforeOrEqual_arguments() {
    return Stream.of(
        Arguments.of(LocalDate.now(), LocalDate.now(), true),
        Arguments.of(LocalDate.now(), LocalDate.now().plusDays(1), true),
        Arguments.of(LocalDate.now().plusDays(1), LocalDate.now(), false)
    );
  }

  @ParameterizedTest
  @MethodSource("testIsAfterOrEqual_arguments")
  void testIsAfterOrEqual(LocalDate date1, LocalDate date2, boolean expected) {
    assertEquals(expected, isAfterOrEqual(date1, date2));
  }

  private static Stream<Arguments> testIsAfterOrEqual_arguments() {
    return Stream.of(
        Arguments.of(LocalDate.now(), LocalDate.now(), true),
        Arguments.of(LocalDate.now().plusDays(1), LocalDate.now(), true),
        Arguments.of(LocalDate.now(), LocalDate.now().plusDays(1), false)
    );
  }

  @ParameterizedTest
  @MethodSource("testDateBetweenInclusive_arguments")
  void testDateBetweenInclusive(LocalDate date, LocalDate fromDate, LocalDate toDate, boolean expected) {
    assertEquals(expected, dateBetweenInclusive(date, fromDate, toDate));
  }

  private static Stream<Arguments> testDateBetweenInclusive_arguments() {
    return Stream.of(
        Arguments.of(LocalDate.now(), LocalDate.now(), LocalDate.now(), true),
        Arguments.of(LocalDate.now(), LocalDate.now().minusDays(1), LocalDate.now().plusDays(1), true),
        Arguments.of(LocalDate.now(), null, LocalDate.now().plusDays(1), true),
        Arguments.of(LocalDate.now(), LocalDate.now().minusDays(1), null, true),
        Arguments.of(LocalDate.now(), null, null, false),
        Arguments.of(null, LocalDate.now(), LocalDate.now(), false),
        Arguments.of(LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2), false),
        Arguments.of(LocalDate.now(), LocalDate.now().minusDays(2), LocalDate.now().minusDays(1), false),
        Arguments.of(LocalDate.now(), null, LocalDate.now().minusDays(1), false),
        Arguments.of(LocalDate.now(), LocalDate.now().plusDays(1), null, false)
    );
  }

  @ParameterizedTest
  @MethodSource("testDateBetweenExclusive_arguments")
  void testDateBetweenExclusive(LocalDate date, LocalDate fromDate, LocalDate toDate, boolean expected) {
    assertEquals(expected, dateBetweenExclusive(date, fromDate, toDate));
  }

  private static Stream<Arguments> testDateBetweenExclusive_arguments() {
    return Stream.of(
        Arguments.of(LocalDate.now(), LocalDate.now().minusDays(1), LocalDate.now().plusDays(1), true),
        Arguments.of(LocalDate.now(), null, LocalDate.now().plusDays(1), true),
        Arguments.of(LocalDate.now(), LocalDate.now().minusDays(1), null, true),
        Arguments.of(LocalDate.now(), null, null, false),
        Arguments.of(null, LocalDate.now(), LocalDate.now(), false),
        Arguments.of(LocalDate.now(), LocalDate.now(), LocalDate.now(), false),
        Arguments.of(LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2), false),
        Arguments.of(LocalDate.now(), LocalDate.now().minusDays(2), LocalDate.now().minusDays(1), false),
        Arguments.of(LocalDate.now(), null, LocalDate.now().minusDays(1), false),
        Arguments.of(LocalDate.now(), LocalDate.now().plusDays(1), null, false)
    );
  }

  @ParameterizedTest
  @MethodSource("testFormatDateDash_LocalDate_arguments")
  void testFormatDateDash_LocalDate(LocalDate date, String expected) {
    assertEquals(expected, formatDateDash(date));
  }

  private static Stream<Arguments> testFormatDateDash_LocalDate_arguments() {
    return Stream.of(
        Arguments.of(null, EMPTY),
        Arguments.of(LocalDate.of(2006, 6, 6), "06-06-2006")
    );
  }

  @ParameterizedTest
  @MethodSource("testFormatDateDash_LocalDateTime_arguments")
  void testFormatDateDash_LocalDateTime(LocalDateTime dateTime, String expected) {
    assertEquals(expected, formatDateDash(dateTime));
  }

  private static Stream<Arguments> testFormatDateDash_LocalDateTime_arguments() {
    return Stream.of(
        Arguments.of(null, EMPTY),
        Arguments.of(LocalDateTime.of(2006, 6, 6, 6, 6, 6), "06-06-2006")
    );
  }

  @ParameterizedTest
  @MethodSource("testFormatDateDot_LocalDate_arguments")
  void testFormatDateDot_LocalDate(LocalDate date, String expected) {
    assertEquals(expected, formatDateDot(date));
  }

  private static Stream<Arguments> testFormatDateDot_LocalDate_arguments() {
    return Stream.of(
        Arguments.of(null, EMPTY),
        Arguments.of(LocalDate.of(2006, 6, 6), "06.06.2006")
    );
  }

  @ParameterizedTest
  @MethodSource("testFormatDateDot_LocalDateTime_arguments")
  void testFormatDateDot_LocalDateTime(LocalDateTime dateTime, String expected) {
    assertEquals(expected, formatDateDot(dateTime));
  }

  private static Stream<Arguments> testFormatDateDot_LocalDateTime_arguments() {
    return Stream.of(
        Arguments.of(null, EMPTY),
        Arguments.of(LocalDateTime.of(2006, 6, 6, 6, 6, 6), "06.06.2006")
    );
  }

  @ParameterizedTest
  @MethodSource("testFormatDateTime_arguments")
  void testFormatDateTime(LocalDateTime dateTime, String expected) {
    assertEquals(expected, formatDateTime(dateTime));
  }

  private static Stream<Arguments> testFormatDateTime_arguments() {
    return Stream.of(
        Arguments.of(null, EMPTY),
        Arguments.of(LocalDateTime.of(2006, 6, 6, 6, 6, 6), "06.06.2006 06:06:06")
    );
  }
}
