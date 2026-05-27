\c soporte_db

-- 1. Limpieza [cite: 86]
DROP TABLE IF EXISTS mensajes_ticket CASCADE;
DROP TABLE IF EXISTS tickets CASCADE;
DROP TABLE IF EXISTS usuarios_proyeccion CASCADE;

-- 2. Proyección de Usuario (Sincronizada por Kafka) [cite: 22, 31]
CREATE TABLE usuarios_proyeccion (
    email VARCHAR(100) PRIMARY KEY
);

-- 3. Tablas Maestras
CREATE TABLE tickets (
    id_ticket SERIAL PRIMARY KEY,
    email_usuario VARCHAR(100) REFERENCES usuarios_proyeccion(email),
    asunto VARCHAR(150),
    estado VARCHAR(20) DEFAULT 'ABIERTO'
);

CREATE TABLE mensajes_ticket (
    id SERIAL PRIMARY KEY,
    id_ticket INT REFERENCES tickets(id_ticket),
    remitente_email VARCHAR(100),
    contenido TEXT,
    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 4. Datos de prueba: ESENCIAL insertar primero en la proyección
INSERT INTO usuarios_proyeccion VALUES ('user@test.com');
INSERT INTO tickets (email_usuario, asunto) VALUES ('user@test.com', 'Fallo en la descarga del juego');