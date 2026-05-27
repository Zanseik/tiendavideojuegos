-- Microservicio: Reseñas
\c resenas_db

-- 1. Eliminación en jerarquía inversa 
DROP TABLE IF EXISTS valoraciones CASCADE;
DROP TABLE IF EXISTS juegos_proyeccion CASCADE;
DROP TABLE IF EXISTS usuarios_proyeccion CASCADE;

-- 2. Tablas de Proyección (Sincronizadas por Kafka) 
-- Estas tablas permiten que el servicio sea independiente y autosuficiente [cite: 10, 13]
CREATE TABLE usuarios_proyeccion (
    email VARCHAR(100) PRIMARY KEY,
    nombre VARCHAR(100)
);

CREATE TABLE juegos_proyeccion (
    sku VARCHAR(50) PRIMARY KEY,
    titulo VARCHAR(150)
);

-- 3. Tabla Maestra del Microservicio [cite: 7, 27]
CREATE TABLE valoraciones (
    id SERIAL PRIMARY KEY,
    sku_juego VARCHAR(50) REFERENCES juegos_proyeccion(sku),
    email_usuario VARCHAR(100) REFERENCES usuarios_proyeccion(email),
    puntaje INT CHECK (puntaje BETWEEN 1 AND 5),
    comentario TEXT
);

-- 4. Inserción de datos de prueba [cite: 7]
-- CRÍTICO: Primero insertamos en las proyecciones para que existan las referencias
INSERT INTO usuarios_proyeccion VALUES ('user@test.com', 'Juan Perez');
INSERT INTO juegos_proyeccion VALUES ('JUEGO-001', 'Elden Ring');

-- Ahora sí, la tabla maestra puede encontrar las llaves foráneas
INSERT INTO valoraciones (sku_juego, email_usuario, puntaje, comentario) 
VALUES ('JUEGO-001', 'user@test.com', 5, 'Excelente optimización y dirección de arte.');