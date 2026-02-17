-- Reordenar columnas en MEDICO
ALTER TABLE medico
MODIFY tipo_documento VARCHAR(20) NOT NULL AFTER nombre;

ALTER TABLE medico
MODIFY documento VARCHAR(50) NOT NULL AFTER tipo_documento;

-- Reordenar columnas en PACIENTE
ALTER TABLE paciente
MODIFY tipo_documento VARCHAR(20) NOT NULL AFTER nombre;

ALTER TABLE paciente
MODIFY documento VARCHAR(50) NOT NULL AFTER tipo_documento;