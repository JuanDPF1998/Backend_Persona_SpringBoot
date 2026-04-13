package com.gestion.persona.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class PersonaCrearDto {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 50, message = "El nombre no puede superar los 50 caracteres")
    private String nombre;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(max = 50, message = "Los apellidos no pueden superar los 50 caracteres")
    private String apellidos;

    @NotBlank(message = "La direccion es obligatoria")
    @Size(max = 100, message = "La direccion no puede superar los 100 caracteres")
    private String direccion;

    @NotBlank(message = "El correo electronico es obligatorio")
    @Email(message = "El correo debe de tener un formato válido")
    @Size(message = "El formato no puede superar los 50 caracteres")
    private String correo;

    @Pattern(regexp = "^(|null|[0-9]{10,12})$", message = "El teléfono debe tener entre 10 y 12 numeros")
    private String telefono;
}

/*
¿Por qué este DTO no tiene id?
Porque cuando el cliente CREA una persona,
el id lo genera la base de datos automáticamente.
No queremos que el cliente pueda enviar un id
 */