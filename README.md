# 🎮 PixelPlay - Ecosistema de Microservicios
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen.svg?style=flat-square&logo=spring)
![Java](https://img.shields.io/badge/Java-17-orange.svg?style=flat-square&logo=java)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue.svg?style=flat-square&logo=postgresql)
![Apache Kafka](https://img.shields.io/badge/Apache%20Kafka-Event_Driven-black.svg?style=flat-square&logo=apachekafka)
![Docker](https://img.shields.io/badge/Docker-Containers-blue.svg?style=flat-square&logo=docker)
## 📝 Descripción del Proyecto
PixelPlay es un avanzado sistema de administración para una tienda de videojuegos, construido sobre una **arquitectura orientada a eventos (Event-Driven Architecture)** mediante microservicios. 
Este proyecto académico ha sido desarrollado implementando patrones de diseño empresariales, bases de datos independientes por servicio, comunicación síncrona (OpenFeign) y asíncrona (Apache Kafka), todo orquestado bajo un servidor de descubrimiento.
## 🏗️ Arquitectura y Tecnologías
- **Framework Principal:** Java Spring Boot.
- **Service Discovery:** Spring Cloud Netflix Eureka Server.
- **Comunicación Síncrona:** Spring Cloud OpenFeign.
- **Mensajería Asíncrona (Pub/Sub):** Apache Kafka.
- **Persistencia:** Spring Data JPA + PostgreSQL (Database per service).
- **Mapeo de Datos:** MapStruct + Lombok.
- **Trazabilidad:** Slf4j (Logs detallados por capa).
---
## 📦 Ecosistema de Microservicios
El sistema está compuesto por un Director de Orquesta (Eureka) y 10 microservicios de negocio. La comunicación asíncrona se dispara principalmente cuando se crea una venta en `ms-pedidos`.

| Microservicio | Puerto | Base de Datos | Rol en Kafka | Responsabilidad |
| :--- | :--- | :--- | :--- | :--- |
| `ms-eureka-server` | **8761** | - | - | *Service Registry* y descubrimiento de red. |
| `ms-pedidos` | **9001** | `pedidos` | **Productor** | Gestiona ventas y emite el evento `pedido-creado`. |
| `ms-inventario` | **9003** | `inventario` | Consumidor | Descuenta stock físico y digital. |
| `ms-catalogo` | **9004** | `catalogo` | Consumidor | Mantiene el listado y métricas de juegos más vendidos. |
| `ms-biblioteca` | **9005** | `biblioteca` | Consumidor | Añade el juego digital a la cuenta del usuario. |
| `ms-notificaciones` | **9006** | `notificaciones` | Consumidor | Envía correos de confirmación de compra. |
| `ms-pagos` | **9007** | `pagos` | Consumidor | Procesa el cobro y genera la boleta electrónica. |
| `ms-promociones` | **9008** | `promociones` | Consumidor | Otorga puntos de fidelidad ("Pixel Points"). |
| `ms-resenas` | **9009** | `resenas` | Consumidor | Habilita al jugador para calificar la compra. |
| `ms-soporte` | **9010** | `soporte` | Consumidor | Activa la garantía y gestión de tickets. |
| `ms-usuarios` | **9011** | `usuarios` | Consumidor | Actualiza el historial de compras del perfil gamer. |

---
## ⚙️ Estructura Interna (Clean Architecture)
Cada microservicio está estructurado siguiendo las mejores prácticas de separación de responsabilidades:
* `controller/`: Expone las APIs REST.
* `service/` & `service/impl/`: Contiene la lógica de negocio.
* `client/`: Interfaces Feign para la comunicación síncrona.
* `kafka/`: Productores y Consumidores de eventos.
* `repository/`: Interfaces de acceso a datos (Spring Data JPA).
* `entity/`: Modelos de dominio mapeados a la BD.
* `dto/`: Objetos de transferencia de datos.
* `mapper/`: Interfaces MapStruct para la conversión Entidad ↔ DTO.
* `exception/`: Manejo de errores centralizado (`ResourceNotFoundException`).
---
## 🚀 Cómo Ejecutar el Proyecto (Getting Started)
### 1. Requisitos Previos
* Java JDK 17 o superior.
* Maven.
* Docker & Docker Compose (para bases de datos).
* Apache Kafka (Corriendo localmente o vía contenedor).
* DBeaver (Para visualizar las bases de datos).
### 2. Levantar Bases de Datos
Se incluye un automatizador Docker en la carpeta `init-multi-db`.
1. Ingresar a la carpeta `init-multi-db`.
2. Ejecutar el archivo `docker_compile_dbs.bat` para instanciar el servidor PostgreSQL (puerto `5432`) y crear las 10 bases de datos de forma automática.
### 3. Orden de Ejecución
Para evitar errores de red (`Connection Refused`), el orden de encendido es **estricto**:
1. Iniciar **Apache Kafka** y **Zookeeper**.
2. Ejecutar **`ms-eureka-server`** (Asegurar que el panel web cargue en `http://localhost:8761`).
3. Ejecutar el Productor: **`ms-pedidos`**.
4. Ejecutar los Consumidores (El resto de los microservicios, el orden no importa).
---
## 🧪 Pruebas con Postman
Para probar el ciclo completo de la aplicación, puedes realizar las siguientes peticiones básicas asumiendo que pruebas `ms-soporte` o `ms-pedidos`:
**1. Crear un registro (POST)**
```http
POST http://localhost:9010/soporte
Content-Type: application/json
{
    "usuarioId": 150,
    "asunto": "Problema con mi código digital",
    "descripcion": "Compré el juego pero el código no aparece en mi biblioteca.",
    "estado": "ABIERTO"
}
