package com.projecttheme.morningbrief.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "brief_delivery")
class BriefDeliveryJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "delivery_date", nullable = false)
  private LocalDate deliveryDate;

  @Column(name = "sent_at", nullable = false)
  private Instant sentAt;

  protected BriefDeliveryJpaEntity() {}

  BriefDeliveryJpaEntity(LocalDate deliveryDate, Instant sentAt) {
    this.deliveryDate = deliveryDate;
    this.sentAt = sentAt;
  }

  LocalDate getDeliveryDate() {
    return deliveryDate;
  }

  Instant getSentAt() {
    return sentAt;
  }
}
