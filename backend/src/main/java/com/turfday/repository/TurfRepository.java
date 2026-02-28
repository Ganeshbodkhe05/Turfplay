package com.turfday.repository;

import com.turfday.entity.Turf;
import com.turfday.enums.ApprovalStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TurfRepository extends JpaRepository<Turf, Long> {
    List<Turf> findByOwnerId(Long ownerId);
    List<Turf> findByApprovalStatus(ApprovalStatus approvalStatus);
}
