\c promociones_db

-- 1. Eliminación en jerarquía inversa
DROP TABLE IF EXISTS descuentos_juego CASCADE;
DROP TABLE IF EXISTS cupones CASCADE;
DROP TABLE IF EXISTS juegos_proyeccion CASCADE;

-- 2. Proyección: Juegos (Datos mínimos necesarios) [cite: 31]
CREATE TABLE juegos_proyeccion (
    sku VARCHAR(50) PRIMARY KEY,
    precio_original DECIMAL(10,2)
);

-- 3. Tabla Maestra: Cupones
CREATE TABLE cupones (
    codigo VARCHAR(20) PRIMARY KEY,
    descuento_porc INT,
    activo BOOLEAN DEFAULT TRUE
);

-- 4. Tabla Maestra: Descuentos Directos
CREATE TABLE descuentos_juego (
    id SERIAL PRIMARY KEY,
    sku_juego VARCHAR(50) REFERENCES juegos_proyeccion(sku),
    nuevo_precio DECIMAL(10,2),
    fecha_fin DATE
);

-- 5. Datos de prueba (Casos normales y borde) [cite: 48]
INSERT INTO cupones VALUES ('VERANO2026', 15);
-- Agregamos un juego a la proyección para poder crear un descuento directo
INSERT INTO juegos_proyeccion VALUES ('JUEGO-001', 59.99);
INSERT INTO descuentos_juego (sku_juego, nuevo_precio, fecha_fin) VALUES ('JUEGO-001', 45.00, '2026-12-31');