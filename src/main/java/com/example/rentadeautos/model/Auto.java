package com.example.rentadeautos.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "auto", schema = "renta de autos")
public class Auto {
    @Id
    @Column(name = "idauto", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "modelo", nullable = false, length = 45)
    private String modelo;

    @Column(name = "color", nullable = false, length = 45)
    private String color;

    @Column(name = "kilometraje")
    private Integer kilometraje;

    @Column(name = "costo_por_dia")
    private Double costoPorDia;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sede_idsede", nullable = false)
    private Sede sedeIdsede;


}