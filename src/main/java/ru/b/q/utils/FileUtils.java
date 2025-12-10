package ru.b.q.utils;

import static java.net.URLEncoder.encode;
import static java.nio.charset.StandardCharsets.UTF_8;
import static lombok.AccessLevel.PRIVATE;
import static org.springframework.http.HttpHeaders.CONTENT_DISPOSITION;
import static org.springframework.http.MediaType.APPLICATION_OCTET_STREAM;
import static org.springframework.http.ResponseEntity.ok;

import lombok.NoArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;

@NoArgsConstructor(access = PRIVATE)
public class FileUtils {

  public static ResponseEntity<byte[]> toSimpleFileResponse(String fileName, byte[] content) {
    var responseHeaders = new HttpHeaders();
    responseHeaders.setContentType(APPLICATION_OCTET_STREAM);
    responseHeaders.set(CONTENT_DISPOSITION, "attachment; filename*=utf-8''" + encode(fileName, UTF_8));
    return ok().headers(responseHeaders).body(content);
  }

  public static String getFileName(ResponseEntity<byte[]> responseEntity) {
    return responseEntity.getHeaders().getContentDisposition().getFilename();
  }
}
