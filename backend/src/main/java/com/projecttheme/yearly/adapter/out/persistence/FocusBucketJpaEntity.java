package com.projecttheme.yearly.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "focus_bucket")
class FocusBucketJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private int year;

  @Column(nullable = false)
  private String title;

  private String information;

  @Column(name = "created_date", nullable = false)
  private LocalDate createdDate;

  protected FocusBucketJpaEntity() {}

  FocusBucketJpaEntity(int year, String title, String information, LocalDate createdDate) {
    this.year = year;
    this.title = title;
    this.information = information;
    this.createdDate = createdDate;
  }

  Long getId() {
    return id;
  }

  int getYear() {
    return year;
  }

  String getTitle() {
    return title;
  }

  String getInformation() {
    return information;
  }

  LocalDate getCreatedDate() {
    return createdDate;
  }
}
