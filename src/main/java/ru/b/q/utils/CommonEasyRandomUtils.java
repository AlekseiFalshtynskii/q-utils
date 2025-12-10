package ru.b.q.utils;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.concurrent.ThreadLocalRandom.current;
import static lombok.AccessLevel.PRIVATE;
import static org.apache.commons.collections4.CollectionUtils.size;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Collection;
import java.util.List;
import lombok.NoArgsConstructor;
import org.jeasy.random.EasyRandom;
import org.jeasy.random.EasyRandomParameters;
import org.jeasy.random.randomizers.range.DoubleRangeRandomizer;
import org.jeasy.random.randomizers.range.FloatRangeRandomizer;
import org.jeasy.random.randomizers.range.IntegerRangeRandomizer;
import org.jeasy.random.randomizers.range.LocalDateRangeRandomizer;
import org.jeasy.random.randomizers.range.LocalDateTimeRangeRandomizer;
import org.jeasy.random.randomizers.range.LongRangeRandomizer;

@SuppressWarnings("unused")
@NoArgsConstructor(access = PRIVATE)
public class CommonEasyRandomUtils {

  private static final int SIZE = 3;

  private static final EasyRandom EASY_RANDOM = new EasyRandom(
      new EasyRandomParameters()
          .collectionSizeRange(1, SIZE)
          .stringLengthRange(6, 6)
          .dateRange(LocalDate.now().minusYears(1), LocalDate.now().plusYears(1))
          .randomize(Integer.class, new IntegerRangeRandomizer(100, 1000))
          .randomize(Long.class, new LongRangeRandomizer(100L, 1000L))
          .randomize(Float.class, new FloatRangeRandomizer(100f, 1000f))
          .randomize(Double.class, new DoubleRangeRandomizer(100.0, 1000.0))
          .randomize(LocalDate.class, new LocalDateRangeRandomizer(
              LocalDate.now().minusYears(1),
              LocalDate.now().plusYears(1))
          )
          .randomize(LocalDateTime.class, new LocalDateTimeRangeRandomizer(
              LocalDateTime.of(LocalDate.now(), LocalTime.MIN),
              LocalDateTime.of(LocalDate.now(), LocalTime.MAX))
          )
  );

  public static Boolean randomBoolean() {
    return randomObject(Boolean.class);
  }

  public static Byte randomByte() {
    return randomObject(Byte.class);
  }

  public static Short randomShort() {
    return randomObject(Short.class);
  }

  public static Integer randomInteger() {
    return randomObject(Integer.class);
  }

  public static Long randomLong() {
    return randomObject(Long.class);
  }

  public static Float randomFloat() {
    return randomObject(Float.class);
  }

  public static Double randomDouble() {
    return randomObject(Double.class);
  }

  public static BigInteger randomBigInteger() {
    return BigInteger.valueOf(randomLong());
  }

  public static BigDecimal randomBigDecimal() {
    return BigDecimal.valueOf(randomDouble());
  }

  public static String randomString() {
    return randomObject(String.class);
  }

  public static LocalDate randomLocalDate() {
    return randomObject(LocalDate.class);
  }

  public static LocalTime randomLocalTime() {
    return randomObject(LocalTime.class);
  }

  public static LocalDateTime randomLocalDateTime() {
    return randomObject(LocalDateTime.class);
  }

  public static byte[] randomByteArray() {
    return randomString().getBytes(UTF_8);
  }

  public static List<Byte> randomBytes() {
    return randomObjects(Byte.class);
  }

  public static List<Short> randomShorts() {
    return randomObjects(Short.class);
  }

  public static List<Integer> randomIntegers() {
    return randomObjects(Integer.class);
  }

  public static List<Long> randomLongs() {
    return randomObjects(Long.class);
  }

  public static List<Float> randomFloats() {
    return randomObjects(Float.class);
  }

  public static List<Double> randomDoubles() {
    return randomObjects(Double.class);
  }

  public static List<BigInteger> randomBigIntegers() {
    return randomObjects(Long.class).stream().map(BigInteger::valueOf).toList();
  }

  public static List<BigDecimal> randomBigDecimals() {
    return randomObjects(Long.class).stream().map(BigDecimal::valueOf).toList();
  }

  public static List<String> randomStrings() {
    return randomObjects(String.class);
  }

  public static List<LocalDate> randomLocalDates() {
    return randomObjects(LocalDate.class);
  }

  public static List<LocalTime> randomLocalTimes() {
    return randomObjects(LocalTime.class);
  }

  public static List<LocalDateTime> randomLocalDateTimes() {
    return randomObjects(LocalDateTime.class);
  }

  public static <T> T randomChoice(Collection<T> values) {
    return values.stream().skip(current().nextLong(size(values))).findFirst().orElse(null);
  }

  public static <T> T randomObject(Class<T> type) {
    return EASY_RANDOM.nextObject(type);
  }

  public static <T> List<T> randomObjects(Class<T> type) {
    return randomObjects(type, SIZE);
  }

  public static <T> List<T> randomObjects(Class<T> type, int size) {
    return EASY_RANDOM.objects(type, size).toList();
  }
}
