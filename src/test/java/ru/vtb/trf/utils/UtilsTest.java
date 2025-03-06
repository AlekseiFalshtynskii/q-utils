package ru.b.q.utils;

import static java.util.Collections.emptyList;
import static java.util.Collections.emptySet;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.security.core.context.SecurityContextHolder.getContext;
import static ru.b.q.utils.Utils.abbreviate;
import static ru.b.q.utils.Utils.htmlToText;
import static ru.b.q.utils.Utils.modifyDivNme;
import static ru.b.q.utils.Utils.setAuthentication;
import static ru.b.q.utils.Utils.spanString;
import static ru.b.q.utils.Utils.toLongArray;
import static ru.b.q.utils.Utils.toLongSet;
import static ru.b.q.utils.Utils.toStringArray;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import ru.b.q.utils.dto.TestDTO;

class UtilsTest {

  @Test
  void testSetAuthentication() {
    setAuthentication("username", "token");
    assertEquals("username", getContext().getAuthentication().getName());
    assertEquals("token", getContext().getAuthentication().getCredentials());
  }

  @ParameterizedTest
  @MethodSource("testHtmlToText_arguments")
  void testHtmlToText(String html, String expected) {
    assertEquals(expected, htmlToText(html));
  }

  private static Stream<Arguments> testHtmlToText_arguments() {
    return Stream.of(
        Arguments.of(null, null),
        Arguments.of("", ""),
        Arguments.of(
            "<span style=\"font-size: 12px; font-family: Arial;\">&quot;Текст в кавычках&quot;<br /> </span>",
            "\"Текст в кавычках\""
        ),
        Arguments.of(
            "<span style=\"font-size: 12px; font-family: Arial;\">&lt;Текст в одинарных треугольных кавычках&gt;<br /> </span><span style=\"font-size: 12px;\"><span style=\"font-size: 11pt; font-family: Arial;\">",
            "<Текст в одинарных треугольных кавычках>"
        ),
        Arguments.of(
            "<span style=\"font-size: 12px;\"></span>&laquo;Текст в двойных треугольных кавычках&raquo;</span><br /> </span>",
            "«Текст в двойных треугольных кавычках»"
        ),
        Arguments.of(
            "<span style=\"font-size: 12px;\"></span>Текст со всеми UTF пробелами:\t               <- 16 пробелов</span><br /> </span>",
            "Текст со всеми UTF пробелами:                <- 16 пробелов"
        ),
        Arguments.of(
            "Многострочное примечание с лишними переносами<br/><br/><br/>Строка 2\n\n\nСтрока 3",
            "Многострочное примечание с лишними переносами\nСтрока 2\nСтрока 3"
        )
    );
  }

  @ParameterizedTest
  @MethodSource("testAbbreviate_arguments")
  void testAbbreviate(String actual, String expected) {
    assertEquals(expected, abbreviate(actual));
  }

  private static Stream<Arguments> testAbbreviate_arguments() {
    return Stream.of(
        Arguments.of(null, null),
        Arguments.of("", null),
        Arguments.of("одноСловоНеСокращается", "ОдноСловоНеСокращается"),
        Arguments.of("Департамент по работе с клиентами рыночных отраслей", "ДРКРО"),
        Arguments.of("Дирекция финансового консультирования", "ДФК"),
        Arguments.of("Управление документарного бизнеса", "УДБ"),
        Arguments.of("Управление \"Технологии взыскания\"", "УТВ"),
        Arguments.of("Административно-правовой отдел", "АПО")
    );
  }

  @ParameterizedTest
  @MethodSource("testToLongArray_arguments")
  void testToLongArray(Collection<Long> values, Long[] expected) {
    assertArrayEquals(expected, toLongArray(values));
  }

  private static Stream<Arguments> testToLongArray_arguments() {
    return Stream.of(
        Arguments.of(emptyList(), new Long[]{}),
        Arguments.of(List.of(6L, 66L, 666L), new Long[]{6L, 66L, 666L})
    );
  }

  @ParameterizedTest
  @MethodSource("testToStringArray_arguments")
  void testToStringArray(Collection<String> values, String[] expected) {
    assertArrayEquals(expected, toStringArray(values));
  }

  private static Stream<Arguments> testToStringArray_arguments() {
    return Stream.of(
        Arguments.of(emptyList(), new String[]{}),
        Arguments.of(List.of("6", "66", "666"), new String[]{"6", "66", "666"})
    );
  }

  @ParameterizedTest
  @MethodSource("testToLongSet_arguments")
  void testToLongSet(Collection<TestDTO> values, Function<TestDTO, Long> mapper, Set<Long> expected) {
    assertEquals(expected, toLongSet(values, mapper));
  }

  private static Stream<Arguments> testToLongSet_arguments() {
    var mapper = (Function<TestDTO, Long>) TestDTO::getId;
    var dto6 = new TestDTO();
    dto6.setId(6L);
    var dto66 = new TestDTO();
    dto66.setId(66L);
    var dto666 = new TestDTO();
    dto666.setId(666L);
    return Stream.of(
        Arguments.of(emptyList(), mapper, emptySet()),
        Arguments.of(List.of(dto6), mapper, Set.of(6L)),
        Arguments.of(List.of(dto6, dto66), mapper, Set.of(6L, 66L)),
        Arguments.of(List.of(dto6, dto66, dto666), mapper, Set.of(6L, 66L, 666L))
    );
  }

  @Test
  void testSpanString() {
    assertEquals("LazySpan(00000000000000000000000000000000/0000000000000000)", spanString());
  }
}
