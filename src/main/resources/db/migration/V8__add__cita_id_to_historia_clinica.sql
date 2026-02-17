ALTER TABLE historia_clinica ADD COLUMN cita_id BIGINT;
ALTER TABLE historia_clinica ADD CONSTRAINT fk_historia_cita
FOREIGN KEY (cita_id) REFERENCES cita(id);