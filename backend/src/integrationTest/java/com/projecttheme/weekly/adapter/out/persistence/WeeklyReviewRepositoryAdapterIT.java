package com.projecttheme.weekly.adapter.out.persistence;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.weekly.domain.WeeklyNotePanel;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@Testcontainers
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import({WeeklyReviewRepositoryAdapter.class, WeeklyReviewRepositoryAdapterIT.ClockTestConfig.class})
class WeeklyReviewRepositoryAdapterIT {

  @Container
  static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:19-alpine");

  @DynamicPropertySource
  static void registerPostgresProperties(DynamicPropertyRegistry registry) {
    registry.add("spring.datasource.url", postgres::getJdbcUrl);
    registry.add("spring.datasource.username", postgres::getUsername);
    registry.add("spring.datasource.password", postgres::getPassword);
  }

  @Autowired private WeeklyReviewRepositoryAdapter adapter;

  private static final LocalDate WEEK_START = LocalDate.of(2026, 12, 21);

  @Test
  void addsAndFindsFocusEntriesInInsertionOrder() {
    adapter.addNoteEntry(WEEK_START, WeeklyNotePanel.FOCUS, "Ship the weekly review");
    adapter.addNoteEntry(WEEK_START, WeeklyNotePanel.FOCUS, "Ship the quarterly review too");

    assertThat(adapter.findNoteEntries(WEEK_START, WeeklyNotePanel.FOCUS))
        .containsExactly("Ship the weekly review", "Ship the quarterly review too");
  }

  @Test
  void findNoteEntriesIsEmptyWhenNothingSavedYet() {
    assertThat(adapter.findNoteEntries(WEEK_START, WeeklyNotePanel.FOCUS)).isEmpty();
  }

  @Test
  void panelsAreKeptIndependentForTheSameWeek() {
    adapter.addNoteEntry(WEEK_START, WeeklyNotePanel.FOCUS, "Ship the weekly review");
    adapter.addNoteEntry(WEEK_START, WeeklyNotePanel.READING, "Atomic Habits, ch. 3");
    adapter.addNoteEntry(WEEK_START, WeeklyNotePanel.TODO, "Finish the taxes");

    assertThat(adapter.findNoteEntries(WEEK_START, WeeklyNotePanel.FOCUS))
        .containsExactly("Ship the weekly review");
    assertThat(adapter.findNoteEntries(WEEK_START, WeeklyNotePanel.READING))
        .containsExactly("Atomic Habits, ch. 3");
    assertThat(adapter.findNoteEntries(WEEK_START, WeeklyNotePanel.TODO))
        .containsExactly("Finish the taxes");
  }

  @Test
  void addsAndFindsWinsInInsertionOrder() {
    adapter.addWin(WEEK_START, "Hit every workout");
    adapter.addWin(WEEK_START, "Finished the weekly review feature");

    assertThat(adapter.findWins(WEEK_START))
        .containsExactly("Hit every workout", "Finished the weekly review feature");
  }

  @Test
  void findWinsIsEmptyWhenNoneAddedYet() {
    assertThat(adapter.findWins(WEEK_START)).isEmpty();
  }

  @TestConfiguration
  static class ClockTestConfig {
    @Bean
    Clock clock() {
      return Clock.fixed(Instant.parse("2026-12-22T12:00:00Z"), ZoneId.of("America/Chicago"));
    }
  }
}
