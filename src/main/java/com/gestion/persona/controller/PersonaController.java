package com.gestion.persona.controller;


import com.gestion.persona.model.Persona;
import com.gestion.persona.service.IPersonaService;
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

    /*
    Este metodo se encarga de listar todos los registros, se busca la lista mediante el servicio,
    y lo almacenamos en listar, por ultimo devolvemos la respuesta con todo el registro de datos
     */
    @GetMapping("/listar")
    public ResponseEntity<List<Persona>> mostarTodosLasPersonas(){
        List<Persona> listar = service.listarTodosLosRegistros();
        return ResponseEntity.ok(listar);
    }
    /*
    Este metodo se encarga de registrar un nuevo registro, creamos un objeto, accedemos al servicio,
    y busca el metodo crear para psarle el objeto persona y se almacena en registrar
    por ultimo le devolvemos el objeto registrar

     */
    @PostMapping("/registrar")
    public ResponseEntity<Persona> guardarNuevaPersona(@RequestBody Persona persona){
        Persona registrar = service.crearRegistro(persona);
        return ResponseEntity.ok(registrar);
    }
    /*
    Este metodo actualizar el registro por id, buscamos el registro primero y almacenamos en,
    el objeto existePersona, despues validamos y creamos un objeto del modelo para pasarle,
    todos los datos que le vamos actualizar, cramos un segundo objeto y buscamos el metodo,
    actualizar el resultado lo almacenamos en actualizado por ultimo le devolvemos la respuesta
    con el objeto actualizado y si no lo actualiza devuelve un notfound
     */
    @PutMapping("/modificar/{id}")
    public ResponseEntity<Persona> modificarPersona(@PathVariable Long id, @RequestBody Persona persona){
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
    }
    /*
    Este metodo se encarga de buscar el empleado por id, se crea el objeto y buscamos
    mediante el servicio para acceder el metodo que se encarga de buscar, almacenamos la respuesta
    en el objeti y por ultimo la devolvemos en el json
     */
    @GetMapping("/listar/{id}")
    public ResponseEntity<Persona> buscarPersonaPorId(@PathVariable Long id){
        Persona existePersona = service.buscarRegistroPorId(id);
        return ResponseEntity.ok(existePersona);
    }
    @DeleteMapping("/eliminar/{id}")
    public void eliminarPersonaPorId(@PathVariable Long id){
        if(id == null){
            ResponseEntity.notFound().build();
        }else{
            service.eliminarRegistro(id);
        }
    }
}
