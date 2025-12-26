package com.gestiondocentes.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gestiondocentes.model.Docente;
import com.gestiondocentes.repository.DocenteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@DisplayName("Pruebas de integración del controlador de Docentes")
public class DocenteControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private DocenteRepository docenteRepository;

    @BeforeEach
    void setUp() {
        docenteRepository.deleteAll();
    }

    // ==================== PRUEBAS DE VALIDACIÓN ====================

    @Test
    @DisplayName("Debe retornar 400 cuando el email tiene formato incorrecto")
    void testCreateDocenteWithInvalidEmail() throws Exception {
        Docente docente = new Docente();
        docente.setNomDocente("Juan Pérez");
        docente.setDirDocente("Calle 123");
        docente.setCiuDocente("Lima");
        docente.setEmailDocente("correo-sin-formato"); // Email inválido
        docente.setFecNacimiento(LocalDate.of(1990, 5, 10));
        docente.setTiempoServicio(5);

        mockMvc.perform(post("/api/docentes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(docente)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.mensaje", containsString("validación")));
    }

    @Test
    @DisplayName("Debe retornar 400 cuando tiempoServicio es negativo")
    void testCreateDocenteWithNegativeTimpoServicio() throws Exception {
        Docente docente = new Docente();
        docente.setNomDocente("María García");
        docente.setDirDocente("Avenida 456");
        docente.setCiuDocente("Bogotá");
        docente.setEmailDocente("maria.garcia@example.com");
        docente.setFecNacimiento(LocalDate.of(1992, 8, 15));
        docente.setTiempoServicio(-5); // Tiempo de servicio negativo

        mockMvc.perform(post("/api/docentes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(docente)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.mensaje", containsString("validación")));
    }

    @Test
    @DisplayName("Debe retornar 400 cuando fecNacimiento es posterior a hoy")
    void testCreateDocenteWithFutureDate() throws Exception {
        Docente docente = new Docente();
        docente.setNomDocente("Carlos López");
        docente.setDirDocente("Calle 789");
        docente.setCiuDocente("Medellín");
        docente.setEmailDocente("carlos.lopez@example.com");
        docente.setFecNacimiento(LocalDate.now().plusDays(10)); // Fecha futura
        docente.setTiempoServicio(3);

        mockMvc.perform(post("/api/docentes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(docente)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.mensaje", containsString("validación")));
    }

    @Test
    @DisplayName("Debe retornar 404 cuando se intenta obtener un docente inexistente")
    void testGetDocenteByIdNotFound() throws Exception {
        mockMvc.perform(get("/api/docentes/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensaje", containsString("no encontrado")));
    }

    // ==================== PRUEBAS DE ÉXITO ====================

    @Test
    @DisplayName("Debe crear docente exitosamente con datos válidos")
    void testCreateDocenteSuccessfully() throws Exception {
        Docente docente = new Docente();
        docente.setNomDocente("Ana Martínez");
        docente.setDirDocente("Calle Principal 100");
        docente.setCiuDocente("Quito");
        docente.setEmailDocente("ana.martinez@example.com");
        docente.setFecNacimiento(LocalDate.of(1988, 3, 22));
        docente.setTiempoServicio(10);

        MvcResult result = mockMvc.perform(post("/api/docentes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(docente)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nomDocente").value("Ana Martínez"))
                .andExpect(jsonPath("$.emailDocente").value("ana.martinez@example.com"))
                .andReturn();

        String responseBody = result.getResponse().getContentAsString();
        Docente createdDocente = objectMapper.readValue(responseBody, Docente.class);
        assert createdDocente.getIdDocente() != null;
    }

    @Test
    @DisplayName("Debe obtener docente por ID cuando existe")
    void testGetDocenteByIdSuccessfully() throws Exception {
        // Crear un docente primero
        Docente docente = new Docente();
        docente.setNomDocente("Roberto Sánchez");
        docente.setDirDocente("Calle Secundaria 50");
        docente.setCiuDocente("Cali");
        docente.setEmailDocente("roberto.sanchez@example.com");
        docente.setFecNacimiento(LocalDate.of(1995, 7, 14));
        docente.setTiempoServicio(2);
        Docente saved = docenteRepository.save(docente);

        // Obtener por ID
        mockMvc.perform(get("/api/docentes/" + saved.getIdDocente()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nomDocente").value("Roberto Sánchez"))
                .andExpect(jsonPath("$.emailDocente").value("roberto.sanchez@example.com"));
    }

    @Test
    @DisplayName("Debe actualizar docente exitosamente")
    void testUpdateDocenteSuccessfully() throws Exception {
        // Crear un docente primero
        Docente docente = new Docente();
        docente.setNomDocente("Laura Fernández");
        docente.setDirDocente("Avenida Tercera 75");
        docente.setCiuDocente("Barranquilla");
        docente.setEmailDocente("laura.fernandez@example.com");
        docente.setFecNacimiento(LocalDate.of(1991, 11, 8));
        docente.setTiempoServicio(8);
        Docente saved = docenteRepository.save(docente);

        // Actualizar
        Docente updated = new Docente();
        updated.setNomDocente("Laura Fernández Actualizado");
        updated.setDirDocente("Avenida Tercera 75");
        updated.setCiuDocente("Barranquilla");
        updated.setEmailDocente("laura.nuevo@example.com");
        updated.setFecNacimiento(LocalDate.of(1991, 11, 8));
        updated.setTiempoServicio(9);

        mockMvc.perform(put("/api/docentes/" + saved.getIdDocente())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nomDocente").value("Laura Fernández Actualizado"))
                .andExpect(jsonPath("$.tiempoServicio").value(9));
    }

    @Test
    @DisplayName("Debe eliminar docente exitosamente")
    void testDeleteDocenteSuccessfully() throws Exception {
        // Crear un docente primero
        Docente docente = new Docente();
        docente.setNomDocente("Miguel Rodríguez");
        docente.setDirDocente("Calle Cuarta 200");
        docente.setCiuDocente("Santa Marta");
        docente.setEmailDocente("miguel.rodriguez@example.com");
        docente.setFecNacimiento(LocalDate.of(1987, 2, 18));
        docente.setTiempoServicio(15);
        Docente saved = docenteRepository.save(docente);

        // Eliminar
        mockMvc.perform(delete("/api/docentes/" + saved.getIdDocente()))
                .andExpect(status().isNoContent());

        // Verificar que fue eliminado
        mockMvc.perform(get("/api/docentes/" + saved.getIdDocente()))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Debe obtener lista paginada de docentes")
    void testGetAllDocentesPaginated() throws Exception {
        // Crear algunos docentes
        for (int i = 1; i <= 3; i++) {
            Docente docente = new Docente();
            docente.setNomDocente("Docente " + i);
            docente.setDirDocente("Dirección " + i);
            docente.setCiuDocente("Ciudad " + i);
            docente.setEmailDocente("docente" + i + "@example.com");
            docente.setFecNacimiento(LocalDate.of(1990, 1, 1).plusYears(i));
            docente.setTiempoServicio(i);
            docenteRepository.save(docente);
        }

        mockMvc.perform(get("/api/docentes?page=0&size=10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(3)))
                .andExpect(jsonPath("$.totalElements").value(3));
    }

    @Test
    @DisplayName("Debe buscar docentes por ciudad")
    void testFindDocentesByCity() throws Exception {
        // Crear docentes en diferentes ciudades
        Docente docente1 = new Docente();
        docente1.setNomDocente("Docente en Lima");
        docente1.setDirDocente("Dirección 1");
        docente1.setCiuDocente("Lima");
        docente1.setEmailDocente("lima@example.com");
        docente1.setFecNacimiento(LocalDate.of(1990, 1, 1));
        docente1.setTiempoServicio(5);
        docenteRepository.save(docente1);

        Docente docente2 = new Docente();
        docente2.setNomDocente("Docente en Bogotá");
        docente2.setDirDocente("Dirección 2");
        docente2.setCiuDocente("Bogotá");
        docente2.setEmailDocente("bogota@example.com");
        docente2.setFecNacimiento(LocalDate.of(1995, 5, 5));
        docente2.setTiempoServicio(3);
        docenteRepository.save(docente2);

        mockMvc.perform(get("/api/docentes/ciudad/Lima"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].nomDocente").value("Docente en Lima"));
    }
}
