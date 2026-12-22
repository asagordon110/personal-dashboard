package com.projecttheme.morningbrief.application;

import com.projecttheme.morningbrief.application.port.in.SendMorningBrief;
import com.projecttheme.morningbrief.application.port.out.BriefDeliveryRepository;
import com.projecttheme.morningbrief.application.port.out.Notifier;
import com.projecttheme.morningbrief.domain.MorningBriefResult;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import org.springframework.stereotype.Service;

@Service
public class SendMorningBriefService implements SendMorningBrief {

  private final Clock clock;
  private final MorningBriefComposer composer;
  private final BriefDeliveryRepository briefDeliveryRepository;
  private final Notifier notifier;

  public SendMorningBriefService(
      Clock clock,
      MorningBriefComposer composer,
      BriefDeliveryRepository briefDeliveryRepository,
      Notifier notifier) {
    this.clock = clock;
    this.composer = composer;
    this.briefDeliveryRepository = briefDeliveryRepository;
    this.notifier = notifier;
  }

  @Override
  public MorningBriefResult sendMorningBrief() {
    LocalDate today = LocalDate.now(clock);
    if (briefDeliveryRepository.existsForDate(today)) {
      return MorningBriefResult.alreadySentToday(today);
    }

    MorningBriefComposer.ComposedBrief composed = composer.compose();
    notifier.send(composed.subject(), composed.body());
    briefDeliveryRepository.recordDelivery(composed.date(), Instant.now(clock));
    return MorningBriefResult.sent(composed.date());
  }
}
