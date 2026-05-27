\c inventario_db
DROP TABLE IF EXISTS movimientos CASCADE;
DROP TABLE IF EXISTS claves CASCADE;
DROP TABLE IF EXISTS stock CASCADE;
DROP TABLE IF EXISTS juegos_proyeccion CASCADE;

-- Proyección: Juegos (Origen: Catalogo) [cite: 31]
CREATE TABLE juegos_proyeccion (
    sku VARCHAR(50) PRIMARY KEY,
    titulo VARCHAR(150)
);

-- Tabla Maestra: Stock
CREATE TABLE stock (
    sku_juego VARCHAR(50) PRIMARY KEY REFERENCES juegos_proyeccion(sku),
    cantidad_total INT DEFAULT 0,
    ultima_actualizacion TIMESTAMP
);

-- Tabla Maestra: Claves Digitales
CREATE TABLE claves (
    id_clave SERIAL PRIMARY KEY,
    sku_juego VARCHAR(50) REFERENCES juegos_proyeccion(sku),
    codigo_key VARCHAR(100) UNIQUE,
    estado VARCHAR(20) DEFAULT 'DISPONIBLE'
);

-- Datos de prueba
INSERT INTO juegos_proyeccion VALUES ('JUEGO-001', 'Elden Ring');
INSERT INTO stock VALUES ('JUEGO-001', 10, CURRENT_TIMESTAMP);