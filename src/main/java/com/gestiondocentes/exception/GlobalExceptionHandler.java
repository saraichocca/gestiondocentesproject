package com.gestiondocentes.exception;

import com.gestiondocentes.dto.ErrorResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleConstraintViolation(ConstraintViolationException ex) {
        Map<String, String> errors = new HashMap<>();
        
        if (ex.getConstraintViolations() != null && !ex.getConstraintViolations().isEmpty()) {
            ex.getConstraintViolations().forEach(violation -> {
                String propertyPath = violation.getPropertyPath().toString();
                String message = violation.getMessage();
                String constraintName = violation.getConstraintDescriptor().getAnnotation().annotationType().getSimpleName();
                
                if (propertyPath.equals("emailDocente")) {
                    if (constraintName.equals("Email") || constraintName.equals("NotBlank")) {
                        message = "❌ VALIDACIÓN FALLIDA - EMAIL: El formato del email no es válido. Debe contener '@' y un dominio válido. Ejemplo correcto: docente@ejemplo.com";
                    }
                } else if (propertyPath.equals("tiempoServicio")) {
                    if (constraintName.equals("Min")) {
                        message = "❌ VALIDACIÓN FALLIDA - TIEMPO DE SERVICIO: El tiempo de servicio no puede ser negativo. Debe ser un valor mayor o igual a 0 años. Ingresó un valor menor a 0.";
                    }
                } else if (propertyPath.equals("fecNacimiento")) {
                    LocalDate today = LocalDate.now();
                    message = "❌ VALIDACIÓN FALLIDA - FECHA DE NACIMIENTO: La fecha de nacimiento debe ser ANTERIOR a la fecha actual del sistema. Hoy es: " + today + ". Por favor, ingrese una fecha anterior a este día.";
                } else if (propertyPath.equals("nomDocente")) {
                    if (constraintName.equals("NotBlank")) {
                        message = "❌ VALIDACIÓN FALLIDA - NOMBRE: El nombre del docente es obligatorio y no puede estar vacío.";
                    }
                }
                
                errors.put(propertyPath, message);
            });
            
            ErrorResponse errorResponse = new ErrorResponse(
                    HttpStatus.BAD_REQUEST.value(),
                    "❌ Error de validación. Revise los campos con errores marcados a continuación.",
                    errors
            );
            return ResponseEntity.badRequest().body(errorResponse);
        }
        
        // Si no hay violaciones reales, retornar error genérico
        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "❌ Error de validación en los datos enviados"
        );
        return ResponseEntity.badRequest().body(errorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        
        ex.getBindingResult().getFieldErrors().forEach(fieldError -> {
            String fieldName = fieldError.getField();
            String message = fieldError.getDefaultMessage();
            String code = fieldError.getCode();
            
            if (fieldName.equals("emailDocente")) {
                if (code.equals("Email") || code.equals("NotBlank")) {
                    message = "❌ VALIDACIÓN FALLIDA - EMAIL: El formato del email no es válido. Debe contener '@' y un dominio válido. Ejemplo correcto: docente@ejemplo.com";
                }
            } else if (fieldName.equals("tiempoServicio")) {
                if (code.equals("Min")) {
                    message = "❌ VALIDACIÓN FALLIDA - TIEMPO DE SERVICIO: El tiempo de servicio no puede ser negativo. Debe ser un valor mayor o igual a 0 años. Ingresó un valor menor a 0.";
                }
            } else if (fieldName.equals("fecNacimiento")) {
                LocalDate today = LocalDate.now();
                message = "❌ VALIDACIÓN FALLIDA - FECHA DE NACIMIENTO: La fecha de nacimiento debe ser ANTERIOR a la fecha actual del sistema. Hoy es: " + today + ". Por favor, ingrese una fecha anterior a este día.";
            } else if (fieldName.equals("nomDocente")) {
                if (code.equals("NotBlank")) {
                    message = "❌ VALIDACIÓN FALLIDA - NOMBRE: El nombre del docente es obligatorio y no puede estar vacío.";
                }
            }
            
            errors.put(fieldName, message);
        });
        
        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "❌ Error de validación. Revise los campos con errores marcados a continuación.",
                errors
        );
        return ResponseEntity.badRequest().body(errorResponse);
    }

    @ExceptionHandler(DocenteNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleDocenteNotFound(DocenteNotFoundException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(ValidationException ex) {
        String originalMessage = ex.getMessage();
        String enhancedMessage = originalMessage;
        
        if (originalMessage.contains("emailDocente")) {
            enhancedMessage = "❌ VALIDACIÓN FALLIDA - EMAIL: " + originalMessage;
        } else if (originalMessage.contains("tiempoServicio")) {
            enhancedMessage = "❌ VALIDACIÓN FALLIDA - TIEMPO DE SERVICIO: " + originalMessage;
        } else if (originalMessage.contains("fecNacimiento")) {
            enhancedMessage = "❌ VALIDACIÓN FALLIDA - FECHA DE NACIMIENTO: " + originalMessage;
        } else if (originalMessage.contains("maxYears") || originalMessage.contains("years")) {
            enhancedMessage = "❌ VALIDACIÓN FALLIDA - PARÁMETRO: " + originalMessage;
        }
        
        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                enhancedMessage
        );
        return ResponseEntity.badRequest().body(errorResponse);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntime(RuntimeException ex) {
        System.err.println("[ERROR RuntimeException] " + ex.getClass().getName() + ": " + ex.getMessage());
        ex.printStackTrace();
        
        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "❌ Error interno del servidor. Por favor, intente más tarde."
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        System.err.println("[ERROR General] Exception: " + ex.getClass().getName() + " - " + ex.getMessage());
        ex.printStackTrace();
        
        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "❌ Error interno del servidor. Por favor, intente más tarde."
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}
