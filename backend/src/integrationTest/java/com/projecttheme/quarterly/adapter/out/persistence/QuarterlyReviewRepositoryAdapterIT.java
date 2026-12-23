package com.projecttheme.quarterly.adapter.out.persistence;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.quarterly.domain.QuarterlyNotePanel;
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
  void addsAndFindsReadingEntriesForAPeriod() {
    assertThat(adapter.findNoteEntries(2026, 4, QuarterlyNotePanel.READING)).isEmpty();

    adapter.addNoteEntry(2026, 4, QuarterlyNotePanel.READING, "Reading Atomic Habits");

    assertThat(adapter.findNoteEntries(2026, 4, QuarterlyNotePanel.READING))
        .containsExactly("Reading Atomic Habits");
  }

  @Test
  void panelsAreKeptIndependentForTheSamePeriod() {
    adapter.addNoteEntry(2026, 1, QuarterlyNotePanel.READING, "First draft");
    adapter.addNoteEntry(2026, 1, QuarterlyNotePanel.IMPROVEMENT, "Sleep earlier");

    assertThat(adapter.findNoteEntries(2026, 1, QuarterlyNotePanel.READING))
        .containsExactly("First draft");
    assertThat(adapter.findNoteEntries(2026, 1, QuarterlyNotePanel.IMPROVEMENT))
        .containsExactly("Sleep earlier");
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
