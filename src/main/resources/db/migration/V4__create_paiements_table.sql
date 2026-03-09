CREATE TABLE paiements (
                           id BIGSERIAL PRIMARY KEY,
                           montant DECIMAL(10,2) NOT NULL,
                           date_paiement DATE NOT NULL,
                           mode_paiement VARCHAR(50) NOT NULL,
                           reference VARCHAR(100) UNIQUE,
                           statut VARCHAR(30) DEFAULT 'EN_ATTENTE',
                           contrat_id BIGINT NOT NULL,
                           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                           CONSTRAINT fk_contrat_paiement
                               FOREIGN KEY (contrat_id)
                                   REFERENCES contrats(id)
);