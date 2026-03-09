CREATE TABLE clients (
                         id BIGSERIAL PRIMARY KEY,
                         nom VARCHAR(100) NOT NULL,
                         prenom VARCHAR(100) NOT NULL,
                         email VARCHAR(150) UNIQUE NOT NULL,
                         telephone VARCHAR(20),
                         adresse TEXT,
                         date_naissance DATE,
                         created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);