-- Migración: agregar columna 'activa' a la tabla receta
ALTER TABLE receta
ADD COLUMN activa BOOLEAN NOT NULL DEFAULT TRUE;