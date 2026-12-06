package com.acme.procure.reporting;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.startsWith;
import static org.mockito.Mockito.*;

import com.acme.procure.common.ApiException;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;

class AggregateQueryTest {
  private final JdbcTemplate jdbc = mock(JdbcTemplate.class);
  private final AggregateQuery query = new AggregateQuery(jdbc);
  private final UUID organization = UUID.randomUUID();

  @Test
  void acceptsSupportedDimensions() {
    query.execute(organization, "department");
    query.execute(organization, "status");
    verify(jdbc).queryForList(startsWith("SELECT department AS label"), eq(organization));
    verify(jdbc).queryForList(startsWith("SELECT status AS label"), eq(organization));
  }

  @Test
  void rejectsUnsupportedDimensionBeforeQuerying() {
    assertThrows(ApiException.class, () -> query.execute(organization, "unknown"));
    verifyNoInteractions(jdbc);
  }
}
