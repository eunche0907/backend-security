package com.acme.procure.operations;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Map;
import org.junit.jupiter.api.Test;

class SupportControllerTest {
  @Test
  void bundleReturnsOnlyServiceName() {
    assertEquals(Map.of("service", "procureflow"), new SupportController().bundle());
  }
}
