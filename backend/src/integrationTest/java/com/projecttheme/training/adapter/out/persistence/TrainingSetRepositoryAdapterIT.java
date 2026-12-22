package com.projecttheme.training.adapter.out.persistence;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.training.domain.TrainingSet;
import java.math.BigDecimal;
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
@Import(TrainingSetRepositoryAdapter.class)
class TrainingSetRepositoryAdapterIT {

	@Container
	static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:19-alpine");

	@DynamicPropertySource
	static void registerPostgresProperties(DynamicPropertyRegistry registry) {
		registry.add("spring.datasource.url", postgres::getJdbcUrl);
		registry.add("spring.datasource.username", postgres::getUsername);
		registry.add("spring.datasource.password", postgres::getPassword);
	}

	@Autowired private TrainingSetRepositoryAdapter adapter;

	private static TrainingSet aSet(LocalDate date, String exerciseName, int setNumber, int weightLb) {
		return new TrainingSet(date, exerciseName, setNumber, 10, BigDecimal.valueOf(weightLb), 8, 10);
	}

	@Test
	void savesAndFindsTheMostRecentSessionForAnExercise() {
		adapter.save(aSet(LocalDate.of(2026, 12, 13), "Bench Press", 1, 130));
		adapter.save(aSet(LocalDate.of(2026, 12, 20), "Bench Press", 1, 135));
		adapter.save(aSet(LocalDate.of(2026, 12, 20), "Bench Press", 2, 135));
		adapter.save(aSet(LocalDate.of(2026, 12, 20), "Squat", 1, 185));

		assertThat(adapter.findMostRecentSessionSets("Bench Press"))
				.hasSize(2)
				.allSatisfy(set -> assertThat(set.date()).isEqualTo(LocalDate.of(2026, 12, 20)));
	}

	@Test
	void findMostRecentSessionSetsIsEmptyForAnUnknownExercise() {
		assertThat(adapter.findMostRecentSessionSets("Deadlift")).isEmpty();
	}

	@Test
	void findRecentReturnsTheMostRecentlyLoggedSetsAcrossExercises() {
		adapter.save(aSet(LocalDate.of(2026, 12, 10), "Bench Press", 1, 130));
		adapter.save(aSet(LocalDate.of(2026, 12, 20), "Squat", 1, 185));

		assertThat(adapter.findRecent(1))
				.extracting(TrainingSet::exerciseName)
				.containsExactly("Squat");
	}

	@Test
	void findBySessionDateReturnsOnlySetsLoggedOnThatDate() {
		adapter.save(aSet(LocalDate.of(2026, 12, 19), "Bench Press", 1, 130));
		adapter.save(aSet(LocalDate.of(2026, 12, 20), "Squat", 1, 185));
		adapter.save(aSet(LocalDate.of(2026, 12, 20), "Squat", 2, 185));

		assertThat(adapter.findBySessionDate(LocalDate.of(2026, 12, 20)))
				.extracting(TrainingSet::exerciseName)
				.containsExactly("Squat", "Squat");
	}

	@Test
	void findBySessionDateIsEmptyWhenNothingLoggedOnThatDate() {
		assertThat(adapter.findBySessionDate(LocalDate.of(2026, 12, 20))).isEmpty();
	}

	@Test
	void findDistinctSessionDatesBetweenReturnsSortedDistinctDatesInRange() {
		adapter.save(aSet(LocalDate.of(2026, 12, 21), "Bench Press", 1, 130));
		adapter.save(aSet(LocalDate.of(2026, 12, 23), "Squat", 1, 185));
		adapter.save(aSet(LocalDate.of(2026, 12, 23), "Squat", 2, 185));
		adapter.save(aSet(LocalDate.of(2026, 12, 28), "Deadlift", 1, 225));

		assertThat(
						adapter.findDistinctSessionDatesBetween(
								LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 27)))
				.containsExactly(LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 23));
	}

	@Test
	void findDistinctSessionDatesBetweenIsEmptyWhenNothingLoggedInRange() {
		assertThat(
						adapter.findDistinctSessionDatesBetween(
								LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 27)))
				.isEmpty();
	}
}
