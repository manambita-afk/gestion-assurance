package com.assurance.controller;

import com.assurance.entity.Sinistre;
import com.assurance.service.SinistreService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sinistres")
@RequiredArgsConstructor
public class SinistreController {

    private final SinistreService sinistreService;

    @GetMapping
    public ResponseEntity<List<Sinistre>> findAll() {
        return ResponseEntity.ok(sinistreService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sinistre> findById(
            @PathVariable Long id) {
        return sinistreService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/contrat/{contratId}")
    public ResponseEntity<List<Sinistre>> findByContrat(
            @PathVariable Long contratId) {
        return ResponseEntity.ok(
                sinistreService.findByContratId(contratId));
    }

    @PostMapping
    public ResponseEntity<Sinistre> save(
            @RequestBody Sinistre sinistre) {
        return ResponseEntity.ok(sinistreService.save(sinistre));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        sinistreService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}