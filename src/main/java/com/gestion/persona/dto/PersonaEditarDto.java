package com.gestion.persona.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class PersonaEditarDto {

    @Positive(message = "El ID es obligatorio")
    @Positive(message = "El ID debe de ser positivo")
    private Long id;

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
¿Por qué este DTO SÍ tiene id?
Porque para actualizar una persona, necesitamos saber QUÉ persona actualizar.
 */
