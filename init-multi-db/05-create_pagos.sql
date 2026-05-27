\c pagos_db
DROP TABLE IF EXISTS reembolsos CASCADE;
DROP TABLE IF EXISTS transacciones CASCADE;
DROP TABLE IF EXISTS pedidos_proyeccion CASCADE;

-- Proyección: Pedidos (Origen: Pedidos)
CREATE TABLE pedidos_proyeccion (
    id_pedido_alt INT PRIMARY KEY,
    total_a_pagar DECIMAL(10,2)
);

-- Tabla Maestra: Transacciones
CREATE TABLE transacciones (
    id_tx SERIAL PRIMARY KEY,
    id_pedido_alt INT REFERENCES pedidos_proyeccion(id_pedido_alt),
    metodo VARCHAR(50),
    estado VARCHAR(20),
    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla Maestra: Reembolsos
CREATE TABLE reembolsos (
    id_reembolso SERIAL PRIMARY KEY,
    id_tx INT REFERENCES transacciones(id_tx),
    monto DECIMAL(10,2),
    motivo TEXT
);

-- Datos de prueba
INSERT INTO pedidos_proyeccion VALUES (1, 59.99);
INSERT INTO transacciones (id_pedido_alt, metodo, estado) VALUES (1, 'CREDITO', 'COMPLETADO');