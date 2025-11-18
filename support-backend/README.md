# **README.md — Backend Spring Boot**

# Support Backend – API de Gestión de Usuarios y Tickets

**Desarrollado por:** *José Gabriel Mejía Martínez*
**Versión:** 1.0.0
**Arquitectura:** *Arquitectura en Capas (layers)*

---

## Descripción General

Este proyecto implementa una API REST para gestionar:

* Usuarios
* Tickets
* Autenticación mediante JWT

Es la API principal del sistema, mientras que el gateway NestJS actúa como reverse proxy y orquestador.

---

# **Arquitectura**

El backend está construido bajo principios de **Clean Architecture**, respetando capas desacopladas:

```
domain/
  ├── model
  ├── repository
application/
  ├── usecases
  ├── service
infrastructure/
  ├── controllers
  ├── repository (Spring Data JPA)
  ├── config
  ├── exception handlers
```

Beneficios:

* Bajo acoplamiento
* Fácil de testear
* Fácil de extender
* DTOs, entidades y lógica separadas
* Manejo centralizado de excepciones

---

# **Tecnologías Utilizadas**

| Tecnología            | Uso                          |
| --------------------- | ---------------------------- |
| Java 17               | Lenguaje principal           |
| Spring Boot 3.x       | Framework                    |
| Spring Data JPA       | Persistencia                 |
| H2 Database           | DB en memoria para la prueba |
| Lombok                | Simplifica POJOs             |
| MapStruct             | Mapeo entre DTOs y Entities  |
| Spring Security + JWT | Autenticación                |
| OpenAPI / Swagger     | Documentación de API         |
| JUnit 5               | Pruebas unitarias            |
| Dockerfile            | Contenerización opcional     |

---

# **Cómo ejecutar**

## Opción 1: Ejecutar desde Maven Wrapper

```bash
./mvnw spring-boot:run
```

## Opción 2: Ejecutar el jar

```bash
java -jar target/support-backend.jar
```

## Opción 3: Con Docker

```bash
docker build -t support-backend .
docker run -p 8080:8080 support-backend
```

Servidor disponible en:

`http://localhost:8080`

---

# **Documentación – Swagger / OpenAPI**

Disponible automáticamente en:

* **Swagger UI:**
  `http://localhost:8080/swagger-ui/index.html`

* **OpenAPI JSON:**
  `http://localhost:8080/v3/api-docs`

* **OpenAPI YAML:**
  `http://localhost:8080/v3/api-docs.yaml`

---

# **Modelos**

## Usuario

```json
{
  "id": "UUID",
  "nombres": "string",
  "apellidos": "string",
  "fechaCreacion": "2025-01-01T10:15:00",
  "fechaActualizacion": "2025-01-01T10:15:00"
}
```

## Ticket

```json
{
  "id": "UUID",
  "descripcion": "string (max 500 chars)",
  "usuarioId": "UUID",
  "status": "ABIERTO | CERRADO",
  "fechaCreacion": "2025-01-01T10:15:00",
  "fechaActualizacion": "2025-01-01T10:15:00"
}
```

---

# **Seguridad (JWT)**

### Endpoint de Login

```
POST /api/auth/login
```

Respuesta contiene:

```json
{ "token": "JWT_TOKEN" }
```

El token debe enviarse en:

```
Authorization: Bearer <TOKEN>
```

---

# **Endpoints Disponibles**

A continuación la lista completa con verbo HTTP y URL.

---

# **AUTH**

### **POST** `/api/auth/login`

Realiza login y genera JWT.

---

# **USERS – CRUD Usuarios**

| Verbo      | Endpoint          | Descripción               |
| ---------- | ----------------- | ------------------------- |
| **GET**    | `/api/users`      | Listar todos los usuarios |
| **GET**    | `/api/users/{id}` | Obtener usuario por ID    |
| **POST**   | `/api/users`      | Crear usuario             |
| **PUT**    | `/api/users/{id}` | Actualizar usuario        |
| **DELETE** | `/api/users/{id}` | Eliminar usuario          |

### Ejemplo de creación

```json
{
  "nombres": "Jose",
  "apellidos": "Mejia"
}
```

---

# **TICKETS – CRUD + Filtros + Paginación**

| Verbo      | Endpoint            | Descripción                      |
| ---------- | ------------------- | -------------------------------- |
| **GET**    | `/api/tickets`      | Listado con filtros y paginación |
| **GET**    | `/api/tickets/{id}` | Obtener ticket por ID            |
| **POST**   | `/api/tickets`      | Crear ticket                     |
| **PUT**    | `/api/tickets/{id}` | Actualizar ticket                |
| **DELETE** | `/api/tickets/{id}` | Eliminar ticket                  |

### Filtros disponibles en `/api/tickets`

| Parámetro   | Descripción                   |
| ----------- | ----------------------------- |
| `status`    | ABIERTO / CERRADO             |
| `usuarioId` | Ticket creados por un usuario |
| `page`      | Página                        |
| `size`      | Tamaño                        |

Ejemplo:

```
GET /api/tickets?status=ABIERTO&usuarioId=UUID&page=0&size=5
```

---

# **Pruebas**

Este backend incluye:

* Pruebas unitarias JUnit 5
* Pruebas de integración
* Uso de H2 para pruebas automatizadas

---

# Manejo de excepciones

Incluye:

* Controlador global `@ControllerAdvice`
* Respuestas con estructura uniforme
* Menú claro de errores comunes:

  * 400 → Validación
  * 404 → No encontrado
  * 409 → Conflicto
  * 500 → Error interno

---

# Buenas Prácticas

* Aplicación de principios **SOLID**
* Uso de DTOs para entrada y salida
* Separación entre Entity, DTO, Mapper
* Servicios desacoplados de la capa web
* Validación con `@Valid` y `jakarta.validation`

---

# Contacto

**José Gabriel Mejía Martínez**
Ingeniero de Software – Backend & Frontend
Correo: *josmejia.2401@gmail.com*

---