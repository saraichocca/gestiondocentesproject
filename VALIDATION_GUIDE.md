# Guía de Validaciones - API Gestión Docentes

## Validaciones Implementadas (6 PUNTOS)

### 1. EMAIL DOCENTE (2 PUNTOS)
- **Validación**: El email debe tener formato válido
- **Regla**: Debe contener `@` y un dominio válido
- **Mensaje de Error**: 
  ```
  ❌ VALIDACIÓN FALLIDA - EMAIL: El formato del email no es válido. 
  Debe contener '@' y un dominio válido. Ejemplo correcto: docente@ejemplo.com
  ```

**Ejemplos en Postman:**

❌ **Email Inválido - SIN @**
```bash
POST http://localhost:8080/api/docentes
Content-Type: application/json

{
  "nomDocente": "Juan Pérez",
  "emailDocente": "juanperez.com",
  "fecNacimiento": "1985-06-15",
  "tiempoServicio": 5
}
```
**Respuesta esperada (400 Bad Request):**
```json
{
  "status": 400,
  "message": "❌ Error de validación. Revise los campos con errores marcados a continuación.",
  "timestamp": "2025-12-01T14:30:45.123456",
  "errors": {
    "emailDocente": "❌ VALIDACIÓN FALLIDA - EMAIL: El formato del email no es válido. Debe contener '@' y un dominio válido. Ejemplo correcto: docente@ejemplo.com"
  }
}
```

❌ **Email Inválido - VACÍO**
```bash
POST http://localhost:8080/api/docentes
Content-Type: application/json

{
  "nomDocente": "Juan Pérez",
  "emailDocente": "",
  "fecNacimiento": "1985-06-15",
  "tiempoServicio": 5
}
```
**Respuesta esperada (400 Bad Request):**
```json
{
  "status": 400,
  "message": "❌ Error de validación. Revise los campos con errores marcados a continuación.",
  "timestamp": "2025-12-01T14:30:45.123456",
  "errors": {
    "emailDocente": "❌ VALIDACIÓN FALLIDA - EMAIL: El formato del email no es válido. Debe contener '@' y un dominio válido. Ejemplo correcto: docente@ejemplo.com"
  }
}
```

✅ **Email Válido**
```bash
POST http://localhost:8080/api/docentes
Content-Type: application/json

{
  "nomDocente": "Juan Pérez",
  "emailDocente": "juan.perez@ejemplo.com",
  "fecNacimiento": "1985-06-15",
  "tiempoServicio": 5
}
```

---

### 2. TIEMPO DE SERVICIO (2 PUNTOS)
- **Validación**: No puede ser negativo
- **Regla**: Debe ser >= 0
- **Mensaje de Error**: 
  ```
  ❌ VALIDACIÓN FALLIDA - TIEMPO DE SERVICIO: El tiempo de servicio no puede ser negativo. 
  Debe ser un valor mayor o igual a 0 años. Ingresó un valor menor a 0.
  ```

**Ejemplos en Postman:**

❌ **Tiempo de Servicio Negativo**
```bash
POST http://localhost:8080/api/docentes
Content-Type: application/json

{
  "nomDocente": "Juan Pérez",
  "emailDocente": "juan.perez@ejemplo.com",
  "fecNacimiento": "1985-06-15",
  "tiempoServicio": -5
}
```
**Respuesta esperada (400 Bad Request):**
```json
{
  "status": 400,
  "message": "❌ Error de validación. Revise los campos con errores marcados a continuación.",
  "timestamp": "2025-12-01T14:30:45.123456",
  "errors": {
    "tiempoServicio": "❌ VALIDACIÓN FALLIDA - TIEMPO DE SERVICIO: El tiempo de servicio no puede ser negativo. Debe ser un valor mayor o igual a 0 años. Ingresó un valor menor a 0."
  }
}
```

✅ **Tiempo de Servicio Válido (0 años)**
```bash
POST http://localhost:8080/api/docentes
Content-Type: application/json

{
  "nomDocente": "Juan Pérez",
  "emailDocente": "juan.perez@ejemplo.com",
  "fecNacimiento": "1985-06-15",
  "tiempoServicio": 0
}
```

