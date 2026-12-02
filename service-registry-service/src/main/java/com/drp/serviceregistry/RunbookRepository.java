package com.drp.serviceregistry;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RunbookRepository extends JpaRepository<Runbook, String> {
    Optional<Runbook> findByServiceType(String serviceType);
}
