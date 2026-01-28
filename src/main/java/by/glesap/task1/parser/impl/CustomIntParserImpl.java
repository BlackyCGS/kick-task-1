package by.glesap.task1.parser.impl;

import by.glesap.task1.parser.CustomIntParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CustomIntParserImpl implements CustomIntParser {

  private static final Logger logger =
          LoggerFactory.getLogger(CustomIntParserImpl.class);

  private static final String INT_LINE_REGEX = "(?<!\\S)\\d+(?=$|;)";

  @Override
  public int[] parseIntArray(String line) {
    logger.info("parseIntArray(String line) called");
    Pattern pattern = Pattern.compile(INT_LINE_REGEX);
    Matcher matcher = pattern.matcher(line);
    List<Integer> list = new ArrayList<>();
    while (matcher.find()) {
      list.add(Integer.parseInt(matcher.group()));
    }
    int[] result = new int[list.size()];
    for (int i = 0; i < list.size(); i++) {
      result[i] = list.get(i);
    }
    return result;
  }
}
