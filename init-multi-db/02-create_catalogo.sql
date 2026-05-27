-- BASE DE DATOS: catalogo_db (Microservicio catalogo)
\c catalogo_db

-- 1. ELIMINACION DE TABLAS EN JERARQUIA INVERSA
DROP TABLE IF EXISTS juego_categoria CASCADE;
DROP TABLE IF EXISTS juegos CASCADE;
DROP TABLE IF EXISTS categorias CASCADE;

-- 2. CREACION DE TABLAS MAESTRAS
CREATE TABLE categorias (
    slug VARCHAR(50) PRIMARY KEY,
    nombre VARCHAR(100),
    descripcion TEXT
);

CREATE TABLE juegos (
    sku VARCHAR(50) PRIMARY KEY,
    titulo VARCHAR(150),
    precio DECIMAL(10,2),
    plataforma VARCHAR(50)
);
CREATE INDEX idx_juegos_sku ON juegos(sku);

CREATE TABLE juego_categoria (
    sku VARCHAR(50) REFERENCES juegos(sku),
    categoria_slug VARCHAR(50) REFERENCES categorias(slug),
    PRIMARY KEY(sku, categoria_slug)
);
CREATE INDEX idx_juego_categoria_sku ON juego_categoria(sku);

-- 3. TABLAS DE PROYECCION (SINCRONIZADAS POR KAFKA)

-- 4. INSERCION DE DATOS DE PRUEBA (CASOS NORMALES Y BORDE)
INSERT INTO categorias VALUES ('rpg', 'Role Playing Game', 'Juegos de rol'), ('action', 'Acción', 'Juegos de disparos');
INSERT INTO juegos VALUES ('ZELDA-BOTW', 'Zelda: BOTW', 59.99, 'Switch'), ('ELDEN-RING', 'Elden Ring', 69.99, 'PC');
INSERT INTO juego_categoria VALUES ('ZELDA-BOTW', 'rpg'), ('ELDEN-RING', 'rpg');
