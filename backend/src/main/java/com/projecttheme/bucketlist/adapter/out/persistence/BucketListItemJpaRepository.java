package com.projecttheme.bucketlist.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

interface BucketListItemJpaRepository extends JpaRepository<BucketListItemJpaEntity, Long> {}
