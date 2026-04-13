package com.gestion.persona.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class PersonaRespuestDto {

    private Long id;
    private String nombre;
    private String apellidos;
    private String direccion;
    private String correo;
    private String telefono;

}
/*
¿Por qué este DTO?
Porque cuando el cliente pide datos,
NO debe recibir la entidad completa. Solo lo necesario.
*/
