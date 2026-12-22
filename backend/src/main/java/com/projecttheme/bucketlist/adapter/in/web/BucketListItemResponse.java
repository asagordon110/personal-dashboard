package com.projecttheme.bucketlist.adapter.in.web;

import com.projecttheme.bucketlist.domain.BucketListItem;
import java.time.LocalDate;

public record BucketListItemResponse(
    long id, String description, boolean done, LocalDate createdDate) {

  public static BucketListItemResponse from(BucketListItem item) {
    return new BucketListItemResponse(
        item.id(), item.description(), item.done(), item.createdDate());
  }
}
