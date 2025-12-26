package com.gestiondocentes.repository;

import com.gestiondocentes.model.Docente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocenteRepository extends JpaRepository<Docente, Long> {
    List<Docente> findByCiuDocenteIgnoreCase(String ciudad);
    List<Docente> findByTiempoServicioGreaterThanEqual(Integer years);
    List<Docente> findByTiempoServicioBetween(Integer startYears, Integer endYears);
    List<Docente> findByTiempoServicio(Integer years);
    Page<Docente> findAll(Pageable pageable);
}
