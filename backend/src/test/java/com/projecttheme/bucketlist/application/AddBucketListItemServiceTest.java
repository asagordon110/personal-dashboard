package com.projecttheme.bucketlist.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.projecttheme.bucketlist.application.port.out.BucketListRepository;
import com.projecttheme.bucketlist.domain.BucketListItem;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class AddBucketListItemServiceTest {

  private static final Clock FIXED_CLOCK =
      Clock.fixed(Instant.parse("2026-12-22T12:00:00Z"), ZoneId.of("America/Chicago"));

  @Test
  void addsAnItemWithTodaysDateFromTheInjectedClock() {
    FakeBucketListRepository repository = new FakeBucketListRepository();
    AddBucketListItemService service = new AddBucketListItemService(repository, FIXED_CLOCK);

    BucketListItem added = service.addBucketListItem("Visit Japan");

    assertThat(added.description()).isEqualTo("Visit Japan");
    assertThat(added.done()).isFalse();
    assertThat(added.createdDate()).isEqualTo(LocalDate.of(2026, 12, 22));
  }

  @Test
  void rejectsABlankDescription() {
    FakeBucketListRepository repository = new FakeBucketListRepository();
    AddBucketListItemService service = new AddBucketListItemService(repository, FIXED_CLOCK);

    assertThatThrownBy(() -> service.addBucketListItem("  "))
        .isInstanceOf(IllegalArgumentException.class);
  }

  private static final class FakeBucketListRepository implements BucketListRepository {
    private final List<BucketListItem> items = new ArrayList<>();
    private long nextId = 1;

    @Override
    public List<BucketListItem> findAll() {
      return items;
    }

    @Override
    public Optional<BucketListItem> findById(long id) {
      return items.stream().filter(item -> item.id() == id).findFirst();
    }

    @Override
    public BucketListItem save(BucketListItem item) {
      BucketListItem saved =
          new BucketListItem(nextId++, item.description(), item.done(), item.createdDate());
      items.add(saved);
      return saved;
    }

    @Override
    public void toggleDone(long id) {
      throw new UnsupportedOperationException();
    }
  }
}
