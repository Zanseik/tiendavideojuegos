\c notificaciones_db
DROP TABLE IF EXISTS mensajes CASCADE;
DROP TABLE IF EXISTS plantillas CASCADE;
DROP TABLE IF EXISTS usuarios_proyeccion CASCADE;

-- Proyección: Usuarios
CREATE TABLE usuarios_proyeccion ( email VARCHAR(100) PRIMARY KEY, nombre VARCHAR(100) );

-- Tabla Maestra: Plantillas
CREATE TABLE plantillas (
    slug VARCHAR(50) PRIMARY KEY,
    asunto VARCHAR(150),
    cuerpo TEXT
);

-- Tabla Maestra: Mensajes
CREATE TABLE mensajes (
    id SERIAL PRIMARY KEY,
    email_usuario VARCHAR(100) REFERENCES usuarios_proyeccion(email),
    slug_plantilla VARCHAR(50) REFERENCES plantillas(slug),
    enviado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Datos de prueba
INSERT INTO plantillas VALUES ('BIENVENIDA', 'Bienvenido a la tienda', 'Hola {nombre}...');