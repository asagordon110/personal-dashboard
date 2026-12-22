package com.projecttheme.calendar.adapter.out.google;

import org.springframework.boot.context.properties.ConfigurationProperties;

/** Non-secret; tests override it to point at WireMock instead of the real Calendar API. */
@ConfigurationProperties(prefix = "projecttheme.calendar")
public record CalendarApiProperties(String apiRootUrl) {}
