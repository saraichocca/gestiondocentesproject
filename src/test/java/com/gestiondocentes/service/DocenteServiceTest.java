package com.gestiondocentes.service;

import com.gestiondocentes.exception.DocenteNotFoundException;
import com.gestiondocentes.model.Docente;
import com.gestiondocentes.repository.DocenteRepository;
import com.gestiondocentes.service.impl.DocenteServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas unitarias del servicio de Docentes")
public class DocenteServiceTest {

    @Mock
    private DocenteRepository repository;

    @InjectMocks
    private DocenteServiceImpl service;

    private Docente docenteValido;

    @BeforeEach
    void setUp() {
        docenteValido = new Docente();
        docenteValido.setIdDocente(1L);
        docenteValido.setNomDocente("Test Docente");
        docenteValido.setDirDocente("Dirección Test");
        docenteValido.setCiuDocente("Ciudad Test");
        docenteValido.setEmailDocente("test@example.com");
        docenteValido.setFecNacimiento(LocalDate.of(1990, 5, 10));
        docenteValido.setTiempoServicio(10);
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando se intenta obtener un docente inexistente")
    void testFindByIdNotFound() {
        when(repository.findById(9999L)).thenReturn(Optional.empty());

        assertThrows(DocenteNotFoundException.class, () -> {
            service.findById(9999L)
                    .orElseThrow(() -> new DocenteNotFoundException("Docente no encontrado"));
        });
    }

    @Test
    @DisplayName("Debe actualizar docente exitosamente")
    void testUpdateDocenteSuccessfully() {
        Docente docenteActualizado = new Docente();
        docenteActualizado.setNomDocente("Docente Actualizado");
        docenteActualizado.setDirDocente("Nueva Dirección");
        docenteActualizado.setCiuDocente("Nueva Ciudad");
        docenteActualizado.setEmailDocente("nuevo@example.com");
        docenteActualizado.setFecNacimiento(LocalDate.of(1988, 3, 15));
        docenteActualizado.setTiempoServicio(12);

        when(repository.findById(1L)).thenReturn(Optional.of(docenteValido));
        when(repository.save(any(Docente.class))).thenReturn(docenteActualizado);

        Docente resultado = service.update(1L, docenteActualizado);

        assertNotNull(resultado);
        assertEquals("Docente Actualizado", resultado.getNomDocente());
        assertEquals("nuevo@example.com", resultado.getEmailDocente());
        verify(repository, times(1)).findById(1L);
        verify(repository, times(1)).save(any(Docente.class));
    }

    @Test
    @DisplayName("Debe lanzar excepción al actualizar docente inexistente")
    void testUpdateDocenteNotFound() {
        when(repository.findById(9999L)).thenReturn(Optional.empty());

        assertThrows(DocenteNotFoundException.class, () -> {
            service.update(9999L, docenteValido);
        });
    }

    @Test
    @DisplayName("Debe guardar docente exitosamente")
    void testSaveDocenteSuccessfully() {
        when(repository.save(any(Docente.class))).thenReturn(docenteValido);

        Docente resultado = service.save(docenteValido);

        assertNotNull(resultado);
        assertEquals("Test Docente", resultado.getNomDocente());
        verify(repository, times(1)).save(any(Docente.class));
    }

    @Test
    @DisplayName("Debe eliminar docente exitosamente")
    void testDeleteDocenteSuccessfully() {
        when(repository.findById(1L)).thenReturn(Optional.of(docenteValido));

        service.delete(1L);

        verify(repository, times(1)).findById(1L);
        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Debe lanzar excepción al eliminar docente inexistente")
    void testDeleteDocenteNotFound() {
        when(repository.findById(9999L)).thenReturn(Optional.empty());

        assertThrows(DocenteNotFoundException.class, () -> {
            service.delete(9999L);
        });
    }
}
