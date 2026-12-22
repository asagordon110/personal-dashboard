package com.projecttheme.morningbrief.adapter.out.gmail;

import org.springframework.boot.context.properties.ConfigurationProperties;

/** Non-secret; tests override it to point at WireMock instead of the real Gmail API. */
@ConfigurationProperties(prefix = "projecttheme.morning-brief")
public record GmailApiProperties(String gmailApiRootUrl) {}
