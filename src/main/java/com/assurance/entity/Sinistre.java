package com.assurance.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "sinistres")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Sinistre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String numero;

    private LocalDate dateDeclaration;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String statut;

    @Column(name = "montant_reclame")
    private BigDecimal montantReclame;

    @Column(name = "montant_indemnise")
    private BigDecimal montantIndemnise;

    @ManyToOne
    @JoinColumn(name = "contrat_id")
    private Contrat contrat;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}