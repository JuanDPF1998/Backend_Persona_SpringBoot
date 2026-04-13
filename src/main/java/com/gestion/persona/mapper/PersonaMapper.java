package com.gestion.persona.mapper;

import com.gestion.persona.dto.PersonaCrearDto;
import com.gestion.persona.dto.PersonaEditarDto;
import com.gestion.persona.dto.PersonaRespuestDto;
import com.gestion.persona.model.Persona;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component  // ← Spring lo va a detectar automáticamente
public class PersonaMapper {

    // 📥 De DTO CREAR a Entidad (para guardar nueva persona)
    public Persona toEntity(PersonaCrearDto dto) {
        Persona persona = new Persona();
        persona.setNombre(dto.getNombre());
        persona.setApellidos(dto.getApellidos());
        persona.setDireccion(dto.getDireccion());
        persona.setCorreo(dto.getCorreo());
        persona.setTelefono(dto.getTelefono());
        return persona;
    }

    // 📥 De DTO EDITAR a Entidad (para actualizar)
    public Persona toEntity(PersonaEditarDto dto){
        Persona persona = new Persona();
        persona.setId(dto.getId());
        persona.setNombre(dto.getNombre());
        persona.setApellidos(dto.getApellidos());
        persona.setDireccion(dto.getDireccion());
        persona.setCorreo(dto.getCorreo());
        persona.setTelefono(dto.getTelefono());
        return persona;
    }
    // 📤 De Entidad a DTO RESPUESTA (para devolver al cliente)
    public PersonaRespuestDto toResponseDto(Persona persona){
        PersonaRespuestDto dto = new PersonaRespuestDto();
        dto.setId(persona.getId());
        dto.setNombre(persona.getNombre());
        dto.setApellidos(persona.getApellidos());
        dto.setDireccion(persona.getDireccion());
        dto.setCorreo(persona.getCorreo());
        dto.setTelefono(persona.getTelefono());
        return dto;
    }
    // 📤 De lista de Entidades a lista de DTOs RESPUESTA
    public List<PersonaRespuestDto> toResponseDtoList(List<Persona> personas){
        return personas.stream()
                .map(this::toResponseDto) //Convierte una por una
                .collect(Collectors.toList());
    }

}
