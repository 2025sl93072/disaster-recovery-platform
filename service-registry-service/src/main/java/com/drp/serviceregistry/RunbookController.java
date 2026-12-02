package com.drp.serviceregistry;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RunbookController {

    private final RunbookRepository repository;

    public RunbookController(RunbookRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/runbooks")
    public List<Runbook> getAllRunbooks() {
        return repository.findAll();
    }

    @GetMapping("/runbook/{id}")
    public ResponseEntity<Runbook> getRunbook(@PathVariable String id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/runbook")
    public Runbook createRunbook(@RequestBody Runbook runbook) {
        return repository.save(runbook);
    }

    @GetMapping("/health")
    public String health() {
        return "UP";
    }
}
