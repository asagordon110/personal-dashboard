package com.projecttheme;

import static org.assertj.core.api.Assertions.assertThat;

import javax.sql.DataSource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

/**
 * Step 0 foundation smoke test: the Spring context starts and Flyway runs
 * against a real PostgreSQL instance (via Testcontainers), proving the
 * backend skeleton is wired end to end before any feature is added.
 */
@Testcontainers
@SpringBootTest(classes = BackendApplication.class)
class BackendApplicationIT {

	@Container
	static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:19-alpine");

	@DynamicPropertySource
	static void registerPostgresProperties(DynamicPropertyRegistry registry) {
		registry.add("spring.datasource.url", postgres::getJdbcUrl);
		registry.add("spring.datasource.username", postgres::getUsername);
		registry.add("spring.datasource.password", postgres::getPassword);
	}

	@Autowired
	private DataSource dataSource;

	@Test
	void contextLoadsAndFlywayRunsAgainstRealPostgres() throws Exception {
		try (var connection = dataSource.getConnection();
				var statement = connection.createStatement();
				var resultSet =
						statement.executeQuery(
								"select count(*) from flyway_schema_history")) {
			assertThat(resultSet.next()).isTrue();
		}
	}
}
