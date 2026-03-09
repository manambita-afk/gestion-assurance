CREATE TABLE sinistres (
                           id BIGSERIAL PRIMARY KEY,
                           numero VARCHAR(50) UNIQUE NOT NULL,
                           date_declaration DATE NOT NULL,
                           description TEXT,
                           statut VARCHAR(30) DEFAULT 'DECLARE',
                           montant_reclame DECIMAL(10,2),
                           montant_indemnise DECIMAL(10,2),
                           contrat_id BIGINT NOT NULL,
                           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                           CONSTRAINT fk_contrat
                               FOREIGN KEY (contrat_id)
                                   REFERENCES contrats(id)
);