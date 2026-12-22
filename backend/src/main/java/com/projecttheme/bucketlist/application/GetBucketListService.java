package com.projecttheme.bucketlist.application;

import com.projecttheme.bucketlist.application.port.in.GetBucketList;
import com.projecttheme.bucketlist.application.port.out.BucketListRepository;
import com.projecttheme.bucketlist.domain.BucketListItem;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GetBucketListService implements GetBucketList {

  private final BucketListRepository bucketListRepository;

  public GetBucketListService(BucketListRepository bucketListRepository) {
    this.bucketListRepository = bucketListRepository;
  }

  @Override
  public List<BucketListItem> getBucketList() {
    return bucketListRepository.findAll();
  }
}
