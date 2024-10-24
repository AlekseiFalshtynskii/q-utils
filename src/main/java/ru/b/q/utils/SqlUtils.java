package ru.b.q.utils;

import static com.google.common.collect.Iterables.partition;
import static java.util.Collections.emptyList;
import static java.util.Objects.isNull;
import static lombok.AccessLevel.PRIVATE;
import static org.apache.commons.lang3.ObjectUtils.isEmpty;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = PRIVATE)
public class SqlUtils {

  static final int MAX_EXPRESSIONS_NUMBER = 6_666;

  public static Integer getIntOrNull(ResultSet rs, String column) {
    try {
      var value = rs.getInt(column);
      return rs.wasNull() ? null : value;
    } catch (SQLException e) {
      return null;
    }
  }

  public static Long getLongOrNull(ResultSet rs, String column) {
    try {
      var value = rs.getLong(column);
      return rs.wasNull() ? null : value;
    } catch (SQLException e) {
      return null;
    }
  }

  public static Double getDoubleOrNull(ResultSet rs, String column) {
    try {
      var value = rs.getDouble(column);
      return rs.wasNull() ? null : value;
    } catch (SQLException e) {
      return null;
    }
  }

  public static String getStringOrNull(ResultSet rs, String column) {
    try {
      var value = rs.getString(column);
      return isEmpty(value) ? null : value;
    } catch (SQLException e) {
      return null;
    }
  }

  public static LocalDate getLocalDateOrNull(ResultSet rs, String column) {
    try {
      var date = rs.getDate(column);
      return rs.wasNull() || isNull(date) ? null : date.toLocalDate();
    } catch (SQLException e) {
      return null;
    }
  }

  public static LocalDateTime getLocalDateTimeOrNull(ResultSet rs, String column) {
    try {
      var date = rs.getDate(column);
      var time = rs.getTime(column);
      return rs.wasNull() || isNull(date) || isNull(time) ? null : date.toLocalDate().atTime(time.toLocalTime());
    } catch (SQLException e) {
      return null;
    }
  }

  public static <T, L> List<T> requestElementsIn(Collection<L> ids, Function<Collection<L>, List<T>> mapper) {
    return handleElementsIn(ids, mapper, MAX_EXPRESSIONS_NUMBER);
  }

  public static <T, L> List<T> requestElementsIn(Collection<L> ids, Function<Collection<L>, List<T>> mapper, int size) {
    return handleElementsIn(ids, mapper, size);
  }

  private static <T, L> List<T> handleElementsIn(Collection<L> ids, Function<Collection<L>, List<T>> mapper, int size) {
    if (isEmpty(ids)) {
      return emptyList();
    }
    if (ids.size() > size) {
      return divideListIntoPartsElements(ids, size).stream()
          .map(mapper)
          .flatMap(Collection::stream)
          .toList();
    }
    return mapper.apply(ids);
  }

  public static <T> List<List<T>> divideListIntoPartsElements(Collection<T> targetCollection) {
    return divideListIntoPartsElements(targetCollection, MAX_EXPRESSIONS_NUMBER);
  }

  public static <T> List<List<T>> divideListIntoPartsElements(Collection<T> targetCollection, int size) {
    if (isEmpty(targetCollection)) {
      return emptyList();
    }
    var listIterable = partition(targetCollection, size);

    var result = new ArrayList<List<T>>();

    for (var part : listIterable) {
      result.add(part);
    }
    return result;
  }
}
