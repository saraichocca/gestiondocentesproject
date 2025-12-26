package com.gestiondocentes.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.Period;
import io.swagger.v3.oas.annotations.media.Schema;
import com.gestiondocentes.util.ValidFechaNacimiento;

@Entity
@Table(name = "docentes")
@Schema(description = """
        Entidad que representa un docente en el sistema.
        
        **Validaciones aplicadas:**
        - nomDocente: Campo obligatorio, no puede estar vacío
        - emailDocente: Debe tener formato de correo válido (ej: docente@ejemplo.com)
        - fecNacimiento: Debe ser anterior a la fecha actual del sistema
        - tiempoServicio: No puede ser negativo (mayor o igual a 0)
        - edad: Calculada automáticamente en base a la fecha de nacimiento
        """)
public class Docente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único del docente generado automáticamente", example = "1")
    private Long idDocente;

    @NotBlank(message = "El nombre es obligatorio")
    @Schema(description = "Nombre completo del docente", example = "Juan Carlos Pérez García")
    private String nomDocente;

    @Schema(description = "Dirección de residencia del docente", example = "Calle 123 #45-67, Apartamento 8B")
    private String dirDocente;

    @Schema(description = "Ciudad de residencia del docente", example = "Bogotá")
    private String ciuDocente;

    @Email(message = "Email inválido")
    @NotBlank(message = "El email es obligatorio")
    @Schema(description = "Correo electrónico del docente (debe incluir @ y dominio válido)", example = "juan.perez@ejemplo.com")
    private String emailDocente;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @ValidFechaNacimiento
    @Schema(description = "Fecha de nacimiento del docente (debe ser anterior a la fecha actual del sistema)", example = "1985-06-15")
    private LocalDate fecNacimiento;

    @Min(value = 0, message = "El tiempo de servicio no puede ser negativo")
    @Schema(description = "Años de experiencia como docente (no puede ser negativo)", example = "10")
    private Integer tiempoServicio;

    public Docente() {}

    public Long getIdDocente() { return idDocente; }
    public void setIdDocente(Long idDocente) { this.idDocente = idDocente; }

    public String getNomDocente() { return nomDocente; }
    public void setNomDocente(String nomDocente) { this.nomDocente = nomDocente; }

    public String getDirDocente() { return dirDocente; }
    public void setDirDocente(String dirDocente) { this.dirDocente = dirDocente; }

    public String getCiuDocente() { return ciuDocente; }
    public void setCiuDocente(String ciuDocente) { this.ciuDocente = ciuDocente; }

    public String getEmailDocente() { return emailDocente; }
    public void setEmailDocente(String emailDocente) { this.emailDocente = emailDocente; }

    public LocalDate getFecNacimiento() { return fecNacimiento; }
    public void setFecNacimiento(LocalDate fecNacimiento) { this.fecNacimiento = fecNacimiento; }

    public Integer getTiempoServicio() { return tiempoServicio; }
    public void setTiempoServicio(Integer tiempoServicio) { this.tiempoServicio = tiempoServicio; }

    @Transient
    @Schema(description = "Edad calculada automáticamente basada en la fecha de nacimiento", example = "38")
    public Integer getEdad() {
        if (this.fecNacimiento == null) return null;
        return Period.between(this.fecNacimiento, LocalDate.now()).getYears();
    }
}
