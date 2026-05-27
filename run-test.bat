@echo off
echo ===== Iniciando Eureka Server =====
start "EUREKA" java -jar eureka\target\cl.pixelplay-eureka-1.0-SNAPSHOT.jar --spring.profiles.active=test

timeout /t 5 /nobreak > nul

echo ===== Iniciando Microservicios =====
start "MS-USUARIOS" java -jar ms-usuarios\target\cl.pixelplay-usuarios-0.0.1-SNAPSHOT.jar --spring.profiles.active=test
start "MS-CATALOGO" java -jar ms-catalogo\target\cl.pixelplay-catalogo-0.0.1-SNAPSHOT.jar --spring.profiles.active=test
start "MS-INVENTARIO" java -jar ms-inventario\target\cl.pixelplay-inventario-0.0.1-SNAPSHOT.jar --spring.profiles.active=test
start "MS-PEDIDOS" java -jar ms-pedidos\target\cl.pixelplay-pedidos-0.0.1-SNAPSHOT.jar --spring.profiles.active=test
start "MS-PAGOS" java -jar ms-pagos\target\cl.pixelplay-pagos-0.0.1-SNAPSHOT.jar --spring.profiles.active=test
start "MS-BIBLIOTECA" java -jar ms-biblioteca\target\cl.pixelplay-biblioteca-0.0.1-SNAPSHOT.jar --spring.profiles.active=test
start "MS-NOTIFICACIONES" java -jar ms-notificaciones\target\cl.pixelplay-notificaciones-0.0.1-SNAPSHOT.jar --spring.profiles.active=test
start "MS-RESENAS" java -jar ms-resenas\target\cl.pixelplay-resenas-0.0.1-SNAPSHOT.jar --spring.profiles.active=test
start "MS-PROMOCIONES" java -jar ms-promociones\target\cl.pixelplay-promociones-0.0.1-SNAPSHOT.jar --spring.profiles.active=test
start "MS-SOPORTE" java -jar ms-soporte\target\cl.pixelplay-soporte-0.0.1-SNAPSHOT.jar --spring.profiles.active=test
rem Agrega aqui los demas microservicios si necesitas

echo Todos los servicios han sido lanzados.
