package com.projecttheme.yearly.adapter.out.persistence;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.yearly.domain.FocusBucket;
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
@Import({
  YearlyVisionBoardRepositoryAdapter.class,
  YearlyWinRepositoryAdapter.class,
  FocusBucketRepositoryAdapter.class
})
class YearlyPersistenceIT {

  @Container
  static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:19-alpine");

  @DynamicPropertySource
  static void registerPostgresProperties(DynamicPropertyRegistry registry) {
    registry.add("spring.datasource.url", postgres::getJdbcUrl);
    registry.add("spring.datasource.username", postgres::getUsername);
    registry.add("spring.datasource.password", postgres::getPassword);
  }

  @Autowired private YearlyVisionBoardRepositoryAdapter boardAdapter;
  @Autowired private YearlyWinRepositoryAdapter winAdapter;
  @Autowired private FocusBucketRepositoryAdapter focusBucketAdapter;

  @Test
  void returnsEmptyStringWhenNoPanelRowExistsYetForTheYear() {
    assertThat(boardAdapter.getLifeVision(2031)).isEmpty();
  }

  @Test
  void createsThePanelRowOnFirstWriteAndUpdatesItOnSubsequentWrites() {
    boardAdapter.setLifeVision(2032, "See the world");

    assertThat(boardAdapter.getLifeVision(2032)).isEqualTo("See the world");

    boardAdapter.setYearlyGoals(2032, "Run a marathon");

    assertThat(boardAdapter.getLifeVision(2032)).isEqualTo("See the world");
    assertThat(boardAdapter.getYearlyGoals(2032)).isEqualTo("Run a marathon");

    boardAdapter.setLifeVision(2032, "See the world, twice");

    assertThat(boardAdapter.getLifeVision(2032)).isEqualTo("See the world, twice");
  }

  @Test
  void savesAndFindsWinsInInsertionOrderScopedToTheYear() {
    winAdapter.add(2033, "Shipped the dashboard");
    winAdapter.add(2033, "Ran a half marathon");
    winAdapter.add(2034, "Different year");

    assertThat(winAdapter.findAllForYear(2033))
        .containsExactly("Shipped the dashboard", "Ran a half marathon");
    assertThat(winAdapter.findAllForYear(2034)).containsExactly("Different year");
  }

  @Test
  void savesAndFindsFocusBucketsScopedToTheYear() {
    FocusBucket saved =
        focusBucketAdapter.add(
            new FocusBucket(0, 2035, "Health", "Lift three times a week", LocalDate.of(2035, 1, 5)));

    assertThat(saved.id()).isPositive();
    assertThat(focusBucketAdapter.findAllForYear(2035))
        .extracting(FocusBucket::title)
        .containsExactly("Health");
    assertThat(focusBucketAdapter.findAllForYear(2036)).isEmpty();
  }
}
