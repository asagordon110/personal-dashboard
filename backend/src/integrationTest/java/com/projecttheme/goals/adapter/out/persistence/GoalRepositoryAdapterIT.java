package com.projecttheme.goals.adapter.out.persistence;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.goals.domain.Goal;
import com.projecttheme.goals.domain.LinkedComponent;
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
@Import(GoalRepositoryAdapter.class)
class GoalRepositoryAdapterIT {

	@Container
	static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:19-alpine");

	@DynamicPropertySource
	static void registerPostgresProperties(DynamicPropertyRegistry registry) {
		registry.add("spring.datasource.url", postgres::getJdbcUrl);
		registry.add("spring.datasource.username", postgres::getUsername);
		registry.add("spring.datasource.password", postgres::getPassword);
	}

	@Autowired private GoalRepositoryAdapter adapter;

	@Test
	void theMigrationSeedsExactlyTheFiveSpecGoals() {
		assertThat(adapter.findAll())
				.hasSize(5)
				.extracting(Goal::title)
				.containsExactlyInAnyOrder(
						"Open Roth and high-yield savings accounts, and start investing",
						"Save toward $10k, then open the accounts above",
						"Earn AWS AI Practitioner certification",
						"Build weight from 180 to 195 lb, build muscle and endurance,"
								+ " and get into boxing or MMA",
						"Read books, find new hobbies, buy affordable winter clothes,"
								+ " and plan a trip");

		Goal savingsGoal =
				adapter.findAll().stream()
						.filter(goal -> goal.title().startsWith("Save toward"))
						.findFirst()
						.orElseThrow();
		assertThat(savingsGoal.linkedComponent()).isEqualTo(LinkedComponent.MONEY);
		assertThat(savingsGoal.progressPercent()).isZero();
	}

	@Test
	void updateProgressPersistsAndIsReadableByFindById() {
		long goalId = adapter.findAll().get(0).id();

		adapter.updateProgress(goalId, 40);

		assertThat(adapter.findById(goalId)).hasValueSatisfying(
				goal -> assertThat(goal.progressPercent()).isEqualTo(40));
	}

	@Test
	void createPersistsANewIncompleteGoal() {
		Goal created = adapter.create("Learn Spanish", LocalDate.of(2026, 12, 31), null);

		assertThat(created.id()).isPositive();
		assertThat(created.completed()).isFalse();
		assertThat(adapter.findById(created.id())).hasValueSatisfying(
				goal -> assertThat(goal.title()).isEqualTo("Learn Spanish"));
	}

	@Test
	void completeMarksTheGoalComplete() {
		Goal created = adapter.create("Learn Spanish", LocalDate.of(2026, 12, 31), null);

		adapter.complete(created.id());

		assertThat(adapter.findById(created.id())).hasValueSatisfying(
				goal -> assertThat(goal.completed()).isTrue());
	}

	@Test
	void findByTargetDateBetweenReturnsOnlyGoalsInRange() {
		Goal inRange = adapter.create("In range", LocalDate.of(2026, 12, 25), null);
		adapter.create("Out of range", LocalDate.of(2027, 1, 15), null);

		assertThat(adapter.findByTargetDateBetween(
						LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 27)))
				.extracting(Goal::id)
				.contains(inRange.id());
	}
}
