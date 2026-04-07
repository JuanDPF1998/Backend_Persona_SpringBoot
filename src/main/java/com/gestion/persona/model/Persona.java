package com.gestion.persona.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data

@Entity
@Table(name = "gestionPersona")
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;
    @Column(name = "apellidos", nullable = false, length = 50)
    private String apellidos;

    @Column(name = "direccion", nullable = false, length = 100)
    private String direccion;
    @Column(name = "correo", nullable = false, length = 50)
    private String correo;
    @Column(name = "telefono", nullable = true)
    private String telefono;
}
