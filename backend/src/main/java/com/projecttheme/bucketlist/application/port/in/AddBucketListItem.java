package com.projecttheme.bucketlist.application.port.in;

import com.projecttheme.bucketlist.domain.BucketListItem;

public interface AddBucketListItem {

  BucketListItem addBucketListItem(String description);
}
