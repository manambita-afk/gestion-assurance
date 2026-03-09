CREATE TABLE contrats (
                          id BIGSERIAL PRIMARY KEY,
                          numero VARCHAR(50) UNIQUE NOT NULL,
                          type VARCHAR(50) NOT NULL,
                          date_debut DATE NOT NULL,
                          date_fin DATE NOT NULL,
                          prime DECIMAL(10,2) NOT NULL,
                          statut VARCHAR(30) DEFAULT 'EN_ATTENTE',
                          client_id BIGINT NOT NULL,
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                          CONSTRAINT fk_client
                              FOREIGN KEY (client_id)
                                  REFERENCES clients(id)
);