package com.projecttheme.morningbrief.adapter.in.scheduler;

import com.projecttheme.morningbrief.application.port.in.SendMorningBrief;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MorningBriefScheduler {

  private final SendMorningBrief sendMorningBrief;

  public MorningBriefScheduler(SendMorningBrief sendMorningBrief) {
    this.sendMorningBrief = sendMorningBrief;
  }

  @Scheduled(cron = "${projecttheme.morning-brief.cron}", zone = "America/Chicago")
  public void sendDailyBrief() {
    sendMorningBrief.sendMorningBrief();
  }
}
