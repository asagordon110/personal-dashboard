package com.projecttheme.calendar.adapter.in.web;

import com.projecttheme.calendar.domain.CalendarView;
import java.util.List;

public record CalendarViewResponse(
    List<CalendarEventResponse> events, List<CalendarSourceStatusResponse> sourceStatuses) {

  public static CalendarViewResponse from(CalendarView view) {
    List<CalendarEventResponse> events =
        view.events().stream().map(CalendarEventResponse::from).toList();
    List<CalendarSourceStatusResponse> sourceStatuses =
        view.sourceStatuses().stream().map(CalendarSourceStatusResponse::from).toList();
    return new CalendarViewResponse(events, sourceStatuses);
  }
}
