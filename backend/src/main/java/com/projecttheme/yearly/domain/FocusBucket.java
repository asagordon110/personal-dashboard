package com.projecttheme.yearly.domain;

import java.time.LocalDate;

public record FocusBucket(
    long id, int year, String title, String information, LocalDate createdDate) {}
