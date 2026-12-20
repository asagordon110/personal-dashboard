package com.projecttheme.today.adapter.in.web;

import com.projecttheme.today.application.port.in.GetTodaySummary;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TodayController {

  private final GetTodaySummary getTodaySummary;

  public TodayController(GetTodaySummary getTodaySummary) {
    this.getTodaySummary = getTodaySummary;
  }

  @GetMapping(value = "/today", produces = MediaType.APPLICATION_JSON_VALUE)
  public TodaySummaryResponse today() {
    return TodaySummaryResponse.from(getTodaySummary.getTodaySummary());
  }
}
