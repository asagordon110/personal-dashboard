package com.projecttheme.bucketlist.application;

import com.projecttheme.bucketlist.application.port.in.ToggleBucketListItem;
import com.projecttheme.bucketlist.application.port.out.BucketListRepository;
import com.projecttheme.bucketlist.domain.BucketListItem;
import org.springframework.stereotype.Service;

@Service
public class ToggleBucketListItemService implements ToggleBucketListItem {

  private final BucketListRepository bucketListRepository;

  public ToggleBucketListItemService(BucketListRepository bucketListRepository) {
    this.bucketListRepository = bucketListRepository;
  }

  @Override
  public BucketListItem toggleBucketListItem(long id) {
    bucketListRepository.toggleDone(id);
    return bucketListRepository
        .findById(id)
        .orElseThrow(() -> new IllegalStateException("Bucket list item not found: " + id));
  }
}
