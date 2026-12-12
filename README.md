# Gestión de solicitudes · Examen final Arquitectura de Software

Aplicación base Spring Boot 3 / Java 17 con MVC Thymeleaf, API REST, JPA/MySQL, reglas de cálculo, flujo de estados, historial, filtros, paginación y dashboard. El esquema se crea/actualiza con Hibernate al iniciar.

## Requisitos e inicio local

1. Instalar JDK 17 y Maven 3.9+ (o abrir `01_Proyecto/pom.xml` en IntelliJ IDEA).
2. Iniciar MySQL desde XAMPP; en phpMyAdmin crear la base `arquitectura_software` con cotejamiento `utf8mb4_unicode_ci`.
3. XAMPP predeterminado: `DB_URL=jdbc:mysql://localhost:3306/arquitectura_software`, `DB_USER=root`, `DB_PASSWORD=` vacío. Si tu configuración difiere, ajustar las variables.
4. Abrir una terminal en `01_Proyecto`, ejecutar `mvn spring-boot:run` y abrir `http://localhost:8080`.
5. Desde `01_Proyecto`, ejecutar `mvn test`.

La versión de desarrollo usa `ddl-auto=update`; para datos reproducibles ejecutar `02_BaseDatos/seed.sql` después de crear las tablas (iniciar una vez la app). El script inserta clientes, técnicos, 60 solicitudes y sus historiales. Cambiar credenciales por variables de entorno; nunca subir secretos.

## API

`GET /api/clientes`, `POST /api/clientes`, `GET /api/solicitudes?page=0&size=10`, `POST /api/solicitudes` (requiere `Idempotency-Key`), `GET /api/solicitudes/{id}`, `PATCH /api/solicitudes/{id}/estado`, `GET /api/solicitudes/{id}/historial`, `GET /api/dashboard`.

Ejemplo de alta: `{"clienteId":1,"tipo":"SOFTWARE","equipos":3,"prioridad":"URGENTE"}`. Transición: `{"destino":"CANCELADA","detalle":"solicitud del cliente","version":0}`. Los estados válidos se implementan en `EstadosSolicitud`.

## Entrega y publicación

Ver `06_Informe.pdf`, `07_UsoIA.pdf`, diagramas UML en PDF, colección Postman y `02_BaseDatos/seed.sql`. Para Railway se incluyen `Dockerfile` y `railway.toml`; conectar una instancia persistente MySQL e inyectar las variables de conexión. El repositorio está publicado en https://github.com/Jeremypxp/SpringBoot_GestionSolicitudes; aún falta una URL pública de la aplicación. Ejecutar las pruebas contra producción y completar evidencias. El ZIP está nombrado con tus apellidos y nombres.
