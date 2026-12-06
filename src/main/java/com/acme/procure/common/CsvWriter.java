package com.acme.procure.common;

import java.util.List;
import java.util.Map;

public final class CsvWriter {
  private CsvWriter() {}

  public static String write(List<String> columns, List<Map<String, Object>> rows) {
    StringBuilder out = new StringBuilder(String.join(",", columns)).append("\r\n");
    for (Map<String, Object> row : rows) {
      out.append(
              columns.stream()
                  .map(c -> cell(row.get(c)))
                  .collect(java.util.stream.Collectors.joining(",")))
          .append("\r\n");
    }
    return out.toString();
  }

  private static String cell(Object value) {
    String text = String.valueOf(value == null ? "" : value);
    if (value instanceof String && needsTextPrefix(text)) {
      text = "'" + text;
    }
    return "\"" + text.replace("\"", "\"\"") + "\"";
  }

  private static boolean needsTextPrefix(String text) {
    if (text.isEmpty()) return false;
    if ("\t\r\n".indexOf(text.charAt(0)) >= 0) return true;
    String trimmed = text.stripLeading();
    return !trimmed.isEmpty() && "=+-@＝＋－＠".indexOf(trimmed.charAt(0)) >= 0;
  }
}
