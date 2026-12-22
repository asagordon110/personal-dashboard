package com.projecttheme.today.application;

import com.projecttheme.calendar.application.port.in.GetCalendarEvents;
import com.projecttheme.goals.application.port.in.GetGoals;
import com.projecttheme.nutrition.application.port.in.GetNutritionTargets;
import com.projecttheme.today.application.port.in.GetTodaySummary;
import com.projecttheme.today.domain.TodaySummary;
import com.projecttheme.training.application.port.in.GetTodaysTrainingLog;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import org.springframework.stereotype.Service;

@Service
public class GetTodaySummaryService implements GetTodaySummary {

  private final Clock clock;
  private final GetCalendarEvents getCalendarEvents;
  private final GetTodaysTrainingLog getTodaysTrainingLog;
  private final GetNutritionTargets getNutritionTargets;
  private final GetGoals getGoals;

  public GetTodaySummaryService(
      Clock clock,
      GetCalendarEvents getCalendarEvents,
      GetTodaysTrainingLog getTodaysTrainingLog,
      GetNutritionTargets getNutritionTargets,
      GetGoals getGoals) {
    this.clock = clock;
    this.getCalendarEvents = getCalendarEvents;
    this.getTodaysTrainingLog = getTodaysTrainingLog;
    this.getNutritionTargets = getNutritionTargets;
    this.getGoals = getGoals;
  }

  @Override
  public TodaySummary getTodaySummary() {
    LocalDate today = LocalDate.now(clock);
    ZoneId zone = clock.getZone();
    Instant start = today.atStartOfDay(zone).toInstant();
    Instant end = today.plusDays(1).atStartOfDay(zone).toInstant();

    return new TodaySummary(
        today,
        getCalendarEvents.getEvents(start, end),
        getTodaysTrainingLog.getTodaysTrainingLog(),
        getNutritionTargets.getNutritionTargets(),
        getGoals.getGoals());
  }
}
