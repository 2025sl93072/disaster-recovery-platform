package com.drp.recoveryaction;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecoveryActionRepository extends JpaRepository<RecoveryAction, Long> {
    List<RecoveryAction> findByServiceId(String serviceId);
}
