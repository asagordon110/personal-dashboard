package com.projecttheme.bucketlist.application.port.out;

import com.projecttheme.bucketlist.domain.BucketListItem;
import java.util.List;
import java.util.Optional;

public interface BucketListRepository {

  List<BucketListItem> findAll();

  Optional<BucketListItem> findById(long id);

  BucketListItem save(BucketListItem item);

  void toggleDone(long id);
}
