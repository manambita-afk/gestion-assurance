package com.assurance.controller;

import com.assurance.entity.Paiement;
import com.assurance.service.PaiementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/paiements")
@RequiredArgsConstructor
public class PaiementController {

    private final PaiementService paiementService;

    @GetMapping
    public ResponseEntity<List<Paiement>> findAll() {
        return ResponseEntity.ok(paiementService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Paiement> findById(
            @PathVariable Long id) {
        return paiementService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/contrat/{contratId}")
    public ResponseEntity<List<Paiement>> findByContrat(
            @PathVariable Long contratId) {
        return ResponseEntity.ok(
                paiementService.findByContratId(contratId));
    }

    @PostMapping
    public ResponseEntity<Paiement> save(
            @RequestBody Paiement paiement) {
        return ResponseEntity.ok(paiementService.save(paiement));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        paiementService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}