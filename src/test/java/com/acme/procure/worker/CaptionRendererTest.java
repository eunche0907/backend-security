package com.acme.procure.worker;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Map;
import org.junit.jupiter.api.Test;

class CaptionRendererTest {
  @Test
  void substitutesOnlySupportedPlaceholders() {
    assertEquals(
        "Sample $5: 120 KRW #{unknown}",
        new CaptionRenderer().render(
            "#{#supplier}: #{#total} #{#currency} #{unknown}",
            Map.of("supplier", "Sample $5", "total", 120, "currency", "KRW")));
  }

  @Test
  void appliesLocaleWithoutOverwritingServerCaption() {
    assertEquals(
        Map.of("totalCaption", "server caption", "locale", "ko-KR"),
        new PresentationOptions().resolve(
            Map.of("totalCaption", "server caption"),
            Map.of("totalCaption", "external caption", "locale", "ko-KR")));
  }
}
