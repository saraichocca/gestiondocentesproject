package com.gestiondocentes.controller;

import com.gestiondocentes.exception.DocenteNotFoundException;
import com.gestiondocentes.model.Docente;
import com.gestiondocentes.service.DocenteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.validation.ConstraintViolationException;

@RestController
@RequestMapping("/api/docentes")
@Tag(name = "Gestión de Docentes", description = "API REST para gestión de docentes: CRUD, búsquedas, paginación y estadísticas.")
public class DocenteController {

    @Autowired
    private DocenteService service;

    @GetMapping
    @Operation(summary = "2. Listar docentes (paginado)", 
            description = """
                    ## 📋 **Listar Docentes con Paginación**
                    
                    Obtiene una lista paginada de todos los docentes registrados en el sistema.
                    
                    ### **URL:**
                    ```
                    GET http://localhost:8080/api/docentes?page=0&size=10
                    ```
                    
                    ### **Parámetros de Consulta:**
                    - `page=0` → Primera página (comienza en 0)
                    - `size=10` → 10 docentes por página (máximo recomendado: 100)
                    
                    ### **Ejemplo Alternativo:**
                    ```
                    GET http://localhost:8080/api/docentes?page=1&size=5
                    ```
                    
                    **Ordenamiento:** Los resultados se ordenan por ID de docente en orden ascendente.
                    """)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "✅ Lista de docentes obtenida exitosamente", 
                    content = @Content(mediaType = "application/json", schema = @Schema(example = """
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
                                },
                                {
                                  "idDocente": 2,
                                  "nomDocente": "María López García",
                                  "dirDocente": "Carrera 456",
                                  "ciuDocente": "Medellín",
                                  "emailDocente": "maria@ejemplo.com",
                                  "fecNacimiento": "1990-03-20",
                                  "tiempoServicio": 8,
                                  "edad": 34
                                }
                              ],
                              "totalElements": 50,
                              "totalPages": 5,
                              "currentPage": 0,
                              "pageSize": 10
                            }
                            """))),
            @ApiResponse(responseCode = "400", description = "❌ Parámetros de paginación inválidos")
    })
    public ResponseEntity<Page<Docente>> listAllPaged(
            @Parameter(description = "Número de página (comienza en 0)", example = "0")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Cantidad de registros por página", example = "10")
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("idDocente").ascending());
        Page<Docente> p = service.findAll(pageable);
        return ResponseEntity.ok(p);
    }

    @GetMapping("/all")
    @Operation(summary = "1. Listar todos los docentes", 
            description = """
                    ## 📋 **Listar Todos los Docentes (Sin Paginación)**
                    
                    Retorna la lista completa de todos los docentes registrados en el sistema.
                    
                    ### **URL:**
                    ```
                    GET http://localhost:8080/api/docentes/all
                    ```
                    
                    **⚠️ Nota:** Use con cuidado si hay muchos registros. Para grandes volúmenes, use paginación.
                    """)
    @ApiResponse(responseCode = "200", description = "✅ Lista completa de docentes obtenida exitosamente",
            content = @Content(mediaType = "application/json", schema = @Schema(example = """
                    [
                      {
                        "idDocente": 1,
                        "nomDocente": "Juan Pérez",
                        "dirDocente": "Av. Los Incas 123",
                        "ciuDocente": "Cusco",
                        "emailDocente": "juan.perez@example.com",
                        "fecNacimiento": "1985-06-15",
                        "tiempoServicio": 12,
                        "edad": 39
                      },
                      {
                        "idDocente": 2,
                        "nomDocente": "María Fernández",
                        "dirDocente": "Avenida Los Álamos 123",
                        "ciuDocente": "Lima",
                        "emailDocente": "maria.fernandez@example.com",
                        "fecNacimiento": "1985-03-22",
                        "tiempoServicio": 5,
                        "edad": 40
                      }
                    ]
                    """)))
    public ResponseEntity<List<Docente>> listAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "3. Obtener docente por ID", 
            description = """
                    ## 🔍 **Obtener Docente por ID**
                    
                    Retorna la información detallada de un docente específico por su ID único.
                    
                    ### **URL:**
                    ```
                    GET http://localhost:8080/api/docentes/1
                    ```
                    
                    Cambia el **1** por el ID que deseas consultar.
                    """)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "✅ Docente encontrado", 
                    content = @Content(schema = @Schema(example = """
                            {
                              "idDocente": 1,
                              "nomDocente": "Juan Pérez",
                              "dirDocente": "Av. Los Incas 123",
                              "ciuDocente": "Cusco",
                              "emailDocente": "juan.perez@example.com",
                              "fecNacimiento": "1985-06-15",
                              "tiempoServicio": 12,
                              "edad": 39
                            }
                            """))),
            @ApiResponse(responseCode = "404", description = "❌ Docente no encontrado - ID inválido",
                    content = @Content(schema = @Schema(example = """
                            {
                              "status": 404,
                              "message": "Docente no encontrado con id: 9999",
                              "timestamp": "2025-12-01T14:30:00"
                            }
                            """)))
    })
    public ResponseEntity<Docente> getById(
            @Parameter(description = "ID único del docente", example = "1", required = true)
            @PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new DocenteNotFoundException("Docente no encontrado con id: " + id));
    }

    @PostMapping
    @Operation(summary = "4. Crear nuevo docente", 
            description = """
                    ## 📝 **Crear Nuevo Docente**
                    
                    Crea un nuevo registro de docente con validación completa de datos.
                    
                    ### **URL:**
                    ```
                    POST http://localhost:8080/api/docentes
                    Content-Type: application/json
                    ```
                    
                    ### **BODY (raw JSON):**
                    ```json
                    {
                      "nomDocente": "Juan Pérez",
                      "dirDocente": "Av. Los Incas 123",
                      "ciuDocente": "Cusco",
                      "emailDocente": "juan.perez@example.com",
                      "fecNacimiento": "1985-06-15",
                      "tiempoServicio": 12
                    }
                    ```
                    
                    ### **Validaciones Requeridas:**
                    - 📧 **emailDocente**: Debe tener formato de correo válido (ej: usuario@dominio.com)
                    - 🕐 **fecNacimiento**: Debe ser anterior a la fecha actual del sistema
                    - 📈 **tiempoServicio**: No puede ser negativo (0 o mayor)
                    - 📛 **nomDocente**: Campo obligatorio, no puede estar vacío
                    """)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "✅ Docente creado exitosamente", 
                    content = @Content(schema = @Schema(example = """
                            {
                              "idDocente": 5,
                              "nomDocente": "Juan Pérez",
                              "dirDocente": "Av. Los Incas 123",
                              "ciuDocente": "Cusco",
                              "emailDocente": "juan.perez@example.com",
                              "fecNacimiento": "1985-06-15",
                              "tiempoServicio": 12,
                              "edad": 39
                            }
                            """))),
            @ApiResponse(responseCode = "400", description = """
                    ❌ Datos inválidos - Errores de validación:
                    
                    **Posibles Errores:**
                    - Email inválido: Debe contener @ y un dominio válido
                    - Tiempo de servicio negativo: Debe ser mayor o igual a 0
                    - Fecha futura: La fecha de nacimiento debe ser anterior a hoy
                    - Campo obligatorio: nomDocente y emailDocente son requeridos
                    """, 
                    content = @Content(schema = @Schema(example = """
                            {
                              "status": 400,
                              "message": "Error de validación en los datos enviados",
                              "timestamp": "2025-12-01T14:30:00",
                              "errors": {
                                "emailDocente": "Email inválido",
                                "tiempoServicio": "El tiempo de servicio no puede ser negativo",
                                "fecNacimiento": "La fecNacimiento debe ser anterior a la fecha actual del sistema"
                              }
                            }
                            """)))
    })
    public ResponseEntity<Docente> create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto JSON del docente a crear. No incluir 'idDocente' — se genera automáticamente.",
                    required = true,
                    content = @Content(mediaType = "application/json", schema = @Schema(example = """
                            {
                              "nomDocente": "Juan Pérez",
                              "dirDocente": "Av. Los Incas 123",
                              "ciuDocente": "Cusco",
                              "emailDocente": "juan.perez@example.com",
                              "fecNacimiento": "1985-06-15",
                              "tiempoServicio": 12
                            }
                            """))
            )
            @Valid @RequestBody Docente docente, BindingResult br) {
        if (br.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            br.getFieldErrors().forEach(error -> 
                errors.put(error.getField(), error.getDefaultMessage())
            );
            throw new ConstraintViolationException("Errores de validación", 
                    new java.util.HashSet<>());
        }
        
        Docente saved = service.save(docente);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    @Operation(summary = "5. Actualizar docente", 
            description = """
                    ## 🔄 **Actualizar Docente**
                    
                    Actualiza todos los datos de un docente existente con validación completa.
                    
                    ### **URL:**
                    ```
                    PUT http://localhost:8080/api/docentes/1
                    Content-Type: application/json
                    ```
                    
                    ### **BODY (raw JSON):**
                    ```json
                    {
                      "nomDocente": "Juan Pérez Actualizado",
                      "dirDocente": "Jr. Huascar 456",
                      "ciuDocente": "Arequipa",
                      "emailDocente": "juan.actualizado@example.com",
                      "fecNacimiento": "1985-06-15",
                      "tiempoServicio": 15
                    }
                    ```
                    
                    ### **Validaciones (Igual que en creación):**
                    - 📧 **emailDocente**: Formato de correo válido
                    - 🕐 **fecNacimiento**: Anterior a la fecha actual
                    - 📈 **tiempoServicio**: No negativo (≥ 0)
                    """)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "✅ Docente actualizado exitosamente",
                    content = @Content(schema = @Schema(example = """
                            {
                              "idDocente": 1,
                              "nomDocente": "Juan Pérez Actualizado",
                              "dirDocente": "Jr. Huascar 456",
                              "ciuDocente": "Arequipa",
                              "emailDocente": "juan.actualizado@example.com",
                              "fecNacimiento": "1985-06-15",
                              "tiempoServicio": 15,
                              "edad": 39
                            }
                            """))),
            @ApiResponse(responseCode = "400", description = "❌ Datos inválidos - Mismas validaciones que en creación"),
            @ApiResponse(responseCode = "404", description = "❌ Docente no encontrado")
    })
    public ResponseEntity<Docente> update(
            @Parameter(description = "ID único del docente a actualizar", example = "1", required = true)
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Datos actualizados del docente", required = true)
            @Valid @RequestBody Docente docente, BindingResult br) {
        if (br.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            br.getFieldErrors().forEach(error -> 
                errors.put(error.getField(), error.getDefaultMessage())
            );
            throw new ConstraintViolationException("Errores de validación", 
                    new java.util.HashSet<>());
        }
        
        Docente updated = service.update(id, docente);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "6. Eliminar docente", 
            description = """
                    ## 🗑️ **Eliminar Docente**
                    
                    Elimina un docente del sistema de forma permanente. Esta acción no se puede deshacer.
                    
                    ### **URL:**
                    ```
                    DELETE http://localhost:8080/api/docentes/1
                    ```
                    
                    Cambia **1** por el ID que quieres eliminar.
                    
                    **⚠️ Advertencia:** Esta acción es irreversible.
                    """)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "✅ Docente eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "❌ Docente no encontrado")
    })
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID único del docente a eliminar", example = "1", required = true)
            @PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/ciudad/{ciudad}")
    @Operation(summary = "7. Listar docentes por ciudad", 
            description = """
                    ## 🏙️ **Buscar Docentes por Ciudad**
                    
                    Retorna una lista de todos los docentes que viven en la ciudad especificada.
                    
                    ### **URL:**
                    ```
                    GET http://localhost:8080/api/docentes/ciudad/Cusco
                    ```
                    
                    Puedes cambiar **Cusco** por cualquier ciudad (ej: Lima, Arequipa, Puno, etc.).
                    
                    **Nota:** La búsqueda no es sensible a mayúsculas/minúsculas.
                    """)
    @ApiResponse(responseCode = "200", description = "✅ Lista de docentes de la ciudad obtenida exitosamente",
            content = @Content(mediaType = "application/json", schema = @Schema(example = """
                    [
                      {
                        "idDocente": 1,
                        "nomDocente": "Juan Pérez",
                        "dirDocente": "Av. Los Incas 123",
                        "ciuDocente": "Cusco",
                        "emailDocente": "juan.perez@example.com",
                        "fecNacimiento": "1985-06-15",
                        "tiempoServicio": 12,
                        "edad": 39
                      }
                    ]
                    """)))
    public ResponseEntity<List<Docente>> byCiudad(
            @Parameter(description = "Nombre de la ciudad (ej: Cusco, Lima, Arequipa)", example = "Cusco", required = true)
            @PathVariable String ciudad) {
        return ResponseEntity.ok(service.findByCiudad(ciudad));
    }

    @GetMapping("/experiencia/{years}")
    @Operation(summary = "8. Listar docentes con al menos X años de servicio", 
            description = """
                    ## 📊 **Docentes con Experiencia Mínima**
                    
                    Retorna una lista de docentes con años de experiencia mayor o igual a los años especificados.
                    
                    ### **URL:**
                    ```
                    GET http://localhost:8080/api/docentes/experiencia/10
                    ```
                    
                    Puedes cambiar **10** por cualquier número de años (ej: 5, 15, 20).
                    """)
    @ApiResponse(responseCode = "200", description = "✅ Lista de docentes con experiencia obtenida exitosamente",
            content = @Content(mediaType = "application/json", schema = @Schema(example = """
                    [
                      {
                        "idDocente": 1,
                        "nomDocente": "Juan Pérez",
                        "dirDocente": "Av. Los Incas 123",
                        "ciuDocente": "Cusco",
                        "emailDocente": "juan.perez@example.com",
                        "fecNacimiento": "1985-06-15",
                        "tiempoServicio": 12,
                        "edad": 39
                      }
                    ]
                    """)))
    public ResponseEntity<List<Docente>> byExperiencia(
            @Parameter(description = "Años mínimos de experiencia (ej: 5, 10, 15)", example = "10", required = true)
            @PathVariable Integer years) {
        return ResponseEntity.ok(service.findByExperiencia(years));
    }

    @GetMapping("/experiencia/rango")
    @Operation(summary = "9. Listar docentes con 0 a X años de servicio", 
            description = """
                    ## 📈 **Buscar Docentes en Rango de Experiencia (0 a X años)**
                    
                    Retorna una lista de docentes cuyo tiempo de servicio esté en el rango **0 a X años** (ambos incluidos).
                    
                    ### **URL:**
                    ```
                    GET http://localhost:8080/api/docentes/experiencia/rango?maxYears=5
                    ```
                    
                    **Parámetro de Consulta:**
                    - `maxYears=5` → Docentes con 0 a 5 años de servicio (inclusive)
                    
                    **Ejemplos:**
                    - Docentes recién contratados: `?maxYears=2`
                    - Docentes con experiencia baja: `?maxYears=5`
                    - Docentes con experiencia media: `?maxYears=10`
                    """)
    @ApiResponse(responseCode = "200", description = "✅ Lista de docentes en el rango de experiencia obtenida exitosamente",
            content = @Content(mediaType = "application/json", schema = @Schema(example = """
                    [
                      {
                        "idDocente": 2,
                        "nomDocente": "María Fernández",
                        "dirDocente": "Avenida Los Álamos 123",
                        "ciuDocente": "Lima",
                        "emailDocente": "maria.fernandez@example.com",
                        "fecNacimiento": "1985-03-22",
                        "tiempoServicio": 5,
                        "edad": 40
                      },
                      {
                        "idDocente": 3,
                        "nomDocente": "Carlos Ramírez",
                        "dirDocente": "Calle 99",
                        "ciuDocente": "Arequipa",
                        "emailDocente": "carlos@ejemplo.com",
                        "fecNacimiento": "1994-10-10",
                        "tiempoServicio": 0,
                        "edad": 30
                      }
                    ]
                    """)))
    public ResponseEntity<List<Docente>> byExperienciaRango(
            @Parameter(description = "Máximo de años de servicio (ej: 5)", example = "5", required = true)
            @RequestParam Integer maxYears) {
        return ResponseEntity.ok(service.findByExperienciaMax(maxYears));
    }

    @GetMapping("/experiencia/exacto/{years}")
    @Operation(summary = "10. Listar docentes con exactamente X años de servicio", 
            description = """
                    ## 🎯 **Buscar Docentes con Experiencia Exacta**
                    
                    Retorna una lista de docentes cuyo tiempo de servicio sea **exactamente X años**.
                    
                    ### **URL:**
                    ```
                    GET http://localhost:8080/api/docentes/experiencia/exacto/5
                    ```
                    
                    Cambia **5** por los años exactos que deseas buscar (ej: 0, 5, 10, 15, 20).
                    
                    **Nota:** Solo devuelve docentes cuyo `tiempoServicio` sea exactamente igual al valor proporcionado.
                    """)
    @ApiResponse(responseCode = "200", description = "✅ Lista de docentes con tiempo de servicio exacto obtenida exitosamente",
            content = @Content(mediaType = "application/json", schema = @Schema(example = """
                    [
                      {
                        "idDocente": 2,
                        "nomDocente": "María Fernández",
                        "dirDocente": "Avenida Los Álamos 123",
                        "ciuDocente": "Lima",
                        "emailDocente": "maria.fernandez@example.com",
                        "fecNacimiento": "1985-03-22",
                        "tiempoServicio": 5,
                        "edad": 40
                      }
                    ]
                    """)))
    public ResponseEntity<List<Docente>> byExperienciaExact(
            @Parameter(description = "Años exactos de servicio (ej: 5)", example = "5", required = true)
            @PathVariable Integer years) {
        return ResponseEntity.ok(service.findByExperienciaExact(years));
    }

    @GetMapping("/edad-promedio")
    @Operation(summary = "11. Edad promedio de docentes", 
            description = """
                    ## 📊 **Edad Promedio de Docentes**
                    
                    Calcula y retorna la edad promedio de todos los docentes registrados en el sistema.
                    
                    ### **URL:**
                    ```
                    GET http://localhost:8080/api/docentes/edad-promedio
                    ```
                    
                    **Nota:** La edad se calcula automáticamente basada en la fecha de nacimiento de cada docente.
                    
                    **Respuesta:** Retorna un número decimal (ej: 38.5)
                    """)
    @ApiResponse(responseCode = "200", description = "✅ Edad promedio calculada exitosamente", 
            content = @Content(schema = @Schema(example = "38.5")))
    public ResponseEntity<Double> edadPromedio() {
        return ResponseEntity.ok(service.edadPromedio());
    }
}
