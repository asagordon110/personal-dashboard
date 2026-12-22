package com.projecttheme.morningbrief.application;

import com.projecttheme.morningbrief.application.port.in.PreviewMorningBrief;
import com.projecttheme.morningbrief.domain.MorningBriefPreview;
import org.springframework.stereotype.Service;

@Service
public class PreviewMorningBriefService implements PreviewMorningBrief {

  private final MorningBriefComposer composer;

  public PreviewMorningBriefService(MorningBriefComposer composer) {
    this.composer = composer;
  }

  @Override
  public MorningBriefPreview previewMorningBrief() {
    MorningBriefComposer.ComposedBrief composed = composer.compose();
    return new MorningBriefPreview(composed.subject(), composed.body());
  }
}
