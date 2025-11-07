# Componente B — Servicio de Proveedores y Facturas

Resumen
-------
Microservicio responsable de la gestión de proveedores y facturas. Implementado con Spring Boot y JPA. Utiliza PostgreSQL en producción y H2 en perfiles de desarrollo.

Ejecución rápida
----------------
1. Compilar y empaquetar:
```bash
cd "Componente B"
mvn clean package -DskipTests
```
2. Ejecutar en desarrollo (H2):
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```
3. Ejecutar en producción (PostgreSQL/Railway):
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=postgresql
```

Endpoints principales
---------------------
- `GET /api/v1/proveedores`
- `POST /api/v1/proveedores`
- `GET /api/v1/proveedores/{id}`
- `GET /api/v1/facturas`
- `POST /api/v1/facturas`
- `GET /api/v1/facturas/{id}`

Documentación
-------------
Swagger/OpenAPI disponible en ejecución: `http://localhost:8082/swagger-ui.html`

Configuración
-------------
Revisar `src/main/resources/application*.properties` para perfiles y parámetros de conexión.

Contacto
--------
Mantenimiento: equipo interno de desarrollo