✅ **Tiempo de Servicio Válido (10 años)**
```bash
POST http://localhost:8080/api/docentes
Content-Type: application/json

{
  "nomDocente": "Juan Pérez",
  "emailDocente": "juan.perez@ejemplo.com",
  "fecNacimiento": "1985-06-15",
  "tiempoServicio": 10
}
```

---

### 3. FECHA DE NACIMIENTO (2 PUNTOS)
- **Validación**: Debe ser anterior a la fecha actual del sistema
- **Regla**: fecha_nacimiento < fecha_hoy
- **Mensaje de Error**: 
  ```
  ❌ VALIDACIÓN FALLIDA - FECHA DE NACIMIENTO: La fecha de nacimiento debe ser ANTERIOR 
  a la fecha actual del sistema. Hoy es: [FECHA_ACTUAL]. 
  Por favor, ingrese una fecha anterior a este día.
  ```

**Ejemplos en Postman:**

❌ **Fecha de Nacimiento Futura (mañana)**
```bash
POST http://localhost:8080/api/docentes
Content-Type: application/json

{
  "nomDocente": "Juan Pérez",
  "emailDocente": "juan.perez@ejemplo.com",
  "fecNacimiento": "2025-12-02",
  "tiempoServicio": 5
}
```
**Respuesta esperada (400 Bad Request):**
```json
{
  "status": 400,
  "message": "❌ Error de validación. Revise los campos con errores marcados a continuación.",
  "timestamp": "2025-12-01T14:30:45.123456",
  "errors": {
    "fecNacimiento": "❌ VALIDACIÓN FALLIDA - FECHA DE NACIMIENTO: La fecha de nacimiento debe ser ANTERIOR a la fecha actual del sistema. Hoy es: 2025-12-01. Por favor, ingrese una fecha anterior a este día."
  }
}
```

❌ **Fecha de Nacimiento Hoy (no es anterior)**
```bash
POST http://localhost:8080/api/docentes
Content-Type: application/json

{
  "nomDocente": "Juan Pérez",
  "emailDocente": "juan.perez@ejemplo.com",
  "fecNacimiento": "2025-12-01",
  "tiempoServicio": 5
}
```
**Respuesta esperada (400 Bad Request):**
```json
{
  "status": 400,
  "message": "❌ Error de validación. Revise los campos con errores marcados a continuación.",
  "timestamp": "2025-12-01T14:30:45.123456",
  "errors": {
    "fecNacimiento": "❌ VALIDACIÓN FALLIDA - FECHA DE NACIMIENTO: La fecha de nacimiento debe ser ANTERIOR a la fecha actual del sistema. Hoy es: 2025-12-01. Por favor, ingrese una fecha anterior a este día."
  }
}
```

✅ **Fecha de Nacimiento Válida (pasada)**
```bash
POST http://localhost:8080/api/docentes
Content-Type: application/json

{
  "nomDocente": "Juan Pérez",
  "emailDocente": "juan.perez@ejemplo.com",
  "fecNacimiento": "1985-06-15",
  "tiempoServicio": 5
}
```

---

## Casos de Prueba en Postman

### ✅ Crear Docente Válido (ÉXITO)
```
Método: POST
URL: http://localhost:8080/api/docentes
Headers: Content-Type: application/json

Body:
{
  "nomDocente": "Juan Carlos Pérez García",
  "dirDocente": "Calle 123 #45-67",
  "ciuDocente": "Bogotá",
  "emailDocente": "juan.perez@ejemplo.com",
  "fecNacimiento": "1985-06-15",
  "tiempoServicio": 10
}
```
**Respuesta esperada (201 Created):**
```json
{
  "idDocente": 1,
  "nomDocente": "Juan Carlos Pérez García",
  "dirDocente": "Calle 123 #45-67",
  "ciuDocente": "Bogotá",
  "emailDocente": "juan.perez@ejemplo.com",
  "fecNacimiento": "1985-06-15",
  "tiempoServicio": 10,
  "edad": 40
}
```

---

