package com.example.rentadeautos.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "seguro", schema = "renta de autos")
public class Seguro {
    @Id
    @Column(name = "idseguro", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "empresa_aseguradora", length = 45)
    private String empresaAseguradora;

    @Column(name = "cobertura_maxima")
    private Double coberturaMaxima;

    @Column(name = "tarifa")
    private Double tarifa;


}