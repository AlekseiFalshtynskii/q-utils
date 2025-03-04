package ru.b.q.utils;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static ru.b.q.utils.Constants.EMPTY;
import static ru.b.q.utils.ObjectMapperUtils.read;
import static ru.b.q.utils.ObjectMapperUtils.readList;
import static ru.b.q.utils.ObjectMapperUtils.readMap;
import static ru.b.q.utils.ObjectMapperUtils.readSet;
import static ru.b.q.utils.ObjectMapperUtils.toJsonNode;
import static ru.b.q.utils.ObjectMapperUtils.writeValueAsString;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import ru.b.q.utils.dto.TestDTO;

class ObjectMapperUtilsTest {

  @Test
  void testWriteValueAsString() {
    assertDoesNotThrow(() -> writeValueAsString(new Object()));
  }

  @Test
  void testWriteValueAsString_exception() {
    assertNull(writeValueAsString(System.out));
  }

  @Test
  void testRead() {
    assertDoesNotThrow(() -> read(EMPTY, "dto.json", TestDTO.class));
  }

  @Test
  void testRead_jsonPath() {
    assertDoesNotThrow(() -> read("/dto.json", TestDTO.class));
  }

  @Test
  void testRead_exception() {
    assertThrows(IllegalArgumentException.class, () -> read("/undefined.json", TestDTO.class));
  }

  @Test
  void testReadList() {
    assertDoesNotThrow(() -> readList(EMPTY, "dto_list.json", TestDTO.class));
  }

  @Test
  void testReadList_jsonPath() {
    assertDoesNotThrow(() -> readList("/dto_list.json", TestDTO.class));
  }

  @Test
  void testReadList_exception() {
    assertThrows(IllegalArgumentException.class, () -> readList("/undefined.json", TestDTO.class));
  }

  @Test
  void testReadSet() {
    assertDoesNotThrow(() -> readSet(EMPTY, "dto_set.json", TestDTO.class));
  }

  @Test
  void testReadSet_jsonPath() {
    assertDoesNotThrow(() -> readSet("/dto_set.json", TestDTO.class));
  }

  @Test
  void testReadSet_exception() {
    assertThrows(IllegalArgumentException.class, () -> readSet("/undefined.json", TestDTO.class));
  }

  @Test
  void testReadMap() {
    assertDoesNotThrow(() -> readMap(EMPTY, "dto_map.json", Long.class, TestDTO.class));
  }

  @Test
  void testReadMap_jsonPath() {
    assertDoesNotThrow(() -> readMap("/dto_map.json", Long.class, TestDTO.class));
  }

  @Test
  void testReadMap_exception() {
    assertThrows(IllegalArgumentException.class, () -> readMap("/undefined.json", Long.class, TestDTO.class));
  }

  @Test
  void testToJsonNode() {
    var dto = new TestDTO();
    dto.setId(666L);
    dto.setName("Baphomet");
    dto.setValue(BigDecimal.valueOf(666));
    assertDoesNotThrow(() -> toJsonNode(dto));
  }
}
