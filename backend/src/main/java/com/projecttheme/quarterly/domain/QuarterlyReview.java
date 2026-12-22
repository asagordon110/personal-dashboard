package com.projecttheme.quarterly.domain;

import java.util.List;

public record QuarterlyReview(int year, int quarter, String reading, List<String> wins) {}
