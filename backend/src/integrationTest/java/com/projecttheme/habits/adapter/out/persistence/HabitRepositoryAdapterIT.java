package com.projecttheme.habits.adapter.out.persistence;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.habits.domain.Habit;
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
@Import(HabitRepositoryAdapter.class)
class HabitRepositoryAdapterIT {

  @Container
  static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:19-alpine");

  @DynamicPropertySource
  static void registerPostgresProperties(DynamicPropertyRegistry registry) {
    registry.add("spring.datasource.url", postgres::getJdbcUrl);
    registry.add("spring.datasource.username", postgres::getUsername);
    registry.add("spring.datasource.password", postgres::getPassword);
  }

  @Autowired private HabitRepositoryAdapter adapter;

  @Test
  void addsAndFindsAHabit() {
    Habit added = adapter.addHabit("Read");

    assertThat(added.id()).isPositive();
    assertThat(adapter.findAllHabits()).extracting(Habit::name).contains("Read");
    assertThat(adapter.findHabitById(added.id())).hasValueSatisfying(
        habit -> assertThat(habit.name()).isEqualTo("Read"));
  }

  @Test
  void togglingACheckInTwiceLeavesItAbsent() {
    Habit added = adapter.addHabit("Gym");
    LocalDate day = LocalDate.of(2026, 12, 21);

    adapter.toggleCheckIn(added.id(), day);
    assertThat(adapter.findCheckedDates(added.id(), day, day)).containsExactly(day);

    adapter.toggleCheckIn(added.id(), day);
    assertThat(adapter.findCheckedDates(added.id(), day, day)).isEmpty();
  }

  @Test
  void findCheckedDatesIsScopedToTheGivenRange() {
    Habit added = adapter.addHabit("Meditate");
    adapter.toggleCheckIn(added.id(), LocalDate.of(2026, 12, 14));
    adapter.toggleCheckIn(added.id(), LocalDate.of(2026, 12, 21));

    assertThat(
            adapter.findCheckedDates(
                added.id(), LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 27)))
        .containsExactly(LocalDate.of(2026, 12, 21));
  }
}
