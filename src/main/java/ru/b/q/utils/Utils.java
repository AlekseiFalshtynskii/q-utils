package ru.b.q.utils;

import static java.util.Objects.isNull;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toSet;
import static lombok.AccessLevel.PRIVATE;
import static org.apache.commons.collections4.CollectionUtils.size;
import static org.apache.commons.lang3.ObjectUtils.isEmpty;
import static org.apache.commons.lang3.StringUtils.capitalize;
import static org.apache.commons.lang3.StringUtils.length;
import static org.jsoup.Jsoup.parse;
import static org.springframework.security.core.context.SecurityContextHolder.getContext;
import static org.springframework.security.core.userdetails.User.withUsername;
import static ru.b.q.utils.Constants.EMPTY;
import static ru.b.q.utils.Constants.LF;
import static ru.b.q.utils.Constants.QUOTE;
import static ru.b.q.utils.Constants.SPACE;

import io.opentelemetry.api.trace.Span;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Stream;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;

@NoArgsConstructor(access = PRIVATE)
@Slf4j
public class Utils {

  public static void setAuthentication(String username, String token) {
    if (isNull(getContext().getAuthentication())) {
      var user = withUsername(username)
          .password(EMPTY)
          .authorities("N/A")
          .build();
      getContext().setAuthentication(new PreAuthenticatedAuthenticationToken(user, token));
    }
  }

  public static String htmlToText(String html) {
    if (isEmpty(html)) {
      return html;
    }
    return Stream.of(parse(html).wholeText().split(LF))
        .map(s -> s.replaceAll("\\h", SPACE))
        .map(String::strip)
        .filter(StringUtils::isNotBlank)
        .collect(joining(LF));
  }

  public static String abbreviate(String value) {
    if (isEmpty(value)) {
      return null;
    }
    var words = value.split("[\\s-]");
    if (size(words) == 1) {
      return capitalize(words[0]);
    }
    return Stream.of(words)
        .filter(s -> s.length() > 2)
        .map(s -> s.replaceAll(QUOTE, EMPTY))
        .map(s -> s.charAt(0))
        .map(String::valueOf)
        .map(String::toUpperCase)
        .collect(joining());
  }

  public static Long[] toLongArray(Collection<Long> values) {
    if (isEmpty(values)) {
      return new Long[]{};
    }
    return values.toArray(new Long[]{});
  }

  public static String[] toStringArray(Collection<String> values) {
    if (isEmpty(values)) {
      return new String[]{};
    }
    return values.toArray(new String[]{});
  }

  public static <T> Set<Long> toLongSet(Collection<T> dataList, Function<T, Long> mapper) {
    return dataList.stream().map(mapper).filter(Objects::nonNull).collect(toSet());
  }

  public static String spanString() {
    return "LazySpan(%s/%s)".formatted(
        Span.current().getSpanContext().getTraceId(),
        Span.current().getSpanContext().getSpanId()
    );
  }
}
