package com.petrescue.microservicio.ubicacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.petrescue.microservicio.ubicacion.model.Ubicacion;
import java.util.List;
import java.util.Optional;

public interface UbicacionRepository extends JpaRepository<Ubicacion, String> {
    List<Ubicacion> findByAnimalIdOrderByFechaRegistroDesc(String animalId);
    List<Ubicacion> findByTipo(String tipo);
    List<Ubicacion> findByCiudad(String ciudad);
    Optional<Ubicacion> findFirstByAnimalIdOrderByFechaRegistroDesc(String animalId);
}