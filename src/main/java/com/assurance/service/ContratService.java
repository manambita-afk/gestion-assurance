package com.assurance.service;

import com.assurance.entity.Client;
import com.assurance.entity.Contrat;
import com.assurance.repository.ClientRepository;
import com.assurance.repository.ContratRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ContratService {

    private final ContratRepository contratRepository;
    private final ClientRepository clientRepository;

    public List<Contrat> findAll() {
        return contratRepository.findAll();
    }

    public Optional<Contrat> findById(Long id) {
        return contratRepository.findById(id);
    }

    public List<Contrat> findByClientId(Long clientId) {
        return contratRepository.findByClientId(clientId);
    }

    public Contrat save(Contrat contrat) {
        if (contrat.getClient() != null &&
                contrat.getClient().getId() != null) {
            Client client = clientRepository
                    .findById(contrat.getClient().getId())
                    .orElseThrow(() -> new RuntimeException(
                            "Client non trouvé !"));
            contrat.setClient(client);
        }
        return contratRepository.save(contrat);
    }

    public void deleteById(Long id) {
        contratRepository.deleteById(id);
    }
}