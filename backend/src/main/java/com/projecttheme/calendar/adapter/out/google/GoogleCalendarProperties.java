package com.projecttheme.calendar.adapter.out.google;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Non-secret URLs default to real Google endpoints (application.yml); tests override them to point
 * at WireMock instead, so nothing here ever calls Google for real outside manual verification.
 */
@ConfigurationProperties(prefix = "projecttheme.calendar.google")
public record GoogleCalendarProperties(
    String clientId,
    String clientSecret,
    String authorizationServerUrl,
    String tokenServerUrl,
    String calendarApiRootUrl,
    String scope,
    String tokenStoreDirectory,
    String redirectUri) {}
