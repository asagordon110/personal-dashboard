package com.projecttheme.calendar.domain;

import java.time.Instant;

public record CalendarEvent(
    String id, String title, Instant start, Instant end, CalendarProvider source) {}
