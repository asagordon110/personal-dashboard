package com.projecttheme.calendar.adapter.in.web;

import com.projecttheme.calendar.domain.CalendarProvider;
import com.projecttheme.calendar.domain.CalendarSourceStatus;

public record CalendarSourceStatusResponse(CalendarProvider provider, boolean connected) {

  public static CalendarSourceStatusResponse from(CalendarSourceStatus status) {
    return new CalendarSourceStatusResponse(status.provider(), status.connected());
  }
}
