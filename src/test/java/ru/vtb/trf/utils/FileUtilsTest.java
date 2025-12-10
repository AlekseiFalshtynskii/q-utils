package ru.b.q.utils;

import static java.util.Objects.requireNonNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.http.HttpHeaders.CONTENT_DISPOSITION;
import static org.springframework.http.HttpHeaders.CONTENT_TYPE;
import static org.springframework.http.MediaType.APPLICATION_OCTET_STREAM;
import static ru.b.q.utils.FileUtils.getFileName;
import static ru.b.q.utils.FileUtils.toSimpleFileResponse;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class FileUtilsTest {

  @ParameterizedTest
  @MethodSource("testToSimpleFileResponse_arguments")
  void testToSimpleFileResponse(String fileName, String expected) {
    var content = "666".getBytes();
    var response = toSimpleFileResponse(fileName, content);
    var contentType = requireNonNull(response.getHeaders().get(CONTENT_TYPE));
    var contentDisposition = requireNonNull(response.getHeaders().get(CONTENT_DISPOSITION));

    assertEquals(2, response.getHeaders().size());
    assertEquals(1, contentType.size());
    assertEquals(APPLICATION_OCTET_STREAM.toString(), contentType.getFirst());
    assertEquals(1, contentDisposition.size());
    assertEquals(expected, contentDisposition.getFirst());
    assertEquals(content, response.getBody());
  }

  private static Stream<Arguments> testToSimpleFileResponse_arguments() {
    return Stream.of(
        Arguments.of("file", "attachment; filename*=utf-8''file"),
        Arguments.of("файл", "attachment; filename*=utf-8''%D1%84%D0%B0%D0%B9%D0%BB")
    );
  }

  @Test
  void testGetFileName() {
    assertEquals("q.txt", getFileName(toSimpleFileResponse("q.txt", "content".getBytes())));
  }
}
