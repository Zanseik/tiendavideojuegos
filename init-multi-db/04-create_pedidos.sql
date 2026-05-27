\c pedidos_db
DROP TABLE IF EXISTS items_pedido CASCADE;
DROP TABLE IF EXISTS pedidos CASCADE;
DROP TABLE IF EXISTS usuarios_proyeccion CASCADE;
DROP TABLE IF EXISTS juegos_proyeccion CASCADE;

-- Proyecciones (Origen: Usuarios y Catalogo)
CREATE TABLE usuarios_proyeccion (
    email VARCHAR(100) PRIMARY KEY,
    nombre VARCHAR(100)
);

CREATE TABLE juegos_proyeccion (
    sku VARCHAR(50) PRIMARY KEY,
    precio_actual DECIMAL(10,2)
);

-- Tabla Maestra: Pedidos [cite: 84]
CREATE TABLE pedidos (
    id_pedido_alt SERIAL PRIMARY KEY,
    email_usuario VARCHAR(100) REFERENCES usuarios_proyeccion(email),
    total DECIMAL(10,2),
    estado VARCHAR(20) DEFAULT 'PENDIENTE'
);

-- Tabla Detalle
CREATE TABLE items_pedido (
    id SERIAL PRIMARY KEY,
    id_pedido_alt INT REFERENCES pedidos(id_pedido_alt),
    sku_juego VARCHAR(50) REFERENCES juegos_proyeccion(sku),
    cantidad INT
);

-- Datos de prueba
INSERT INTO usuarios_proyeccion VALUES ('user@test.com', 'Juan Perez');
INSERT INTO juegos_proyeccion VALUES ('JUEGO-001', 59.99);
INSERT INTO pedidos (email_usuario, total) VALUES ('user@test.com', 59.99);