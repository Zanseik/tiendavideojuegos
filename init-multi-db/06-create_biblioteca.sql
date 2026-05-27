\c biblioteca_db
DROP TABLE IF EXISTS licencias CASCADE;
DROP TABLE IF EXISTS juegos_proyeccion CASCADE;
DROP TABLE IF EXISTS usuarios_proyeccion CASCADE;

-- Proyecciones
CREATE TABLE usuarios_proyeccion ( email VARCHAR(100) PRIMARY KEY );
CREATE TABLE juegos_proyeccion ( sku VARCHAR(50) PRIMARY KEY, titulo VARCHAR(150) );

-- Tabla Maestra: Licencias
CREATE TABLE licencias (
    id SERIAL PRIMARY KEY,
    email_usuario VARCHAR(100) REFERENCES usuarios_proyeccion(email),
    sku_juego VARCHAR(50) REFERENCES juegos_proyeccion(sku),
    fecha_adquisicion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Datos de prueba
INSERT INTO usuarios_proyeccion VALUES ('user@test.com');
INSERT INTO juegos_proyeccion VALUES ('JUEGO-001', 'Elden Ring');
INSERT INTO licencias (email_usuario, sku_juego) VALUES ('user@test.com', 'JUEGO-001');