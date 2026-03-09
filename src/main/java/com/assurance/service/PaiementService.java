package com.assurance.service;

import com.assurance.entity.Contrat;
import com.assurance.entity.Paiement;
import com.assurance.repository.ContratRepository;
import com.assurance.repository.PaiementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PaiementService {

    private final PaiementRepository paiementRepository;
    private final ContratRepository contratRepository;

    public List<Paiement> findAll() {
        return paiementRepository.findAll();
    }

    public Optional<Paiement> findById(Long id) {
        return paiementRepository.findById(id);
    }

    public List<Paiement> findByContratId(Long contratId) {
        return paiementRepository.findByContratId(contratId);
    }

    public Paiement save(Paiement paiement) {
        if (paiement.getContrat() != null &&
                paiement.getContrat().getId() != null) {
            Contrat contrat = contratRepository
                    .findById(paiement.getContrat().getId())
                    .orElseThrow(() -> new RuntimeException(
                            "Contrat non trouvé !"));
            paiement.setContrat(contrat);
        }
        return paiementRepository.save(paiement);
    }

    public void deleteById(Long id) {
        paiementRepository.deleteById(id);
    }
}