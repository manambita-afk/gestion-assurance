package com.assurance.repository;

import com.assurance.entity.Sinistre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SinistreRepository
        extends JpaRepository<Sinistre, Long> {

    List<Sinistre> findByContratId(Long contratId);
    List<Sinistre> findByStatut(String statut);
}