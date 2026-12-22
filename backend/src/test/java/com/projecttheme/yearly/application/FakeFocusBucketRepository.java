package com.projecttheme.yearly.application;

import com.projecttheme.yearly.application.port.out.FocusBucketRepository;
import com.projecttheme.yearly.domain.FocusBucket;
import java.util.ArrayList;
import java.util.List;

class FakeFocusBucketRepository implements FocusBucketRepository {

  private final List<FocusBucket> buckets = new ArrayList<>();
  private long nextId = 1;

  @Override
  public List<FocusBucket> findAllForYear(int year) {
    return buckets.stream().filter(bucket -> bucket.year() == year).toList();
  }

  @Override
  public FocusBucket add(FocusBucket bucket) {
    FocusBucket saved =
        new FocusBucket(
            nextId++, bucket.year(), bucket.title(), bucket.information(), bucket.createdDate());
    buckets.add(saved);
    return saved;
  }
}
