package com.gestiondocentes.service.impl;

import com.gestiondocentes.exception.DocenteNotFoundException;
import com.gestiondocentes.exception.ValidationException;
import com.gestiondocentes.model.Docente;
import com.gestiondocentes.repository.DocenteRepository;
import com.gestiondocentes.service.DocenteService;
import com.gestiondocentes.util.SystemDateProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class DocenteServiceImpl implements DocenteService {

    @Autowired
    private DocenteRepository repo;
    
    @Autowired
    private SystemDateProvider systemDateProvider;

    private void validateDocente(Docente docente) {
        // Validar email formato (2 PUNTOS)
        if (docente.getEmailDocente() != null && !docente.getEmailDocente().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new ValidationException("El emailDocente debe tener el formato de correo válido");
        }

        // Validar tiempo de servicio no negativo (2 PUNTOS)
        if (docente.getTiempoServicio() != null && docente.getTiempoServicio() < 0) {
            throw new ValidationException("El tiempoServicio no puede ser negativo");
        }

        // Usa LocalDate.now() del sistema operativo para obtener la fecha actual
        if (docente.getFecNacimiento() != null && 
            !systemDateProvider.isFecNacimientoBefore(docente.getFecNacimiento())) {
            throw new ValidationException("La fecNacimiento debe ser anterior a la fecha actual del sistema (" + 
                systemDateProvider.getCurrentDate() + ")");
        }
    }

    @Override
    public List<Docente> findAll() {
        return repo.findAll();
    }

    @Override
    public Page<Docente> findAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Override
    public Optional<Docente> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public Docente save(Docente docente) {
        validateDocente(docente);
        return repo.save(docente);
    }

    @Override
    public Docente update(Long id, Docente docente) {
        validateDocente(docente);
        return repo.findById(id).map(d -> {
            d.setNomDocente(docente.getNomDocente());
            d.setDirDocente(docente.getDirDocente());
            d.setCiuDocente(docente.getCiuDocente());
            d.setEmailDocente(docente.getEmailDocente());
            d.setFecNacimiento(docente.getFecNacimiento());
            d.setTiempoServicio(docente.getTiempoServicio());
            return repo.save(d);
        }).orElseThrow(() -> new DocenteNotFoundException("Docente no encontrado con id " + id));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Docente> findByCiudad(String ciudad) {
        return repo.findByCiuDocenteIgnoreCase(ciudad);
    }

    @Override
    public List<Docente> findByExperiencia(Integer years) {
        return repo.findByTiempoServicioGreaterThanEqual(years);
    }

    @Override
    public List<Docente> findByExperienciaMax(Integer maxYears) {
        if (maxYears == null) return repo.findAll();
        if (maxYears < 0) throw new ValidationException("El parámetro maxYears no puede ser negativo");
        return repo.findByTiempoServicioBetween(0, maxYears);
    }

    @Override
    public List<Docente> findByExperienciaExact(Integer years) {
        if (years == null) return repo.findAll();
        if (years < 0) throw new ValidationException("El parámetro years no puede ser negativo");
        return repo.findByTiempoServicio(years);
    }

    @Override
    public Double edadPromedio() {
        List<Docente> all = repo.findAll();
        return all.stream()
                .filter(d -> d.getFecNacimiento() != null)
                .mapToInt(d -> d.getEdad() == null ? 0 : d.getEdad())
                .average()
                .orElse(0.0);
    }
}
