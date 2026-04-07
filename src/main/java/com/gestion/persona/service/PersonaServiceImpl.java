package com.gestion.persona.service;

import com.gestion.persona.model.Persona;
import com.gestion.persona.repository.IPersonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonaServiceImpl implements IPersonaService{

    @Autowired
    private IPersonaRepository repository;


    @Override
    public List<Persona> listarTodosLosRegistros() {
        return repository.findAll();
    }

    @Override
    public Persona crearRegistro(Persona persona) {
        return repository.save(persona);
    }

    @Override
    public Persona buscarRegistroPorId(Long id) {
        return repository.findById(id).get();
    }

    @Override
    public Persona actualizarRegistro(Persona persona) {
        return repository.save(persona);
    }

    @Override
    public void eliminarRegistro(Long id) {
        repository.deleteById(id);
    }
}
