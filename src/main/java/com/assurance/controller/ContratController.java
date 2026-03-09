package com.assurance.controller;

import com.assurance.entity.Contrat;
import com.assurance.service.ContratService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/contrats")
@RequiredArgsConstructor
public class ContratController {

    private final ContratService contratService;

    @GetMapping
    public ResponseEntity<List<Contrat>> findAll() {
        return ResponseEntity.ok(contratService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contrat> findById(@PathVariable Long id) {
        return contratService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<Contrat>> findByClient(
            @PathVariable Long clientId) {
        return ResponseEntity.ok(
                contratService.findByClientId(clientId));
    }

    @PostMapping
    public ResponseEntity<Contrat> save(
            @RequestBody Contrat contrat) {
        return ResponseEntity.ok(contratService.save(contrat));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        contratService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}