package com.projecttheme.morningbrief.adapter.in.web;

import com.projecttheme.morningbrief.application.port.in.PreviewMorningBrief;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Dry-run only (SPEC.md 4.5) - renders the brief without sending or recording delivery. There is no
 * send endpoint: the only code path that actually sends is the 6am scheduler.
 */
@RestController
@RequestMapping("/morning-brief")
public class MorningBriefController {

  private final PreviewMorningBrief previewMorningBrief;

  public MorningBriefController(PreviewMorningBrief previewMorningBrief) {
    this.previewMorningBrief = previewMorningBrief;
  }

  @GetMapping("/dry-run")
  public MorningBriefPreviewResponse dryRun() {
    return MorningBriefPreviewResponse.from(previewMorningBrief.previewMorningBrief());
  }
}
