package ru.b.q.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static ru.b.q.utils.ResourceReader.getInputStream;
import static ru.b.q.utils.ResourceReader.getReader;
import static ru.b.q.utils.ResourceReader.readFileToString;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class ResourceReaderTest {

  @ParameterizedTest
  @MethodSource("test_arguments")
  void testReadFileToString(String path) {
    assertEquals("content", readFileToString(path).trim());
  }

  @ParameterizedTest
  @MethodSource("test_arguments")
  void testGetReader(String path) {
    assertNotNull(getReader(path));
  }

  @ParameterizedTest
  @MethodSource("test_arguments")
  void testGetInputStream(String path) {
    assertNotNull(getInputStream(path));
  }

  private static Stream<Arguments> test_arguments() {
    return Stream.of(
        Arguments.of("/resource.txt"),
        Arguments.of("resource.txt")
    );
  }

  @ParameterizedTest
  @MethodSource("test_exception_arguments")
  void testReadFileToString_exception(String path) {
    assertThrows(Exception.class, () -> readFileToString(path));
  }

  private static Stream<Arguments> test_exception_arguments() {
    return Stream.of(
        Arguments.of("/undefined.txt"),
        Arguments.of("undefined.txt")
    );
  }
}
