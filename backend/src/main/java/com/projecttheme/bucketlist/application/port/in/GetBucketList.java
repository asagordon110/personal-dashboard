package com.projecttheme.bucketlist.application.port.in;

import com.projecttheme.bucketlist.domain.BucketListItem;
import java.util.List;

public interface GetBucketList {

  List<BucketListItem> getBucketList();
}
