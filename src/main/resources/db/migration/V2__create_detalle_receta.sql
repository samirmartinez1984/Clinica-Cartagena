-- Migración: creación de tabla detalle_receta
CREATE TABLE detalle_receta (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    receta_id BIGINT NOT NULL,
    inventario_id BIGINT NOT NULL,
    cantidad INT NOT NULL,

    CONSTRAINT fk_detalle_receta_receta
        FOREIGN KEY (receta_id) REFERENCES receta(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_detalle_receta_inventario
        FOREIGN KEY (inventario_id) REFERENCES inventario(id)
        ON DELETE RESTRICT
);