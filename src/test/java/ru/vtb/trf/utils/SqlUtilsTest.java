package ru.b.q.utils;

import static java.util.Collections.emptyList;
import static java.util.stream.IntStream.rangeClosed;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.quality.Strictness.LENIENT;
import static ru.b.q.utils.SqlUtils.MAX_EXPRESSIONS_NUMBER;
import static ru.b.q.utils.SqlUtils.divideListIntoPartsElements;
import static ru.b.q.utils.SqlUtils.requestElementsIn;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.function.BiFunction;
import java.util.stream.Stream;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = LENIENT)
class SqlUtilsTest {

  private static final String COLUMN = "column";

  @Mock
  private ResultSet rs;

  @SneakyThrows
  @ParameterizedTest
  @MethodSource("testGet_arguments")
  void testGet(BiFunction<ResultSet, String, Object> getter, Object expected) {
    when(rs.getInt(anyString())).thenReturn(666);
    when(rs.getLong(anyString())).thenReturn(666L);
    when(rs.getDouble(anyString())).thenReturn(666.0);
    when(rs.getString(anyString())).thenReturn("666");
    when(rs.getDate(anyString())).thenReturn(Date.valueOf("2006-06-06"));
    when(rs.getTime(anyString())).thenReturn(Time.valueOf("06:06:06"));

    assertEquals(expected, getter.apply(rs, COLUMN));
  }

  private static Stream<Arguments> testGet_arguments() {
    return Stream.of(
        Arguments.of((BiFunction<ResultSet, String, Object>) SqlUtils::getIntOrNull, 666),
        Arguments.of((BiFunction<ResultSet, String, Object>) SqlUtils::getLongOrNull, 666L),
        Arguments.of((BiFunction<ResultSet, String, Object>) SqlUtils::getDoubleOrNull, 666.0),
        Arguments.of((BiFunction<ResultSet, String, Object>) SqlUtils::getStringOrNull, "666"),
        Arguments.of((BiFunction<ResultSet, String, Object>) SqlUtils::getLocalDateOrNull, LocalDate.of(2006, 6, 6)),
        Arguments.of(
            (BiFunction<ResultSet, String, Object>) SqlUtils::getLocalDateTimeOrNull,
            LocalDateTime.of(2006, 6, 6, 6, 6, 6)
        )
    );
  }

  @SneakyThrows
  @ParameterizedTest
  @MethodSource("testGetNull_arguments")
  void testGetNull(BiFunction<ResultSet, String, Object> getter) {
    when(rs.wasNull()).thenReturn(true);

    assertNull(getter.apply(rs, COLUMN));
  }

  private static Stream<Arguments> testGetNull_arguments() {
    return Stream.of(
        Arguments.of((BiFunction<ResultSet, String, Object>) SqlUtils::getIntOrNull),
        Arguments.of((BiFunction<ResultSet, String, Object>) SqlUtils::getLongOrNull),
        Arguments.of((BiFunction<ResultSet, String, Object>) SqlUtils::getDoubleOrNull),
        Arguments.of((BiFunction<ResultSet, String, Object>) SqlUtils::getStringOrNull),
        Arguments.of((BiFunction<ResultSet, String, Object>) SqlUtils::getLocalDateOrNull),
        Arguments.of((BiFunction<ResultSet, String, Object>) SqlUtils::getLocalDateTimeOrNull)
    );
  }

  @Test
  void testRequestElementsIn() {
    assertThat(requestElementsIn(rangeClosed(1, MAX_EXPRESSIONS_NUMBER + 1).boxed().toList(),
        elements -> elements.stream().toList())).hasSize(MAX_EXPRESSIONS_NUMBER + 1);
  }

  @Test
  void testRequestElementsIn_empty() {
    assertThat(requestElementsIn(emptyList(), elements -> elements.stream().toList())).isEmpty();
  }

  @Test
  void testRequestElementsIn_size() {
    assertThat(
        requestElementsIn(rangeClosed(1, 36).boxed().toList(), elements -> elements.stream().toList(), 6)).hasSize(36);
  }

  @Test
  void testDivideListIntoPartsElements() {
    assertThat(divideListIntoPartsElements(rangeClosed(1, MAX_EXPRESSIONS_NUMBER + 1).boxed().toList())).hasSize(2);
  }

  @Test
  void testDivideListIntoPartsElements_empty() {
    assertThat(divideListIntoPartsElements(emptyList())).isEmpty();
  }

  @Test
  void testDivideListIntoPartsElements_size() {
    assertThat(divideListIntoPartsElements(rangeClosed(1, 36).boxed().toList(), 6)).hasSize(6);
  }

  @Test
  void testDivideListIntoPartsElements_size_empty() {
    assertThat(divideListIntoPartsElements(emptyList(), 6)).isEmpty();
  }
}
