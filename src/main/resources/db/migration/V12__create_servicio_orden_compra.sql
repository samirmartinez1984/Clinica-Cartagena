CREATE TABLE servicio (
id BIGINT AUTO_INCREMENT PRIMARY KEY,
nombre_servicio VARCHAR(255) NOT NULL,
descripcion TEXT,
precio DECIMAL(10,2) NOT NULL,
categoria VARCHAR(100),
activo BOOLEAN DEFAULT TRUE
);

CREATE TABLE orden_compra (
id BIGINT AUTO_INCREMENT PRIMARY KEY,
fecha_compra DATE NOT NULL,
estado_pago BOOLEAN DEFAULT FALSE,
total DECIMAL(10,2) NOT NULL,
paciente_id BIGINT,
servicio_id BIGINT,
CONSTRAINT fk_paciente FOREIGN KEY (paciente_id) REFERENCES paciente(id),
CONSTRAINT fk_servicio FOREIGN KEY (servicio_id) REFERENCES servicio(id)
);