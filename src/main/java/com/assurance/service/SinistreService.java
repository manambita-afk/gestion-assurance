package com.assurance.service;

import com.assurance.entity.Contrat;
import com.assurance.entity.Sinistre;
import com.assurance.repository.ContratRepository;
import com.assurance.repository.SinistreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SinistreService {

    private final SinistreRepository sinistreRepository;
    private final ContratRepository contratRepository;

    public List<Sinistre> findAll() {
        return sinistreRepository.findAll();
    }

    public Optional<Sinistre> findById(Long id) {
        return sinistreRepository.findById(id);
    }

    public List<Sinistre> findByContratId(Long contratId) {
        return sinistreRepository.findByContratId(contratId);
    }

    public Sinistre save(Sinistre sinistre) {
        if (sinistre.getContrat() != null &&
                sinistre.getContrat().getId() != null) {
            Contrat contrat = contratRepository
                    .findById(sinistre.getContrat().getId())
                    .orElseThrow(() -> new RuntimeException(
                            "Contrat non trouvé !"));
            sinistre.setContrat(contrat);
        }
        return sinistreRepository.save(sinistre);
    }

    public void deleteById(Long id) {
        sinistreRepository.deleteById(id);
    }
}