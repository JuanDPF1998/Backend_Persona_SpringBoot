package com.gestion.persona.service;

import com.gestion.persona.model.Persona;

import java.util.List;

public interface IPersonaService {
    public List<Persona> listarTodosLosRegistros();
    public Persona crearRegistro(Persona persona);
    public Persona buscarRegistroPorId(Long id);
    public Persona actualizarRegistro(Persona persona);
    public void eliminarRegistro(Long id);

}
