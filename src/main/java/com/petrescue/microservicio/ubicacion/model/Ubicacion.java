package com.petrescue.microservicio.ubicacion.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;

@Entity
@Table(name = "ubicaciones")
@Data
public class Ubicacion {
    @Id
    private String id;
    
    @Column(nullable = false)
    private String animalId;
    
    private double latitud;
    private double longitud;
    private String direccion;
    private String ciudad;
    private String barrio;
    private String referencia;
    private String tipo; // AVISTAMIENTO, PERDIDA, ENCONTRADO, HOGAR
    private String reportadoPor;
    private String contactoReporte;
    private String observaciones;
    private long fechaRegistro;

    // Constructor personalizado con pre-inicialización
    public Ubicacion() {
        this.id = UUID.randomUUID().toString();
        this.fechaRegistro = System.currentTimeMillis();
    }
}