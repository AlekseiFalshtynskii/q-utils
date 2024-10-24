package ru.b.q.utils;

import static java.nio.charset.StandardCharsets.UTF_8;
import static lombok.AccessLevel.PRIVATE;
import static org.springframework.util.FileCopyUtils.copyToString;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import lombok.NoArgsConstructor;
import lombok.SneakyThrows;

@NoArgsConstructor(access = PRIVATE)
public class ResourceReader {

  @SneakyThrows
  public static String readFileToString(String path) {
    try (var reader = getReader(path)) {
      return copyToString(reader);
    }
  }

  public static Reader getReader(String path) {
    return new InputStreamReader(getInputStream(path), UTF_8);
  }

  public static InputStream getInputStream(String path) {
    return ResourceReader.class.getResourceAsStream(path.replaceFirst("^([^/])", "/$1"));
  }
}
