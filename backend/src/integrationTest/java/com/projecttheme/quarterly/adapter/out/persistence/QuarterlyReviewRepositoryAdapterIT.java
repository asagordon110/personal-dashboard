package com.projecttheme.quarterly.adapter.out.persistence;

import static org.assertj.core.api.Assertions.assertThat;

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
@Import(QuarterlyReviewRepositoryAdapter.class)
class QuarterlyReviewRepositoryAdapterIT {

  @Container
  static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:19-alpine");

  @DynamicPropertySource
  static void registerPostgresProperties(DynamicPropertyRegistry registry) {
    registry.add("spring.datasource.url", postgres::getJdbcUrl);
    registry.add("spring.datasource.username", postgres::getUsername);
    registry.add("spring.datasource.password", postgres::getPassword);
  }

  @Autowired private QuarterlyReviewRepositoryAdapter adapter;

  @Test
  void savesAndFindsTheReadingForAPeriod() {
    assertThat(adapter.findReading(2026, 4)).isEmpty();

    adapter.saveReading(2026, 4, "Reading Atomic Habits");

    assertThat(adapter.findReading(2026, 4)).contains("Reading Atomic Habits");
  }

  @Test
  void updatingTheReadingOverwritesThePreviousValue() {
    adapter.saveReading(2026, 1, "First draft");

    adapter.saveReading(2026, 1, "Final draft");

    assertThat(adapter.findReading(2026, 1)).contains("Final draft");
  }

  @Test
  void addsWinsInOrderScopedToThePeriod() {
    adapter.addWin(2026, 2, "Shipped the dashboard");
    adapter.addWin(2026, 2, "Ran a 10k");
    adapter.addWin(2026, 3, "Different quarter win");

    assertThat(adapter.findWins(2026, 2)).containsExactly("Shipped the dashboard", "Ran a 10k");
    assertThat(adapter.findWins(2026, 3)).containsExactly("Different quarter win");
  }
}
