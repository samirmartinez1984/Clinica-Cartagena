-- Tabla de usuarios del sistema
CREATE TABLE usuario (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(100) NOT NULL,
    contrasena VARCHAR(100) NOT NULL,
    activo BOOLEAN NOT NULL,
    rol ENUM('ADMIN', 'MEDICO', 'RECEPCIONISTA') NOT NULL
);

-- Tabla de médicos registrados
CREATE TABLE medico (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    documento VARCHAR(50) NOT NULL,
    especialidad VARCHAR(100),
    telefono VARCHAR(20),
    email VARCHAR(100),
    direccion VARCHAR(150),
    activo BOOLEAN NOT NULL
);

-- Tabla de pacientes
CREATE TABLE paciente (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    documento VARCHAR(50) NOT NULL,
    fecha_nacimiento DATE NOT NULL,
    telefono VARCHAR(20),
    email VARCHAR(100),
    direccion VARCHAR(150),
    fecha_registro DATETIME NOT NULL,
    activo BOOLEAN NOT NULL,
    tipo_documento ENUM('CC', 'TI', 'PASAPORTE') NOT NULL,
    sexo ENUM('MASCULINO', 'FEMENINO', 'OTROS') NOT NULL
);

-- Tabla de inventario de medicamentos
CREATE TABLE inventario (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre_medicamento VARCHAR(100) NOT NULL,
    presentacion VARCHAR(50),
    cantidad_disponible INT NOT NULL,
    cantidad_minima INT NOT NULL,
    fecha_ingreso DATE NOT NULL,
    fecha_vencimiento DATE NOT NULL,
    observaciones TEXT
);

-- Tabla de historias clínicas
CREATE TABLE historia_clinica (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    diagnostico TEXT,
    tratamiento TEXT,
    notas_medicas TEXT,
    fecha_registro DATETIME NOT NULL
);

-- Tabla de citas médicas
CREATE TABLE cita (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    fecha_hora DATETIME NOT NULL,
    motivo_consulta VARCHAR(255),
    observaciones TEXT,
    creado_por VARCHAR(100),
    estado ENUM('PROGRAMADA', 'CANCELADA', 'COMPLETADA') NOT NULL,
    medico_id BIGINT NOT NULL,
    paciente_id BIGINT NOT NULL,
    historia_clinica_id BIGINT UNIQUE,

    FOREIGN KEY (medico_id) REFERENCES medico(id),
    FOREIGN KEY (paciente_id) REFERENCES paciente(id),
    FOREIGN KEY (historia_clinica_id) REFERENCES historia_clinica(id)
);

-- Tabla de recetas médicas
CREATE TABLE receta (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    medicamento VARCHAR(100) NOT NULL,
    dosis VARCHAR(50),
    frecuencia VARCHAR(50),
    duracion VARCHAR(50),
    indicaciones TEXT,
    historia_clinica_id BIGINT NOT NULL,
    inventario_id BIGINT NOT NULL,

    FOREIGN KEY (historia_clinica_id) REFERENCES historia_clinica(id),
    FOREIGN KEY (inventario_id) REFERENCES inventario(id)
);