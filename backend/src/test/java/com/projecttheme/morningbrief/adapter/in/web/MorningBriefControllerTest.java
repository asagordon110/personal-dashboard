package com.projecttheme.morningbrief.adapter.in.web;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.assertj.MockMvcTester.create;

import com.projecttheme.morningbrief.application.port.in.PreviewMorningBrief;
import com.projecttheme.morningbrief.domain.MorningBriefPreview;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(MorningBriefController.class)
class MorningBriefControllerTest {

  @Autowired private MockMvc mockMvc;

  @MockitoBean private PreviewMorningBrief previewMorningBrief;

  @Test
  void returnsTheRenderedDryRunPreview() {
    given(previewMorningBrief.previewMorningBrief())
        .willReturn(new MorningBriefPreview("Morning brief - 2026-12-22", "Today's events: ..."));

    create(mockMvc)
        .get()
        .uri("/morning-brief/dry-run")
        .assertThat()
        .hasStatusOk()
        .bodyJson()
        .extractingPath("$.subject")
        .isEqualTo("Morning brief - 2026-12-22");
  }
}
