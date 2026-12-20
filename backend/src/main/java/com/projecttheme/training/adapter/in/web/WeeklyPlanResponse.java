package com.projecttheme.training.adapter.in.web;

import com.projecttheme.training.domain.SessionType;
import java.util.List;

public record WeeklyPlanResponse(List<SessionType> sessions, boolean deloadWeek) {}
