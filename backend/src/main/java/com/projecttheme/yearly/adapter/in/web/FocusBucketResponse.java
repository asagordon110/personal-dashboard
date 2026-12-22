package com.projecttheme.yearly.adapter.in.web;

import com.projecttheme.yearly.domain.FocusBucket;
import java.time.LocalDate;

public record FocusBucketResponse(
    long id, String title, String information, LocalDate createdDate) {

  public static FocusBucketResponse from(FocusBucket bucket) {
    return new FocusBucketResponse(
        bucket.id(), bucket.title(), bucket.information(), bucket.createdDate());
  }
}
