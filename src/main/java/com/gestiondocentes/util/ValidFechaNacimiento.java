package com.gestiondocentes.util;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

/**
 * Anotación personalizada para validar que la fecha de nacimiento sea anterior a hoy.
 * Utiliza LocalDate.now() para obtener la fecha actual del sistema.
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = DateValidator.class)
@Documented
public @interface ValidFechaNacimiento {
    String message() default "La fecha de nacimiento debe ser anterior a la fecha actual (hoy). Ingrese una fecha válida.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
