ALTER TABLE medico
ADD COLUMN usuario_id BIGINT NOT NULL;

ALTER TABLE medico
ADD CONSTRAINT fk_medico_usuario
FOREIGN KEY (usuario_id) REFERENCES usuario(id);