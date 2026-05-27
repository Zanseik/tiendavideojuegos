-- BASE DE DATOS: usuarios_db (Microservicio usuarios)
\c usuarios_db

-- 1. ELIMINACION DE TABLAS EN JERARQUIA INVERSA
DROP TABLE IF EXISTS roles CASCADE;
DROP TABLE IF EXISTS perfiles CASCADE;
DROP TABLE IF EXISTS usuarios CASCADE;

-- 2. CREACION DE TABLAS MAESTRAS
CREATE TABLE usuarios (
    email VARCHAR(100) PRIMARY KEY,
    nombre VARCHAR(100),
    password VARCHAR(255),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE perfiles (
    email VARCHAR(100) PRIMARY KEY REFERENCES usuarios(email),
    bio TEXT,
    avatar_url VARCHAR(255),
    telefono VARCHAR(20)
);

CREATE TABLE roles (
    id SERIAL PRIMARY KEY,
    nombre_rol VARCHAR(50) UNIQUE,
    descripcion VARCHAR(255)
);

-- 3. TABLAS DE PROYECCION (SINCRONIZADAS POR KAFKA)

-- 4. INSERCION DE DATOS DE PRUEBA (CASOS NORMALES Y BORDE)
INSERT INTO usuarios VALUES ('admin@game.com', 'Admin', 'hash123', NOW()), ('user1@mail.com', 'Juan Perez', 'pass123', NOW());
INSERT INTO perfiles VALUES ('admin@game.com', 'Bio admin', 'url1', '12345'), ('user1@mail.com', 'Gamer pro', 'url2', '67890');
INSERT INTO roles VALUES (1, 'ADMIN', 'Administrador total'), (2, 'CLIENTE', 'Usuario final');
