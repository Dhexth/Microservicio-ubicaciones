package com.petrescue.microservicio.ubicacion.service;

import org.springframework.stereotype.Service;
import com.petrescue.microservicio.ubicacion.repository.UbicacionRepository;
import com.petrescue.microservicio.ubicacion.model.Ubicacion;
import java.util.List;
import java.util.Optional;

@Service
public class UbicacionService {
    private final UbicacionRepository repo;
    
    public UbicacionService(UbicacionRepository repo) { 
        this.repo = repo; 
    }

    public List<Ubicacion> findAll() { 
        return repo.findAll(); 
    }
    
    public Optional<Ubicacion> findById(String id) { 
        return repo.findById(id); 
    }
    
    public Ubicacion create(Ubicacion ubicacion) { 
        return repo.save(ubicacion); 
    }
    
    public Optional<Ubicacion> update(String id, Ubicacion incoming) {
        return repo.findById(id).map(existing -> {
            existing.setLatitud(incoming.getLatitud());
            existing.setLongitud(incoming.getLongitud());
            existing.setDireccion(incoming.getDireccion());
            existing.setCiudad(incoming.getCiudad());
            existing.setBarrio(incoming.getBarrio());
            existing.setReferencia(incoming.getReferencia());
            existing.setTipo(incoming.getTipo());
            existing.setReportadoPor(incoming.getReportadoPor());
            existing.setContactoReporte(incoming.getContactoReporte());
            existing.setObservaciones(incoming.getObservaciones());
            return repo.save(existing);
        });
    }
    
    public void delete(String id) { 
        repo.deleteById(id); 
    }
    
    public List<Ubicacion> findByAnimalId(String animalId) { 
        return repo.findByAnimalIdOrderByFechaRegistroDesc(animalId); 
    }
    
    public Optional<Ubicacion> findUltimaUbicacionByAnimalId(String animalId) { 
        return repo.findFirstByAnimalIdOrderByFechaRegistroDesc(animalId); 
    }
}