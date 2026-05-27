-- ES FUNDAMENTAL EJECUTAR ESTE SCRIPT QUE PERMITE ELIMINAR LAS BASES DE DATOS
-- SI ES QUE EXISTEN, PARA LUEGO CREARLAS LIMPIAS SIN TABLAS Y DESDE CERO

SELECT 'CREATE DATABASE usuarios_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'usuarios_db') \gexec
SELECT 'CREATE DATABASE catalogo_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'catalogo_db') \gexec
SELECT 'CREATE DATABASE inventario_Db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'inventario_db') \gexec
SELECT 'CREATE DATABASE pedidos_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'pedidos_db') \gexec
SELECT 'CREATE DATABASE pagos_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'pagos_db') \gexec
SELECT 'CREATE DATABASE biblioteca_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'biblioteca_db') \gexec
SELECT 'CREATE DATABASE notificaciones_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'notificaciones_db') \gexec
SELECT 'CREATE DATABASE resenas_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'resenas_db') \gexec
SELECT 'CREATE DATABASE promociones_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'promociones_db') \gexec
SELECT 'CREATE DATABASE soporte_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'soporte_db') \gexec