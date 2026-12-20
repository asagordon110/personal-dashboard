package com.projecttheme.training.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class SplitBuilderTest {

  private final SplitBuilder splitBuilder = new SplitBuilder();

  @Test
  void threeLiftDaysIsFullBody() {
    List<SessionType> plan = splitBuilder.buildWeeklyPlan(TrainingGoal.MUSCLE, 3, 0);

    assertThat(plan)
        .containsExactly(SessionType.FULL_BODY, SessionType.FULL_BODY, SessionType.FULL_BODY);
  }

  @Test
  void fourLiftDaysIsUpperLowerAlternating() {
    List<SessionType> plan = splitBuilder.buildWeeklyPlan(TrainingGoal.MUSCLE, 4, 0);

    assertThat(plan)
        .containsExactly(
            SessionType.UPPER, SessionType.LOWER, SessionType.UPPER, SessionType.LOWER);
  }

  @Test
  void fiveLiftDaysIsPushPullLegsUpperLowerWithCardioSpreadAndBoxingFirstForMuscleGoal() {
    List<SessionType> plan = splitBuilder.buildWeeklyPlan(TrainingGoal.MUSCLE, 5, 2);

    assertThat(plan)
        .containsExactly(
            SessionType.BOXING_CARDIO,
            SessionType.PUSH,
            SessionType.PULL,
            SessionType.ZONE2_CARDIO,
            SessionType.LEGS,
            SessionType.UPPER,
            SessionType.LOWER);
  }

  @Test
  void intervalsComeFirstForEnduranceGoalAndCardioAlternatesEvenlyWhenCountsMatch() {
    List<SessionType> plan = splitBuilder.buildWeeklyPlan(TrainingGoal.ENDURANCE, 3, 3);

    assertThat(plan)
        .containsExactly(
            SessionType.INTERVALS_CARDIO,
            SessionType.FULL_BODY,
            SessionType.ZONE2_CARDIO,
            SessionType.FULL_BODY,
            SessionType.BOXING_CARDIO,
            SessionType.FULL_BODY);
  }

  @Test
  void intervalsComeFirstForAthleticGoalToo() {
    List<SessionType> plan = splitBuilder.buildWeeklyPlan(TrainingGoal.ATHLETIC, 5, 1);

    assertThat(plan).first().isEqualTo(SessionType.INTERVALS_CARDIO);
  }

  @Test
  void rejectsOutOfRangeLiftDays() {
    assertThatThrownBy(() -> splitBuilder.buildWeeklyPlan(TrainingGoal.MUSCLE, 2, 0))
        .isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> splitBuilder.buildWeeklyPlan(TrainingGoal.MUSCLE, 6, 0))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void rejectsOutOfRangeCardioDays() {
    assertThatThrownBy(() -> splitBuilder.buildWeeklyPlan(TrainingGoal.MUSCLE, 3, -1))
        .isInstanceOf(IllegalArgumentException.class);
    assertThatThrownBy(() -> splitBuilder.buildWeeklyPlan(TrainingGoal.MUSCLE, 3, 4))
        .isInstanceOf(IllegalArgumentException.class);
  }
}
