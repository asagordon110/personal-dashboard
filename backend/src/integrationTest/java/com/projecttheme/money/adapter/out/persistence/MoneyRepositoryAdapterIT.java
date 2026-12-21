package com.projecttheme.money.adapter.out.persistence;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.money.domain.FixedCost;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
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
@Import(MoneyRepositoryAdapter.class)
class MoneyRepositoryAdapterIT {

	@Container
	static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:19-alpine");

	@DynamicPropertySource
	static void registerPostgresProperties(DynamicPropertyRegistry registry) {
		registry.add("spring.datasource.url", postgres::getJdbcUrl);
		registry.add("spring.datasource.username", postgres::getUsername);
		registry.add("spring.datasource.password", postgres::getPassword);
	}

	@Autowired private MoneyRepositoryAdapter adapter;

	@Test
	void theSingletonStatusRowStartsAtZeroAndIsUpdatable() {
		assertThat(adapter.getCurrentSavingsBalance()).isEqualByComparingTo("0.00");
		assertThat(adapter.getMonthlyGroceryCost()).isEqualByComparingTo("0.00");

		adapter.setCurrentSavingsBalance(BigDecimal.valueOf(2500));
		adapter.setMonthlyGroceryCost(BigDecimal.valueOf(450));

		assertThat(adapter.getCurrentSavingsBalance()).isEqualByComparingTo("2500");
		assertThat(adapter.getMonthlyGroceryCost()).isEqualByComparingTo("450");
	}

	@Test
	void savesAndFindsFixedCostsWithAndWithoutAnEndDate() {
		adapter.saveFixedCost(new FixedCost(0, "Rent", BigDecimal.valueOf(1301), Optional.empty()));
		LocalDate futureEndDate = LocalDate.of(2027, 2, 1);
		adapter.saveFixedCost(
				new FixedCost(0, "YouTube TV", BigDecimal.valueOf(73), Optional.of(futureEndDate)));

		assertThat(adapter.findAllFixedCosts())
				.hasSize(2)
				.anySatisfy(cost -> assertThat(cost.endDate()).isEmpty())
				.anySatisfy(cost -> assertThat(cost.endDate()).contains(LocalDate.of(2027, 2, 1)));
	}
}
