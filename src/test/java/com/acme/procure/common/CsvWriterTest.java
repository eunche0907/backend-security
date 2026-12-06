package com.acme.procure.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class CsvWriterTest {
  @Test
  void exportsTextSafelyAndPreservesNumbers() {
    assertEquals(
        "name,amount\r\n\"'=text\",\"-20\"\r\n\"A,\"\"B\"\"\",\"10\"\r\n",
        CsvWriter.write(
            List.of("name", "amount"),
            List.of(Map.of("name", "=text", "amount", -20), Map.of("name", "A,\"B\"", "amount", 10))));
  }
}
