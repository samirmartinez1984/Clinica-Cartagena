-- 1. Eliminar columnas antiguas de la tabla receta
-- Se elimina 'medicamento' que es reemplazado por la nueva estructura de detalles.
ALTER TABLE receta DROP COLUMN medicamento;
ALTER TABLE receta DROP COLUMN dosis;
ALTER TABLE receta DROP COLUMN duracion;
ALTER TABLE receta DROP COLUMN frecuencia;
ALTER TABLE receta DROP COLUMN indicaciones;
ALTER TABLE receta DROP COLUMN activa;

-- 2. Agregar columnas nuevas a la tabla detalle_receta
ALTER TABLE detalle_receta ADD COLUMN dosis VARCHAR(255);
ALTER TABLE detalle_receta ADD COLUMN duracion VARCHAR(255);
ALTER TABLE detalle_receta ADD COLUMN frecuencia VARCHAR(255);
ALTER TABLE detalle_receta ADD COLUMN indicaciones VARCHAR(255);
ALTER TABLE detalle_receta ADD COLUMN activa BOOLEAN DEFAULT TRUE;
