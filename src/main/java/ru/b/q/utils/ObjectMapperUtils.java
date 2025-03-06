package ru.b.q.utils;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;
import static com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES;
import static java.io.File.separator;
import static java.time.format.DateTimeFormatter.ISO_DATE;
import static java.time.format.DateTimeFormatter.ISO_DATE_TIME;
import static lombok.AccessLevel.PRIVATE;
import static ru.b.q.utils.ResourceReader.getInputStream;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.NoArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

@NoArgsConstructor(access = PRIVATE)
@Slf4j
public class ObjectMapperUtils {

  public static final ObjectMapper OBJECT_MAPPER = new ObjectMapper()
      .registerModule(new JavaTimeModule()
          .addSerializer(LocalDate.class, new LocalDateSerializer(ISO_DATE))
          .addDeserializer(LocalDate.class, new LocalDateDeserializer(ISO_DATE))
          .addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(ISO_DATE_TIME))
          .addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(ISO_DATE_TIME)))
      .setSerializationInclusion(NON_NULL)
      .configure(FAIL_ON_UNKNOWN_PROPERTIES, false);

  public static String writeValueAsString(Object value) {
    try {
      return OBJECT_MAPPER.writeValueAsString(value);
    } catch (JsonProcessingException e) {
      log.error("JsonProcessingException", e);
      return null;
    }
  }

  public static <T> T read(String path, String json, Class<T> type) {
    return read(path + separator + json, type);
  }

  @SneakyThrows
  public static <T> T read(String jsonPath, Class<T> type) {
    return OBJECT_MAPPER.readValue(getInputStream(jsonPath), type);
  }

  public static <T> List<T> readList(String path, String json, Class<T> type) {
    return readList(path + separator + json, type);
  }

  @SneakyThrows
  public static <T> List<T> readList(String jsonPath, Class<T> type) {
    return OBJECT_MAPPER.readValue(getInputStream(jsonPath),
        OBJECT_MAPPER.getTypeFactory().constructCollectionType(List.class, type)
    );
  }

  public static <T> Set<T> readSet(String path, String json, Class<T> type) {
    return readSet(path + separator + json, type);
  }

  @SneakyThrows
  public static <T> Set<T> readSet(String jsonPath, Class<T> type) {
    return OBJECT_MAPPER.readValue(getInputStream(jsonPath),
        OBJECT_MAPPER.getTypeFactory().constructCollectionType(Set.class, type)
    );
  }

  public static <K, T> Map<K, T> readMap(String path, String json, Class<K> key, Class<T> type) {
    return readMap(path + separator + json, key, type);
  }

  @SneakyThrows
  public static <K, T> Map<K, T> readMap(String jsonPath, Class<K> key, Class<T> type) {
    return OBJECT_MAPPER.readValue(getInputStream(jsonPath),
        OBJECT_MAPPER.getTypeFactory().constructMapType(HashMap.class, key, type)
    );
  }

  public static JsonNode toJsonNode(Object object) {
    return OBJECT_MAPPER.convertValue(object, JsonNode.class);
  }
}