### ❌ Múltiples Validaciones Fallidas
```
Método: POST
URL: http://localhost:8080/api/docentes
Headers: Content-Type: application/json

Body:
{
  "nomDocente": "Juan Pérez",
  "emailDocente": "juanperez.com",
  "fecNacimiento": "2025-12-02",
  "tiempoServicio": -5
}
```
**Respuesta esperada (400 Bad Request):**
```json
{
  "status": 400,
  "message": "❌ Error de validación. Revise los campos con errores marcados a continuación.",
  "timestamp": "2025-12-01T14:30:45.123456",
  "errors": {
    "emailDocente": "❌ VALIDACIÓN FALLIDA - EMAIL: El formato del email no es válido. Debe contener '@' y un dominio válido. Ejemplo correcto: docente@ejemplo.com",
    "fecNacimiento": "❌ VALIDACIÓN FALLIDA - FECHA DE NACIMIENTO: La fecha de nacimiento debe ser ANTERIOR a la fecha actual del sistema. Hoy es: 2025-12-01. Por favor, ingrese una fecha anterior a este día.",
    "tiempoServicio": "❌ VALIDACIÓN FALLIDA - TIEMPO DE SERVICIO: El tiempo de servicio no puede ser negativo. Debe ser un valor mayor o igual a 0 años. Ingresó un valor menor a 0."
  }
}
```

---

## Endpoint: Buscar Docentes por Tiempo de Servicio Exacto

### URL
```
GET /api/docentes/experiencia/exacto/{years}
```

### Ejemplos

✅ **Buscar docentes con exactamente 5 años de servicio**
```
Método: GET
URL: http://localhost:8080/api/docentes/experiencia/exacto/5
Headers: Accept: application/json
```
**Respuesta (200 OK):**
```json
[
  {
    "idDocente": 3,
    "nomDocente": "Ana Torres",
    "dirDocente": "Calle 10",
    "ciuDocente": "Bogotá",
    "emailDocente": "ana@ejemplo.com",
    "fecNacimiento": "1988-02-12",
    "tiempoServicio": 5,
    "edad": 37
  }
]
```

✅ **Buscar docentes con exactamente 0 años de servicio (recién contratados)**
```
Método: GET
URL: http://localhost:8080/api/docentes/experiencia/exacto/0
Headers: Accept: application/json
```

---

## Endpoint: Buscar Docentes por Rango de Tiempo de Servicio (0-X años)

### URL
```
GET /api/docentes/experiencia/rango?maxYears={X}
```

### Ejemplos

✅ **Buscar docentes con hasta 5 años de servicio (0-5)**
```
Método: GET
URL: http://localhost:8080/api/docentes/experiencia/rango?maxYears=5
Headers: Accept: application/json
```
**Respuesta (200 OK):**
```json
[
  {
    "idDocente": 2,
    "nomDocente": "María López García",
    "dirDocente": "Carrera 456",
    "ciuDocente": "Medellín",
    "emailDocente": "maria@ejemplo.com",
    "fecNacimiento": "1990-03-20",
    "tiempoServicio": 3,
    "edad": 35
  },
  {
    "idDocente": 7,
    "nomDocente": "Carlos Ramírez",
    "dirDocente": "Calle 99",
    "ciuDocente": "Cali",
    "emailDocente": "carlos@ejemplo.com",
    "fecNacimiento": "1994-10-10",
    "tiempoServicio": 0,
    "edad": 30
  }
]
```

---

## Flujo de Compilación y Ejecución

### Compilar Proyecto
```powershell
cd c:\Users\Loq\Desktop\gestiondocentesversiondos\gestiondocentesproject
mvn clean install
```

### Ejecutar Aplicación
```powershell
cd c:\Users\Loq\Desktop\gestiondocentesversiondos\gestiondocentesproject
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

Acceso a Swagger/OpenAPI: `http://localhost:8080/swagger-ui.html`

---

## Resumen de Validaciones

| Campo | Validación | Tipo | Puntos |
|-------|-----------|------|--------|
| emailDocente | Formato correo válido (@) | ConstraintViolation | 2 |
| tiempoServicio | No negativo (>= 0) | ConstraintViolation | 2 |
| fecNacimiento | Anterior a la fecha actual | Custom Validator | 2 |
| **TOTAL** | | | **6** |

Todas las validaciones devuelven mensajes claros y específicos indicando exactamente qué validación falló y por qué.
