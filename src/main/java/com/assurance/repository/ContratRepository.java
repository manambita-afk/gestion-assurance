package com.assurance.repository;

import com.assurance.entity.Contrat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ContratRepository
        extends JpaRepository<Contrat, Long> {

    List<Contrat> findByClientId(Long clientId);
    List<Contrat> findByStatut(String statut);
    boolean existsByNumero(String numero);
}