package com.projecttheme.calendar.domain;

import java.util.List;

public record CalendarView(List<CalendarEvent> events, List<CalendarSourceStatus> sourceStatuses) {}
