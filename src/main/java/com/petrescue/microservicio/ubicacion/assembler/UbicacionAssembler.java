package com.petrescue.microservicio.ubicacion.assembler;

import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.hateoas.EntityModel;
import org.springframework.stereotype.Component;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import com.petrescue.microservicio.ubicacion.controller.UbicacionController;
import com.petrescue.microservicio.ubicacion.model.Ubicacion;

@Component
public class UbicacionAssembler extends RepresentationModelAssemblerSupport<Ubicacion, EntityModel<Ubicacion>> {
    public UbicacionAssembler(){
        super(UbicacionController.class, (Class<EntityModel<Ubicacion>>) (Object) EntityModel.class);
    }
    
    @Override
    public EntityModel<Ubicacion> toModel(Ubicacion ubicacion) {
        EntityModel<Ubicacion> model = EntityModel.of(ubicacion);
        model.add(linkTo(methodOn(UbicacionController.class).getById(ubicacion.getId())).withSelfRel());
        model.add(linkTo(methodOn(UbicacionController.class).getAll()).withRel("ubicaciones"));
        model.add(linkTo(methodOn(UbicacionController.class).getByAnimalId(ubicacion.getAnimalId())).withRel("ubicaciones-animal"));
        return model;
    }
}