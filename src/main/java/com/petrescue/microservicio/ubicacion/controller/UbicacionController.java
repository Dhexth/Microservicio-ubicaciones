package com.petrescue.microservicio.ubicacion.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.CollectionModel;
import com.petrescue.microservicio.ubicacion.model.Ubicacion;
import com.petrescue.microservicio.ubicacion.service.UbicacionService;
import com.petrescue.microservicio.ubicacion.assembler.UbicacionAssembler;

@RestController
@RequestMapping("/api/ubicaciones")
public class UbicacionController {
    private final UbicacionService service;
    private final UbicacionAssembler assembler;
    
    public UbicacionController(UbicacionService service, UbicacionAssembler assembler){ 
        this.service = service; 
        this.assembler = assembler; 
    }

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<Ubicacion>>> getAll(){
        List<EntityModel<Ubicacion>> list = service.findAll().stream()
            .map(assembler::toModel)
            .collect(Collectors.toList());
        return ResponseEntity.ok(CollectionModel.of(list));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Ubicacion>> getById(@PathVariable String id){
        return service.findById(id)
            .map(assembler::toModel)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    public ResponseEntity<EntityModel<Ubicacion>> create(@RequestBody Ubicacion body){
        Ubicacion created = service.create(body);
        return ResponseEntity.status(HttpStatus.CREATED).body(assembler.toModel(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<Ubicacion>> update(@PathVariable String id, @RequestBody Ubicacion body){
        return service.update(id, body)
            .map(assembler::toModel)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/animal/{animalId}")
    public ResponseEntity<CollectionModel<EntityModel<Ubicacion>>> getByAnimalId(@PathVariable String animalId){
        List<EntityModel<Ubicacion>> list = service.findByAnimalId(animalId).stream()
            .map(assembler::toModel)
            .collect(Collectors.toList());
        return ResponseEntity.ok(CollectionModel.of(list));
    }

    @GetMapping("/ultima/animal/{animalId}")
    public ResponseEntity<EntityModel<Ubicacion>> getUltimaUbicacionAnimal(@PathVariable String animalId){
        return service.findUltimaUbicacionByAnimalId(animalId)
            .map(assembler::toModel)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}