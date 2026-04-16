package com.example.rentadeautos.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "sede", schema = "renta de autos")
public class Sede {
    @Id
    @Column(name = "idsede", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "distrito", nullable = false, length = 45)
    private String distrito;

    @Column(name = "direccion", nullable = false, length = 200)
    private String direccion;


}