package com.projecttheme.morningbrief.application.port.out;

import java.time.Instant;
import java.time.LocalDate;

public interface BriefDeliveryRepository {

  boolean existsForDate(LocalDate date);

  void recordDelivery(LocalDate date, Instant sentAt);
}
