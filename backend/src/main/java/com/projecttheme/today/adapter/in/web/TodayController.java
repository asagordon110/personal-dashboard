package com.projecttheme.today.adapter.in.web;

import com.projecttheme.today.application.port.in.GetTodaySummary;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TodayController {

  private final GetTodaySummary getTodaySummary;

  public TodayController(GetTodaySummary getTodaySummary) {
    this.getTodaySummary = getTodaySummary;
  }

  @GetMapping("/today")
  public TodaySummaryResponse today() {
    return TodaySummaryResponse.from(getTodaySummary.getTodaySummary());
  }
}
