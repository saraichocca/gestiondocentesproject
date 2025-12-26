# Guía de Pruebas - Sistema de Gestión de Docentes

## Endpoints Implementados (16 PUNTOS TOTALES)

### 1. CRUD Básico
- GET `/api/docentes` - Listar docentes (paginado) - 8 PUNTOS
- GET `/api/docentes/all` - Obtener todos sin paginación
- GET `/api/docentes/{id}` - Obtener docente por ID
- POST `/api/docentes` - Crear docente
- PUT `/api/docentes/{id}` - Actualizar docente
- DELETE `/api/docentes/{id}` - Eliminar docente

### 2. Búsquedas Avanzadas
- GET `/api/docentes/ciudad/{ciudad}` - Buscar por ciudad - 2 PUNTOS
- GET `/api/docentes/experiencia/{años}` - Buscar por experiencia - 2 PUNTOS

### 3. Estadísticas
- GET `/api/docentes/edad-promedio` - Calcular edad promedio - 2 PUNTOS

### 4. Validaciones (6 PUNTOS)
- Email válido - 2 PUNTOS
- Tiempo de servicio no negativo - 2 PUNTOS
- Fecha de nacimiento anterior a hoy - 2 PUNTOS

### 5. Documentación Swagger - 2 PUNTOS

---

## Pruebas en Postman/cURL

### 1. CREAR DOCENTE (POST - Validar fecha anterior)

**URL:** `http://localhost:8080/api/docentes`

**Método:** POST

**Headers:**
\`\`\`
Content-Type: application/json
\`\`\`

**Body (Válido):**
\`\`\`json
{
  "nomDocente": "Juan Carlos Pérez",
  "dirDocente": "Calle 123",
  "ciuDocente": "Bogotá",
  "emailDocente": "juan@ejemplo.com",
  "fecNacimiento": "1985-06-15",
  "tiempoServicio": 10
}
\`\`\`

**Respuesta esperada:** HTTP 201 Created

\`\`\`json
{
  "idDocente": 1,
  "nomDocente": "Juan Carlos Pérez",
  "dirDocente": "Calle 123",
  "ciuDocente": "Bogotá",
  "emailDocente": "juan@ejemplo.com",
  "fecNacimiento": "1985-06-15",
  "tiempoServicio": 10,
  "edad": 39
}
\`\`\`

**Body (Inválido - Fecha futura):**
\`\`\`json
{
  "nomDocente": "María López",
  "emailDocente": "maria@ejemplo.com",
  "fecNacimiento": "2030-01-01",
  "tiempoServicio": 5
}
\`\`\`

**Respuesta esperada:** HTTP 400 Bad Request

\`\`\`json
{
  "status": 400,
  "message": "Error de validación",
  "timestamp": "2025-11-26T14:30:00",
  "errors": {
    "fecNacimiento": "La fecha de nacimiento debe ser anterior a la fecha actual"
  }
}
\`\`\`

**Body (Inválido - Email):**
\`\`\`json
{
  "nomDocente": "Carlos Gómez",
  "emailDocente": "email-invalido",
  "fecNacimiento": "1990-03-20",
  "tiempoServicio": 3
}
\`\`\`

**Respuesta esperada:** HTTP 400 Bad Request

---

### 2. OBTENER TODOS LOS DOCENTES (GET - Paginado)

**URL:** `http://localhost:8080/api/docentes?page=0&size=10`

**Método:** GET

**Respuesta esperada:** HTTP 200 OK

\`\`\`json
{
  "content": [
    {
      "idDocente": 1,
      "nomDocente": "Juan Carlos Pérez",
      "dirDocente": "Calle 123",
      "ciuDocente": "Bogotá",
      "emailDocente": "juan@ejemplo.com",
      "fecNacimiento": "1985-06-15",
      "tiempoServicio": 10,
      "edad": 39
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 10,
    "sort": {
      "empty": false,
      "unsorted": false,
      "sorted": true
    },
    "offset": 0,
    "paged": true,
    "unpaged": false
  },
  "totalElements": 1,
  "totalPages": 1,
  "last": true,
  "size": 10,
  "number": 0,
  "numberOfElements": 1,
  "first": true,
  "empty": false
}
\`\`\`

---

### 3. BUSCAR POR CIUDAD

**URL:** `http://localhost:8080/api/docentes/ciudad/Bogotá`

**Método:** GET

**Respuesta esperada:** HTTP 200 OK

\`\`\`json
[
  {
    "idDocente": 1,
    "nomDocente": "Juan Carlos Pérez",
    "dirDocente": "Calle 123",
    "ciuDocente": "Bogotá",
    "emailDocente": "juan@ejemplo.com",
    "fecNacimiento": "1985-06-15",
    "tiempoServicio": 10,
    "edad": 39
  },
  {
    "idDocente": 2,
    "nomDocente": "Ana Martínez",
    "dirDocente": "Carrera 456",
    "ciuDocente": "Bogotá",
    "emailDocente": "ana@ejemplo.com",
    "fecNacimiento": "1988-09-22",
    "tiempoServicio": 12,
    "edad": 36
  }
]
\`\`\`

---

### 4. BUSCAR POR EXPERIENCIA

**URL:** `http://localhost:8080/api/docentes/experiencia/10`

**Método:** GET

**Respuesta esperada:** HTTP 200 OK

