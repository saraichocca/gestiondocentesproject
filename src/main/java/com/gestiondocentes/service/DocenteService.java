package com.gestiondocentes.service;

import com.gestiondocentes.model.Docente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface DocenteService {
    List<Docente> findAll();
    Page<Docente> findAll(Pageable pageable);
    Optional<Docente> findById(Long id);
    Docente save(Docente docente);
    Docente update(Long id, Docente docente);
    void delete(Long id);
    List<Docente> findByCiudad(String ciudad);
    List<Docente> findByExperiencia(Integer years);
    List<Docente> findByExperienciaMax(Integer maxYears);
    List<Docente> findByExperienciaExact(Integer years);
    Double edadPromedio();
}
