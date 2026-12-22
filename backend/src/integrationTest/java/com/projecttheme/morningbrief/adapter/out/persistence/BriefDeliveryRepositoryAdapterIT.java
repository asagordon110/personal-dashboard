package com.projecttheme.morningbrief.adapter.out.persistence;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Instant;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@Testcontainers
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(BriefDeliveryRepositoryAdapter.class)
class BriefDeliveryRepositoryAdapterIT {

  @Container
  static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:19-alpine");

  @DynamicPropertySource
  static void registerPostgresProperties(DynamicPropertyRegistry registry) {
    registry.add("spring.datasource.url", postgres::getJdbcUrl);
    registry.add("spring.datasource.username", postgres::getUsername);
    registry.add("spring.datasource.password", postgres::getPassword);
  }

  @Autowired private BriefDeliveryRepositoryAdapter adapter;

  private static final LocalDate DATE = LocalDate.of(2026, 12, 22);

  @Test
  void doesNotExistForADateBeforeAnyDeliveryIsRecorded() {
    assertThat(adapter.existsForDate(DATE)).isFalse();
  }

  @Test
  void existsForADateAfterRecordingDelivery() {
    adapter.recordDelivery(DATE, Instant.parse("2026-12-22T12:00:00Z"));

    assertThat(adapter.existsForDate(DATE)).isTrue();
  }

  @Test
  void doesNotExistForADifferentDateAfterRecordingDelivery() {
    adapter.recordDelivery(DATE, Instant.parse("2026-12-22T12:00:00Z"));

    assertThat(adapter.existsForDate(DATE.plusDays(1))).isFalse();
  }

  @Test
  void recordingDeliveryTwiceForTheSameDateViolatesTheUniqueConstraint() {
    adapter.recordDelivery(DATE, Instant.parse("2026-12-22T12:00:00Z"));

    assertThrows(
        Exception.class, () -> adapter.recordDelivery(DATE, Instant.parse("2026-12-22T12:05:00Z")));
  }
}
