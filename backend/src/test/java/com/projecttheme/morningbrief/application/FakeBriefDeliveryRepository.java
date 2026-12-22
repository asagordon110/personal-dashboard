package com.projecttheme.morningbrief.application;

import com.projecttheme.morningbrief.application.port.out.BriefDeliveryRepository;
import java.time.Instant;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

class FakeBriefDeliveryRepository implements BriefDeliveryRepository {

  private final Set<LocalDate> deliveredDates = new HashSet<>();

  @Override
  public boolean existsForDate(LocalDate date) {
    return deliveredDates.contains(date);
  }

  @Override
  public void recordDelivery(LocalDate date, Instant sentAt) {
    deliveredDates.add(date);
  }
}
