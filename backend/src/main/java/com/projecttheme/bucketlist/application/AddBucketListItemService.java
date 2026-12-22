package com.projecttheme.bucketlist.application;

import com.projecttheme.bucketlist.application.port.in.AddBucketListItem;
import com.projecttheme.bucketlist.application.port.out.BucketListRepository;
import com.projecttheme.bucketlist.domain.BucketListItem;
import java.time.Clock;
import java.time.LocalDate;
import org.springframework.stereotype.Service;

@Service
public class AddBucketListItemService implements AddBucketListItem {

  private final BucketListRepository bucketListRepository;
  private final Clock clock;

  public AddBucketListItemService(BucketListRepository bucketListRepository, Clock clock) {
    this.bucketListRepository = bucketListRepository;
    this.clock = clock;
  }

  @Override
  public BucketListItem addBucketListItem(String description) {
    if (description == null || description.isBlank()) {
      throw new IllegalArgumentException("description must not be blank");
    }
    return bucketListRepository.save(
        new BucketListItem(0, description, false, LocalDate.now(clock)));
  }
}
