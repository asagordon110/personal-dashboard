package com.projecttheme.nutrition.adapter.out.persistence;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.nutrition.domain.WeightEntry;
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
@Import(WeightEntryRepositoryAdapter.class)
class WeightEntryRepositoryAdapterIT {

	@Container
	static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:19-alpine");

	@DynamicPropertySource
	static void registerPostgresProperties(DynamicPropertyRegistry registry) {
		registry.add("spring.datasource.url", postgres::getJdbcUrl);
		registry.add("spring.datasource.username", postgres::getUsername);
		registry.add("spring.datasource.password", postgres::getPassword);
	}

	@Autowired private WeightEntryRepositoryAdapter adapter;

	@Test
	void savesAndFindsTheLatestEntry() {
		adapter.save(new WeightEntry(LocalDate.of(2026, 12, 1), BigDecimal.valueOf(182.0)));
		adapter.save(new WeightEntry(LocalDate.of(2026, 12, 5), BigDecimal.valueOf(181.5)));

		assertThat(adapter.findLatest())
				.hasValueSatisfying(
						latest -> {
							assertThat(latest.date()).isEqualTo(LocalDate.of(2026, 12, 5));
							assertThat(latest.weightLb()).isEqualByComparingTo("181.5");
						});
	}

	@Test
	void savingTheSameDateTwiceUpsertsRatherThanDuplicates() {
		adapter.save(new WeightEntry(LocalDate.of(2026, 12, 10), BigDecimal.valueOf(180.0)));
		adapter.save(new WeightEntry(LocalDate.of(2026, 12, 10), BigDecimal.valueOf(179.5)));

		assertThat(adapter.findOnOrAfter(LocalDate.of(2026, 12, 10))).hasSize(1);
		assertThat(adapter.findLatest()).hasValueSatisfying(
				latest -> assertThat(latest.weightLb()).isEqualByComparingTo("179.5"));
	}

	@Test
	void findOnOrAfterExcludesEarlierEntries() {
		adapter.save(new WeightEntry(LocalDate.of(2026, 11, 1), BigDecimal.valueOf(200.0)));
		adapter.save(new WeightEntry(LocalDate.of(2026, 12, 15), BigDecimal.valueOf(183.0)));

		assertThat(adapter.findOnOrAfter(LocalDate.of(2026, 12, 1)))
				.extracting(WeightEntry::date)
				.containsExactly(LocalDate.of(2026, 12, 15));
	}
}
