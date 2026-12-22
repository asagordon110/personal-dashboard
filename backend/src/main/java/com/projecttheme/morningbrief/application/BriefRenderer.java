package com.projecttheme.morningbrief.application;

import com.projecttheme.calendar.domain.CalendarEvent;
import com.projecttheme.goals.domain.Goal;
import com.projecttheme.morningbrief.domain.NotableEmail;
import com.projecttheme.today.domain.TodaySummary;
import com.projecttheme.training.domain.TrainingSet;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.List;

final class BriefRenderer {

  private static final DateTimeFormatter EVENT_TIME = DateTimeFormatter.ofPattern("HH:mm");

  private BriefRenderer() {}

  static String renderSubject(LocalDate date) {
    return "Morning brief - " + date;
  }

  static String renderBody(TodaySummary summary, List<NotableEmail> notableEmails) {
    StringBuilder body = new StringBuilder();
    renderEvents(body, summary.calendar().events());
    renderTraining(body, summary.todaysTrainingSets());
    renderNutrition(body, summary);
    renderGoals(body, summary.goals());
    renderNotableEmails(body, notableEmails);
    return body.toString();
  }

  private static void renderEvents(StringBuilder body, List<CalendarEvent> events) {
    body.append("Today's events:\n");
    if (events.isEmpty()) {
      body.append("No events today.\n");
      return;
    }
    for (CalendarEvent event : events) {
      body.append("- ")
          .append(EVENT_TIME.withZone(ZoneOffset.UTC).format(event.start()))
          .append(" ")
          .append(event.title())
          .append("\n");
    }
  }

  private static void renderTraining(StringBuilder body, List<TrainingSet> sets) {
    body.append("\nTraining:\n");
    if (sets.isEmpty()) {
      body.append("No training logged yet today.\n");
      return;
    }
    for (TrainingSet set : sets) {
      body.append("- ")
          .append(set.exerciseName())
          .append(" set ")
          .append(set.setNumber())
          .append(": ")
          .append(set.reps())
          .append(" reps @ ")
          .append(set.weightLb())
          .append(" lb\n");
    }
  }

  private static void renderNutrition(StringBuilder body, TodaySummary summary) {
    var targets = summary.nutritionTargets();
    body.append("\nMeal targets: ")
        .append(targets.kcal())
        .append(" kcal, ")
        .append(targets.proteinG())
        .append("g protein, ")
        .append(targets.carbsG())
        .append("g carbs, ")
        .append(targets.fatG())
        .append("g fat\n");
  }

  private static void renderGoals(StringBuilder body, List<Goal> goals) {
    body.append("\nGoals:\n");
    if (goals.isEmpty()) {
      body.append("No goals yet.\n");
      return;
    }
    for (Goal goal : goals) {
      body.append("- ")
          .append(goal.title())
          .append(": ")
          .append(goal.progressPercent())
          .append("%\n");
    }
  }

  private static void renderNotableEmails(StringBuilder body, List<NotableEmail> notableEmails) {
    body.append("\nNotable emails:\n");
    if (notableEmails.isEmpty()) {
      body.append("No notable emails.\n");
      return;
    }
    for (NotableEmail email : notableEmails) {
      body.append("- ").append(email.sender()).append(": ").append(email.subject()).append("\n");
    }
  }
}
