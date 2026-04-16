package com.example.rentadeautos.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "credenciales_usuario", schema = "renta de autos")
public class CredencialesUsuario {
    @Id
    @Column(name = "idusuario", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @MapsId
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idusuario", nullable = false)
    private Usuario usuario;

    @Column(name = "correo", nullable = false, length = 45)
    private String correo;

    @Column(name = "`contraseña_encriptada`", nullable = false, length = 45)
    private String contraseñaEncriptada;


}