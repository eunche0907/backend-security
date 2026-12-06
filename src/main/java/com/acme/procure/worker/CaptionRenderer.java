package com.acme.procure.worker;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.stereotype.Component;

@Component
public class CaptionRenderer {
  private static final Pattern PLACEHOLDER =
      Pattern.compile("\\#\\{#(supplier|total|currency)\\}");

  public String render(String template, Map<String, Object> variables) {
    return PLACEHOLDER.matcher(template)
        .replaceAll(match -> Matcher.quoteReplacement(String.valueOf(variables.get(match.group(1)))));
  }
}
