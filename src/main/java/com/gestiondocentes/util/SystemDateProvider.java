package com.gestiondocentes.util;

import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.ZoneId;

/**
 * Proveedor centralizado para obtener la fecha/hora actual del sistema.
 * Útil para testing y para mantener consistencia en toda la aplicación.
 */
@Component
public class SystemDateProvider {

    /**
     * Obtiene la fecha actual del sistema
     */
    public LocalDate getCurrentDate() {
        return LocalDate.now();
    }

    /**
     * Obtiene la fecha y hora actual del sistema
     */
    public LocalDateTime getCurrentDateTime() {
        return LocalDateTime.now();
    }

    /**
     * Obtiene la fecha y hora actual en una zona horaria específica
     */
    public ZonedDateTime getCurrentZonedDateTime(ZoneId zoneId) {
        return ZonedDateTime.now(zoneId);
    }

    /**
     * Valida que una fecha sea anterior a la fecha actual
     */
    public boolean isFecNacimientoBefore(LocalDate fecNacimiento) {
        return fecNacimiento != null && fecNacimiento.isBefore(getCurrentDate());
    }
}
