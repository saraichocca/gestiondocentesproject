# 📋 Guía Completa de Pruebas - API Gestión de Docentes

## Acceso a la Documentación

### Swagger UI (Recomendado)
- **URL**: `http://localhost:8080/swagger-ui.html`
- **Descripción**: Interfaz interactiva donde puedes probar todos los endpoints directamente
- **Características**: Visualización de esquemas, ejemplos de request/response, códigos HTTP

### OpenAPI JSON
- **URL**: `http://localhost:8080/v3/api-docs`
- **Descripción**: Especificación completa en formato JSON OpenAPI 3.0

---

## ✅ Validaciones Implementadas (6 PUNTOS)

### 1. **Email con Formato Correo (2 PUNTOS)**
**Regla**: El `emailDocente` debe tener formato válido (contener @ y dominio)

**Ejemplos válidos:**
\`\`\`json
{
  "emailDocente": "juan.perez@ejemplo.com"
}
\`\`\`

**Ejemplos inválidos:**
\`\`\`json
{
  "emailDocente": "juan.perez"  // ❌ Falta @ y dominio
}
\`\`\`

**Mensaje de error:**
\`\`\`
❌ El formato del email no es válido. Debe contener '@' y un dominio válido (ej: docente@ejemplo.com)
\`\`\`

---

### 2. **Tiempo de Servicio No Negativo (2 PUNTOS)**
**Regla**: El `tiempoServicio` debe ser >= 0 (no puede ser negativo)

**Ejemplos válidos:**
\`\`\`json
{
  "tiempoServicio": 0,
  "tiempoServicio": 5,
  "tiempoServicio": 15
}
\`\`\`

**Ejemplos inválidos:**
\`\`\`json
{
  "tiempoServicio": -1  // ❌ Negativo
}
\`\`\`

**Mensaje de error:**
\`\`\`
❌ El tiempo de servicio no puede ser negativo. Debe ser un valor mayor o igual a 0 años.
\`\`\`

---

### 3. **Fecha de Nacimiento Anterior a Hoy (2 PUNTOS)**
**Regla**: La `fecNacimiento` debe ser anterior a la fecha actual del sistema

**Ejemplos válidos:**
\`\`\`json
{
  "fecNacimiento": "1985-06-15",  // ✅ Anterior a hoy
  "fecNacimiento": "1990-03-20"   // ✅ Anterior a hoy
}
\`\`\`

**Ejemplos inválidos:**
\`\`\`json
{
  "fecNacimiento": "2026-01-01"   // ❌ Futura
}
\`\`\`

**Mensaje de error:**
\`\`\`
❌ La fecha de nacimiento debe ser ANTERIOR a la fecha actual. Hoy es: 2025-11-27. Ingrese una fecha anterior a este día.
\`\`\`

---

## 🚀 Endpoints Disponibles

### 1. **Crear Docente (POST)**
**Endpoint**: `POST /api/docentes`

**Request válido:**
\`\`\`json
{
  "nomDocente": "Juan Carlos Pérez García",
  "dirDocente": "Calle 123 #45-67",
  "ciuDocente": "Bogotá",
  "emailDocente": "juan.perez@ejemplo.com",
  "fecNacimiento": "1985-06-15",
  "tiempoServicio": 10
}
\`\`\`

**Response exitoso (201 Created):**
\`\`\`json
{
  "idDocente": 1,
  "nomDocente": "Juan Carlos Pérez García",
  "dirDocente": "Calle 123 #45-67",
  "ciuDocente": "Bogotá",
  "emailDocente": "juan.perez@ejemplo.com",
  "fecNacimiento": "1985-06-15",
  "tiempoServicio": 10,
  "edad": 39
}
\`\`\`

**Response con error (400 Bad Request):**
\`\`\`json
{
  "status": 400,
  "message": "❌ Error de validación. Revise los campos con errores marcados a continuación.",
  "timestamp": "2025-11-27T14:30:45.123456",
  "errors": {
    "emailDocente": "❌ El formato del email no es válido. Debe contener '@' y un dominio válido (ej: docente@ejemplo.com)",
    "tiempoServicio": "❌ El tiempo de servicio no puede ser negativo. Debe ser un valor mayor o igual a 0 años.",
    "fecNacimiento": "❌ La fecha de nacimiento debe ser ANTERIOR a la fecha actual. Hoy es: 2025-11-27. Ingrese una fecha anterior a este día."
  }
}
\`\`\`

---

### 2. **Obtener Docente por ID (GET)**
**Endpoint**: `GET /api/docentes/{id}`

**Example**: `GET /api/docentes/1`

**Response (200 OK):**
\`\`\`json
{
  "idDocente": 1,
  "nomDocente": "Juan Carlos Pérez García",
  "dirDocente": "Calle 123 #45-67",
  "ciuDocente": "Bogotá",
  "emailDocente": "juan.perez@ejemplo.com",
  "fecNacimiento": "1985-06-15",
  "tiempoServicio": 10,
  "edad": 39
}
\`\`\`

**Response si no existe (404 Not Found):**
\`\`\`json
{
  "status": 404,
  "message": "Docente no encontrado con id: 999",
  "timestamp": "2025-11-27T14:30:45.123456"
}
\`\`\`

---

### 3. **Listar Docentes (Paginado - GET)**
**Endpoint**: `GET /api/docentes?page=0&size=10`

**Parámetros:**
- `page`: Número de página (comienza en 0)
- `size`: Cantidad de registros por página

**Response (200 OK):**
\`\`\`json
{
  "content": [
    {
      "idDocente": 1,
      "nomDocente": "Juan Carlos Pérez García",
      "dirDocente": "Calle 123 #45-67",
      "ciuDocente": "Bogotá",
      "emailDocente": "juan.perez@ejemplo.com",
      "fecNacimiento": "1985-06-15",
      "tiempoServicio": 10,
      "edad": 39
    }
  ],
  "totalElements": 50,
  "totalPages": 5,
  "currentPage": 0
}
\`\`\`

---

### 4. **Actualizar Docente (PUT)**
**Endpoint**: `PUT /api/docentes/{id}`

**Usa las mismas validaciones que POST**

**Response (200 OK):** Docente actualizado

---

### 5. **Eliminar Docente (DELETE)**
**Endpoint**: `DELETE /api/docentes/{id}`

**Response (204 No Content):** Eliminado exitosamente

---

### 6. **Buscar por Ciudad (GET)**
**Endpoint**: `GET /api/docentes/ciudad/{ciudad}`

**Example**: `GET /api/docentes/ciudad/Bogotá`

**Response (200 OK):** Lista de docentes en Bogotá

---

### 7. **Buscar por Experiencia (GET)**
**Endpoint**: `GET /api/docentes/experiencia/{years}`

**Example**: `GET /api/docentes/experiencia/10`

**Response (200 OK):** Docentes con 10 o más años de experiencia

---

### 8. **Edad Promedio (GET)**
**Endpoint**: `GET /api/docentes/edad-promedio`

**Response (200 OK):**
\`\`\`json
38.5
\`\`\`

---

## 📝 Resumen de Puntuación

| Requisito | Puntos | Estado |
|-----------|--------|--------|
| Email formato correo | 2 | ✅ |
| Tiempo de servicio no negativo | 2 | ✅ |
| Fecha de nacimiento anterior a hoy | 2 | ✅ |
| Documentación Swagger | 2 | ✅ |
| **TOTAL** | **8** | ✅ |

---

## 🔧 Cómo Probar en Swagger UI

1. Accede a `http://localhost:8080/swagger-ui.html`
2. Selecciona un endpoint (ej: POST /api/docentes)
3. Click en "Try it out"
4. Edita el JSON con los datos de prueba
5. Click en "Execute"
6. Observa la respuesta y códigos HTTP

---
\`\`\`

```properties file="src/main/resources/application.properties"
spring.application.name=Gestiondocentes

spring.datasource.url=jdbc:mysql://localhost:3306/docentes
spring.datasource.username=root
spring.datasource.password=12345678

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false

# <CHANGE> Configuración optimizada de Swagger/OpenAPI
springdoc.api-docs.path=/v3/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.swagger-ui.enabled=true
springdoc.swagger-ui.show-actuator=false
springdoc.swagger-ui.operations-sorter=method
springdoc.swagger-ui.tags-sorter=alpha
springdoc.swagger-ui.use-root-path=false
springdoc.swagger-ui.disable-swagger-default-url=false
springdoc.api-docs.enabled=true
springdoc.swagger-ui.doc-expansion=list
springdoc.swagger-ui.filter=true
springdoc.swagger-ui.display-query-params-enabled=true
springdoc.cache.disabled=true
springdoc.show-actuator=false

# Configuración de grupos de endpoints
springdoc.group-configs[0].group=docentes
springdoc.group-configs[0].paths-to-match=/api/**
springdoc.group-configs[0].display-name=Gestión de Docentes

# JPA Configuration
spring.jpa.open-in-view=false
spring.jpa.properties.hibernate.format_sql=true
