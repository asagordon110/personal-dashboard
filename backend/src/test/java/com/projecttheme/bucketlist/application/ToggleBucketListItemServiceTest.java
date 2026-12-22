package com.projecttheme.bucketlist.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.bucketlist.application.port.out.BucketListRepository;
import com.projecttheme.bucketlist.domain.BucketListItem;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class ToggleBucketListItemServiceTest {

  @Test
  void togglesDoneViaTheRepositoryAndReturnsTheUpdatedItem() {
    FakeBucketListRepository repository = new FakeBucketListRepository();
    repository.item = new BucketListItem(1, "Visit Japan", false, LocalDate.of(2026, 12, 22));
    ToggleBucketListItemService service = new ToggleBucketListItemService(repository);

    BucketListItem toggled = service.toggleBucketListItem(1);

    assertThat(toggled.done()).isTrue();
    assertThat(repository.toggledId).isEqualTo(1L);
  }

  private static final class FakeBucketListRepository implements BucketListRepository {
    BucketListItem item;
    Long toggledId;

    @Override
    public List<BucketListItem> findAll() {
      return List.of(item);
    }

    @Override
    public Optional<BucketListItem> findById(long id) {
      if (item == null || item.id() != id) {
        return Optional.empty();
      }
      boolean done = toggledId != null && toggledId == id ? !item.done() : item.done();
      return Optional.of(
          new BucketListItem(item.id(), item.description(), done, item.createdDate()));
    }

    @Override
    public BucketListItem save(BucketListItem item) {
      throw new UnsupportedOperationException();
    }

    @Override
    public void toggleDone(long id) {
      toggledId = id;
    }
  }
}
