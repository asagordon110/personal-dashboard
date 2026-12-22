package com.projecttheme.bucketlist.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "bucket_list_item")
class BucketListItemJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String description;

  @Column(nullable = false)
  private boolean done;

  @Column(name = "created_date", nullable = false)
  private LocalDate createdDate;

  protected BucketListItemJpaEntity() {}

  BucketListItemJpaEntity(String description, boolean done, LocalDate createdDate) {
    this.description = description;
    this.done = done;
    this.createdDate = createdDate;
  }

  Long getId() {
    return id;
  }

  String getDescription() {
    return description;
  }

  boolean isDone() {
    return done;
  }

  void setDone(boolean done) {
    this.done = done;
  }

  LocalDate getCreatedDate() {
    return createdDate;
  }
}
