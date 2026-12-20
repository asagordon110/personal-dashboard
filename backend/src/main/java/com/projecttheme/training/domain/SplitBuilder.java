package com.projecttheme.training.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Picks the weekly training split (SPEC.md 4.3). Day-type sequences by lift-day count and the
 * first-choice cardio type by goal are spec'd directly; the remaining cardio priority order isn't,
 * so a reasonable default is documented here.
 */
public class SplitBuilder {

  private static final Map<Integer, List<SessionType>> LIFT_DAY_SEQUENCES =
      Map.of(
          3, List.of(SessionType.FULL_BODY, SessionType.FULL_BODY, SessionType.FULL_BODY),
          4, List.of(SessionType.UPPER, SessionType.LOWER, SessionType.UPPER, SessionType.LOWER),
          5,
              List.of(
                  SessionType.PUSH,
                  SessionType.PULL,
                  SessionType.LEGS,
                  SessionType.UPPER,
                  SessionType.LOWER));

  private static final Map<TrainingGoal, List<SessionType>> CARDIO_PRIORITY =
      Map.of(
          TrainingGoal.MUSCLE,
              List.of(
                  SessionType.BOXING_CARDIO,
                  SessionType.ZONE2_CARDIO,
                  SessionType.INTERVALS_CARDIO),
          TrainingGoal.ENDURANCE,
              List.of(
                  SessionType.INTERVALS_CARDIO,
                  SessionType.ZONE2_CARDIO,
                  SessionType.BOXING_CARDIO),
          TrainingGoal.ATHLETIC,
              List.of(
                  SessionType.INTERVALS_CARDIO,
                  SessionType.BOXING_CARDIO,
                  SessionType.ZONE2_CARDIO));

  public List<SessionType> buildWeeklyPlan(TrainingGoal goal, int liftDays, int cardioDays) {
    if (!LIFT_DAY_SEQUENCES.containsKey(liftDays)) {
      throw new IllegalArgumentException("liftDays must be 3, 4, or 5: " + liftDays);
    }
    if (cardioDays < 0 || cardioDays > 3) {
      throw new IllegalArgumentException("cardioDays must be 0-3: " + cardioDays);
    }

    List<SessionType> liftSequence = LIFT_DAY_SEQUENCES.get(liftDays);
    List<SessionType> cardioSequence = CARDIO_PRIORITY.get(goal).subList(0, cardioDays);

    return interleave(liftSequence, cardioSequence, liftDays, cardioDays);
  }

  /**
   * Evenly spreads cardio sessions among lift sessions so hard days don't stack, using the same
   * fair-distribution idea as Bresenham's line algorithm: at each slot, place the next cardio
   * session if doing so keeps its share of slots-so-far no higher than its overall share.
   */
  private static List<SessionType> interleave(
      List<SessionType> liftSequence,
      List<SessionType> cardioSequence,
      int liftDays,
      int cardioDays) {
    List<SessionType> plan = new ArrayList<>(liftDays + cardioDays);
    int liftPlaced = 0;
    int cardioPlaced = 0;
    while (liftPlaced < liftDays || cardioPlaced < cardioDays) {
      boolean placeCardio =
          cardioPlaced < cardioDays
              && (liftPlaced >= liftDays
                  || cardioPlaced * liftDays < (liftPlaced + 1) * cardioDays);
      if (placeCardio) {
        plan.add(cardioSequence.get(cardioPlaced));
        cardioPlaced++;
      } else {
        plan.add(liftSequence.get(liftPlaced));
        liftPlaced++;
      }
    }
    return plan;
  }
}
