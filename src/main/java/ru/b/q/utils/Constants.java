package ru.b.q.utils;

import static lombok.AccessLevel.PRIVATE;

import lombok.NoArgsConstructor;

@NoArgsConstructor(access = PRIVATE)
public class Constants {

  public static final String LF = "\n";
  public static final String EMPTY = "";
  public static final String SPACE = " ";
  public static final String COMMA = ",";
  public static final String COMMA_SPACE = COMMA + SPACE;
  public static final String COLON = ":";
  public static final String COLON_SPACE = COLON + SPACE;
  public static final String SEMICOLON = ";";
  public static final String SEMICOLON_LF = SEMICOLON + LF;
  public static final String SEMICOLON_SPACE = SEMICOLON + SPACE;
  public static final String DOT = ".";
  public static final String QUOTE = "\"";
  public static final String SLASH = "/";
  public static final String UNDERSCORE = "_";
}
