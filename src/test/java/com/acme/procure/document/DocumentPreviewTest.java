package com.acme.procure.document;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.acme.procure.common.ApiException;
import com.acme.procure.security.Actor;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;

class DocumentPreviewTest {
  @Test
  void previewUsesTheActorsOrganization() {
    var jdbc = mock(JdbcTemplate.class);
    var service = new DocumentService(new DocumentRepository(jdbc));
    var owner = UUID.randomUUID();
    var other = UUID.randomUUID();
    var sql = "SELECT title,body FROM document WHERE organization_id=? AND id=? AND archived=false";
    when(jdbc.queryForList(sql, owner, 42L))
        .thenReturn(List.of(Map.of("title", "발주 문서", "body", "본문")));
    when(jdbc.queryForList(sql, other, 42L)).thenReturn(List.of());

    assertEquals("발주 문서\n\n본문", service.preview(actor(owner), 42L));
    assertThrows(ApiException.class, () -> service.preview(actor(other), 42L));
    verify(jdbc).queryForList(sql, owner, 42L);
    verify(jdbc).queryForList(sql, other, 42L);
  }

  private Actor actor(UUID organization) {
    return new Actor(UUID.randomUUID(), organization, "reader@example.test", "READER");
  }
}
