package com.projecttheme.morningbrief.adapter.in.scheduler;

import static org.assertj.core.api.Assertions.assertThat;

import com.projecttheme.morningbrief.domain.MorningBriefResult;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class MorningBriefSchedulerTest {

  @Test
  void delegatesToSendMorningBriefOnEachFire() {
    boolean[] called = {false};
    MorningBriefScheduler scheduler =
        new MorningBriefScheduler(() -> {
          called[0] = true;
          return MorningBriefResult.sent(LocalDate.of(2026, 12, 22));
        });

    scheduler.sendDailyBrief();

    assertThat(called[0]).isTrue();
  }
}
