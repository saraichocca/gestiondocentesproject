package com.gestiondocentes.util;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.time.LocalDate;

/**
 * Validador personalizado para fechas de nacimiento.
 * Verifica que la fecha sea anterior a la fecha actual del sistema.
 */
public class DateValidator implements ConstraintValidator<ValidFechaNacimiento, LocalDate> {

    @Override
    public void initialize(ValidFechaNacimiento constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(LocalDate value, ConstraintValidatorContext context) {
        // Si la fecha es nula, permite pasar (otras anotaciones como @NotNull manejarán esto)
        if (value == null) {
            return true;
        }
        
        // Compara la fecha de nacimiento con la fecha actual
        LocalDate today = LocalDate.now();
        
        boolean isValid = value.isBefore(today);
        
        if (!isValid) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                "La fecha de nacimiento debe ser anterior a la fecha actual del sistema (" + today + ")"
            ).addConstraintViolation();
        }
        
        return isValid;
    }
}
