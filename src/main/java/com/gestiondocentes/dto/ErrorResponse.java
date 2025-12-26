package com.gestiondocentes.dto;

import java.time.LocalDateTime;
import java.util.Map;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = """
        Respuesta de error estándar de la API.
        
        Contiene información detallada sobre errores de validación o excepciones.
        Todos los errores de validación incluyen mensajes específicos y descriptivos.
        """)
public class ErrorResponse {
    @Schema(description = "Código de estado HTTP", example = "400")
    private int status;

    @Schema(description = "Mensaje descriptivo del error", example = "Error de validación. Revise los campos con errores marcados a continuación.")
    private String message;

    @Schema(description = "Timestamp de cuando ocurrió el error (formato ISO 8601)", example = "2025-11-27T14:30:45.123456")
    private LocalDateTime timestamp;

    @Schema(description = """
            Mapa de errores de validación por campo.
            
            **Errores posibles por campo:**
            - emailDocente: "El formato del email no es válido. Debe contener '@' y un dominio válido (ej: docente@ejemplo.com)"
            - tiempoServicio: "El tiempo de servicio no puede ser negativo. Debe ser un valor mayor o igual a 0 años."
            - fecNacimiento: "La fecha de nacimiento debe ser ANTERIOR a la fecha actual. Hoy es: YYYY-MM-DD. Ingrese una fecha anterior a este día."
            - nomDocente: "El nombre del docente es obligatorio y no puede estar vacío."
            """)
    private Map<String, String> errors;

    public ErrorResponse(int status, String message) {
        this.status = status;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public ErrorResponse(int status, String message, Map<String, String> errors) {
        this(status, message);
        this.errors = errors;
    }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public Map<String, String> getErrors() { return errors; }
    public void setErrors(Map<String, String> errors) { this.errors = errors; }
}