\`\`\`json
[
  {
    "idDocente": 1,
    "nomDocente": "Juan Carlos Pérez",
    "dirDocente": "Calle 123",
    "ciuDocente": "Bogotá",
    "emailDocente": "juan@ejemplo.com",
    "fecNacimiento": "1985-06-15",
    "tiempoServicio": 10,
    "edad": 39
  },
  {
    "idDocente": 2,
    "nomDocente": "Ana Martínez",
    "dirDocente": "Carrera 456",
    "ciuDocente": "Bogotá",
    "emailDocente": "ana@ejemplo.com",
    "fecNacimiento": "1988-09-22",
    "tiempoServicio": 12,
    "edad": 36
  }
]
\`\`\`

---

### 5. EDAD PROMEDIO

**URL:** `http://localhost:8080/api/docentes/edad-promedio`

**Método:** GET

**Respuesta esperada:** HTTP 200 OK

\`\`\`
37.5
\`\`\`

---

### 6. OBTENER DOCENTE POR ID

**URL:** `http://localhost:8080/api/docentes/1`

**Método:** GET

**Respuesta esperada:** HTTP 200 OK

\`\`\`json
{
  "idDocente": 1,
  "nomDocente": "Juan Carlos Pérez",
  "dirDocente": "Calle 123",
  "ciuDocente": "Bogotá",
  "emailDocente": "juan@ejemplo.com",
  "fecNacimiento": "1985-06-15",
  "tiempoServicio": 10,
  "edad": 39
}
\`\`\`

**ID no encontrado (404):**

**Respuesta esperada:** HTTP 404 Not Found

\`\`\`json
{
  "status": 404,
  "message": "Docente no encontrado con id: 999",
  "timestamp": "2025-11-26T14:30:00"
}
\`\`\`

---

### 7. ACTUALIZAR DOCENTE

**URL:** `http://localhost:8080/api/docentes/1`

**Método:** PUT

**Headers:**
\`\`\`
Content-Type: application/json
\`\`\`

**Body:**
\`\`\`json
{
  "nomDocente": "Juan Carlos Pérez García",
  "dirDocente": "Calle 456",
  "ciuDocente": "Medellín",
  "emailDocente": "juan.nuevo@ejemplo.com",
  "fecNacimiento": "1985-06-15",
  "tiempoServicio": 12
}
\`\`\`

**Respuesta esperada:** HTTP 200 OK

\`\`\`json
{
  "idDocente": 1,
  "nomDocente": "Juan Carlos Pérez García",
  "dirDocente": "Calle 456",
  "ciuDocente": "Medellín",
  "emailDocente": "juan.nuevo@ejemplo.com",
  "fecNacimiento": "1985-06-15",
  "tiempoServicio": 12,
  "edad": 39
}
\`\`\`

---

### 8. ELIMINAR DOCENTE

**URL:** `http://localhost:8080/api/docentes/1`

**Método:** DELETE

**Respuesta esperada:** HTTP 204 No Content

---

## Acceso a la Documentación Swagger

**URL:** `http://localhost:8080/swagger-ui.html`

**Características:**
- Interfaz interactiva para probar todos los endpoints
- Documentación automática de todos los parámetros
- Esquemas JSON con ejemplos
- Descripciones detalladas de cada operación
- Códigos de error y respuestas esperadas

---

## Validaciones Implementadas

### 1. Email (2 PUNTOS)
- Debe tener formato válido: usuario@dominio.com
- No acepta: "email-invalido", "usuario@", "@dominio"

### 2. Tiempo de Servicio (2 PUNTOS)
- No puede ser negativo
- Acepta: 0, 1, 5, 10, 100
- Rechaza: -1, -5, -100

### 3. Fecha de Nacimiento (2 PUNTOS)
- Debe ser ANTERIOR a la fecha actual del sistema
- Compara con LocalDate.now()
- Acepta: fechas pasadas
- Rechaza: fechas futuras o fecha actual

---

## Paginación (8 PUNTOS)

**Parámetros:**
- `page`: Número de página (comienza en 0)
- `size`: Cantidad de registros por página

**Ejemplos:**
- `/api/docentes?page=0&size=10` - Primera página con 10 registros
- `/api/docentes?page=1&size=5` - Segunda página con 5 registros
- `/api/docentes?page=0&size=100` - Primera página con 100 registros

**Respuesta incluye:**
- `content`: Lista de docentes
- `totalElements`: Total de registros en BD
- `totalPages`: Número total de páginas
- `currentPage`: Página actual
- `pageSize`: Registros por página

---

## Resumen de Puntos

| Funcionalidad | Puntos |
|---|---|
| Paginación | 8 |
| Búsqueda por ciudad | 2 |
| Búsqueda por experiencia | 2 |
| Edad promedio | 2 |
| Email válido | 2 |
| Tiempo servicio no negativo | 2 |
| Fecha anterior a hoy | 2 |
| Documentación Swagger | 2 |
| **TOTAL** | **16 PUNTOS** |

---

## Notas Importantes

1. **Base de datos:** La aplicación usa JPA/Hibernate con base de datos H2 en memoria (desarrollo)
2. **Validación en múltiples capas:** Anotaciones + lógica de servicio
3. **Mensajes de error descriptivos:** Cada error indica qué validación falló y por qué
4. **Edad calculada automáticamente:** Se calcula en base a la fecha de nacimiento y la fecha actual del sistema
5. **API RESTful:** Sigue estándares REST con códigos HTTP apropiados
