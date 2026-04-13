package com.gestion.persona.controller;


import com.gestion.persona.dto.PersonaCrearDto;
import com.gestion.persona.dto.PersonaEditarDto;
import com.gestion.persona.dto.PersonaRespuestDto;
import com.gestion.persona.mapper.PersonaMapper;
import com.gestion.persona.model.Persona;
import com.gestion.persona.service.IPersonaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("personas")
//@CrossOrigin(origins = "http://localhost:4200")  // Permite peticiones desde Angular
public class PersonaController {

    @Autowired
    private IPersonaService service;

    @Autowired
    private PersonaMapper mapper;   // ← NUEVO: Inyectamos el mapper

    /*
    Este metodo se encarga de listar todos los registros, se busca la lista mediante el servicio,
    y lo almacenamos en listar, por ultimo devolvemos la respuesta con todo el registro de datos
     */
    @GetMapping("/listar")
    public ResponseEntity<List<PersonaRespuestDto>> mostarTodosLasPersonas(){
        List<Persona> listar = service.listarTodosLosRegistros();
        List<PersonaRespuestDto> response = mapper.toResponseDtoList(listar);
        return ResponseEntity.ok(response);
    }
    /*
    Este metodo se encarga de registrar un nuevo registro, creamos un objeto, accedemos al servicio,
    y busca el metodo crear para psarle el objeto persona y se almacena en registrar
    por ultimo le devolvemos el objeto registrar

     */
    @PostMapping("/registrar")
    public ResponseEntity<PersonaRespuestDto> guardarNuevaPersona(@RequestBody PersonaCrearDto dto){
        // 1. Convertir DTO -> Entidad
        Persona persona = mapper.toEntity(dto);
        // 2. Guardar (tu lógica original)
        Persona registrar = service.crearRegistro(persona);
        // 3. Convertir Entidad -> DTO Respuesta
        PersonaRespuestDto response = mapper.toResponseDto(registrar);
        return ResponseEntity.ok(response);
    }
    /*
    Este metodo actualizar el registro por id, buscamos el registro primero y almacenamos en,
    el objeto existePersona, despues validamos y creamos un objeto del modelo para pasarle,
    todos los datos que le vamos actualizar, cramos un segundo objeto y buscamos el metodo,
    actualizar el resultado lo almacenamos en actualizado por ultimo le devolvemos la respuesta
    con el objeto actualizado y si no lo actualiza devuelve un notfound
     */
    //ACTUALIZAR: Antes recibía Persona, ahora recibe PersonaEditarDTO
    @PutMapping("/modificar/{id}")
    public ResponseEntity<PersonaRespuestDto> modificarPersona(@PathVariable Long id, @Valid @RequestBody PersonaEditarDto dto){
        /*
        Optional<Persona> existePersona = Optional.ofNullable(service.buscarRegistroPorId(id));
        if(existePersona.isPresent()){
            Persona personaActual = existePersona.get();
            personaActual.setNombre(persona.getNombre());
            personaActual.setApellidos(persona.getApellidos());
            personaActual.setDireccion(persona.getDireccion());
            personaActual.setCorreo(persona.getCorreo());
            personaActual.setTelefono(persona.getTelefono());

            Persona personaActualizada = service.actualizarRegistro(personaActual);
            return ResponseEntity.ok(personaActualizada);
        }else{
            return ResponseEntity.notFound().build();
        }
         */

        Optional<Persona> existePersona = Optional.ofNullable(service.buscarRegistroPorId(id));
        if(existePersona.isPresent()){
            // Aseguramos que el ID del DTO coincida con eñ de la URL
            dto.setId(id);
            // Convertir DTO -> Entidad
            Persona persona = mapper.toEntity(dto);
            //Actualiza (tu lógica original)
            Persona personaActualizada = service.actualizarRegistro(persona);
            // Convertir Entidad -> DTO Respuesta
            PersonaRespuestDto response = mapper.toResponseDto(personaActualizada);
            return ResponseEntity.ok(response);
        }else{
            return ResponseEntity.notFound().build();
        }

    }
    /*
    Este metodo se encarga de buscar el empleado por id, se crea el objeto y buscamos
    mediante el servicio para acceder el metodo que se encarga de buscar, almacenamos la respuesta
    en el objeti y por ultimo la devolvemos en el json
     */

    // BUSCAR POR ID: Antes devolvia Persona, ahora devuelve PersonaRespuestaDto
    @GetMapping("/listar/{id}")
    public ResponseEntity<PersonaRespuestDto> buscarPersonaPorId(@PathVariable Long id){
        Persona existePersona = service.buscarRegistroPorId(id);
        PersonaRespuestDto response = mapper.toResponseDto(existePersona);
        return ResponseEntity.ok(response);
    }
    // ELIMINAR: No cambia (no necesita DTO)
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminarPersonaPorId(@PathVariable Long id){
        if(id == null){
            return ResponseEntity.notFound().build();
        }else{
            service.eliminarRegistro(id);
            return ResponseEntity.ok().build();
        }
    }
    /*
    public void eliminarPersonaPorId(@PathVariable Long id){
        if(id == null){
            ResponseEntity.notFound().build();
        }else{
            service.eliminarRegistro(id);
        }
    }
     */

}
