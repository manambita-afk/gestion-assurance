CREATE TABLE utilisateurs (
                              id BIGSERIAL PRIMARY KEY,
                              username VARCHAR(100) UNIQUE NOT NULL,
                              password VARCHAR(255) NOT NULL,
                              role VARCHAR(30) NOT NULL,
                              actif BOOLEAN DEFAULT TRUE,
                              client_id BIGINT,
                              created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                              CONSTRAINT fk_client_user
                                  FOREIGN KEY (client_id)
                                      REFERENCES clients(id)
);