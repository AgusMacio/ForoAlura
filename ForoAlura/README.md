# Foro Alura API

API REST para gestión de tópicos de foro académico.  
Stack: Spring Boot 3.2 · Spring Security · JWT · PostgreSQL · Java 17

---

## Setup

### 1. Base de datos

```bash
psql -U postgres -f schema.sql
```

### 2. Variables de entorno

| Variable         | Default                                           |
|------------------|---------------------------------------------------|
| `DB_HOST`        | `localhost`                                       |
| `DB_NAME`        | `foroalura`                                       |
| `DB_USER`        | `postgres`                                        |
| `DB_PASSWORD`    | `postgres`                                        |
| `JWT_SECRET`     | `foroalura-secret-key-change-in-production-32chars` |
| `JWT_EXPIRATION` | `86400000` (24h en ms)                            |

### 3. Ejecutar

```bash
./mvnw spring-boot:run
```

---

## Endpoints

### Autenticación

```
POST /login
```

```json
{
  "email": "admin@foroalura.com",
  "password": "123456"
}
```

Respuesta:
```json
{
  "token": "eyJ...",
  "type": "Bearer"
}
```

---

### Tópicos

Todos los endpoints de `/topicos` requieren:
```
Authorization: Bearer <token>
```

| Método | Ruta            | Descripción                    |
|--------|-----------------|--------------------------------|
| POST   | `/topicos`      | Crear tópico                   |
| GET    | `/topicos`      | Listar tópicos (paginado)      |
| GET    | `/topicos/{id}` | Detalle de un tópico           |
| PUT    | `/topicos/{id}` | Actualizar tópico (solo autor) |
| DELETE | `/topicos/{id}` | Eliminar tópico (solo autor)   |

#### POST /topicos

```json
{
  "titulo": "Error al configurar Spring Security",
  "mensaje": "Tengo un problema con la configuración de JWT...",
  "curso": "Spring Boot"
}
```

#### GET /topicos

```
GET /topicos?page=0&size=10&sort=fechaCreacion,desc
```

#### PUT /topicos/{id}

Todos los campos son opcionales:

```json
{
  "titulo": "Nuevo título",
  "estado": "SOLUCIONADO"
}
```

---

## Códigos de respuesta

| Código | Situación                               |
|--------|-----------------------------------------|
| 200    | OK                                      |
| 201    | Tópico creado                           |
| 204    | Tópico eliminado                        |
| 400    | Validación fallida                      |
| 401    | Token ausente o inválido                |
| 403    | No es el autor del tópico               |
| 404    | Tópico no encontrado                    |
| 409    | Tópico duplicado (mismo título+mensaje) |

---

## Estructura

```
src/main/java/com/foroAlura/
├── ForoAluraApplication.java
├── config/
│   └── SecurityConfig.java
├── controller/
│   ├── AuthController.java
│   └── TopicoController.java
├── dto/
│   ├── request/
│   │   ├── LoginRequest.java
│   │   ├── CreateTopicoRequest.java
│   │   └── UpdateTopicoRequest.java
│   └── response/
│       ├── TokenResponse.java
│       ├── AutorResponse.java
│       ├── TopicoSummaryResponse.java
│       ├── TopicoDetailResponse.java
│       └── RespuestaResponse.java
├── exception/
│   ├── DuplicateResourceException.java
│   ├── ForbiddenException.java
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
├── model/
│   ├── EstadoTopico.java
│   ├── Respuesta.java
│   ├── Topico.java
│   └── Usuario.java
├── repository/
│   ├── RespuestaRepository.java
│   ├── TopicoRepository.java
│   └── UsuarioRepository.java
├── security/
│   ├── JwtAuthFilter.java
│   └── JwtService.java
└── service/
    ├── AuthService.java
    └── TopicoService.java
```
