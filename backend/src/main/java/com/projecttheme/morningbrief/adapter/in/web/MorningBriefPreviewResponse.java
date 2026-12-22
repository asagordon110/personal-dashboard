package com.projecttheme.morningbrief.adapter.in.web;

import com.projecttheme.morningbrief.domain.MorningBriefPreview;

public record MorningBriefPreviewResponse(String subject, String body) {

  public static MorningBriefPreviewResponse from(MorningBriefPreview preview) {
    return new MorningBriefPreviewResponse(preview.subject(), preview.body());
  }
}
