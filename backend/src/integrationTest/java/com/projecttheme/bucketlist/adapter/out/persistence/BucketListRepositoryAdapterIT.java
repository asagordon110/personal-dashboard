package com.projecttheme.bucketlist.adapter.out.persistence;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.bucketlist.domain.BucketListItem;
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
@Import(BucketListRepositoryAdapter.class)
class BucketListRepositoryAdapterIT {

  @Container
  static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:19-alpine");

  @DynamicPropertySource
  static void registerPostgresProperties(DynamicPropertyRegistry registry) {
    registry.add("spring.datasource.url", postgres::getJdbcUrl);
    registry.add("spring.datasource.username", postgres::getUsername);
    registry.add("spring.datasource.password", postgres::getPassword);
  }

  @Autowired private BucketListRepositoryAdapter adapter;

  @Test
  void savesAndFindsAnItem() {
    BucketListItem saved =
        adapter.save(new BucketListItem(0, "Visit Japan", false, LocalDate.of(2026, 12, 22)));

    assertThat(saved.id()).isPositive();
    assertThat(adapter.findAll()).extracting(BucketListItem::description).contains("Visit Japan");
  }

  @Test
  void toggleDoneFlipsTheStoredFlag() {
    BucketListItem saved =
        adapter.save(new BucketListItem(0, "Learn to surf", false, LocalDate.of(2026, 12, 22)));

    adapter.toggleDone(saved.id());

    assertThat(adapter.findById(saved.id()))
        .hasValueSatisfying(item -> assertThat(item.done()).isTrue());

    adapter.toggleDone(saved.id());

    assertThat(adapter.findById(saved.id()))
        .hasValueSatisfying(item -> assertThat(item.done()).isFalse());
  }
}
