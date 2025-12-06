-- Migration timestamp: 2025.12.06.03.24.32
-- Naming convention: Vyyyy.MM.dd.HH.mm.ss__meaningful_name.sql (example: V2025.12.06.03.24.32__initial_migration.sql)
CREATE SCHEMA IF NOT EXISTS servic_two;

CREATE TABLE IF NOT EXISTS servic_two.servic-two_template_entity (
    id BIGSERIAL PRIMARY KEY,
    sample_field VARCHAR(255) NOT NULL,
    example_value VARCHAR(255),
    status VARCHAR(50) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_servic-two_status ON servic_two.servic-two_template_entity(status);
CREATE INDEX IF NOT EXISTS idx_servic-two_created_at ON servic_two.servic-two_template_entity(created_at);
