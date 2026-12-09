package com.example.resourcehub.services;

import com.example.resourcehub.models.Recurso;
import com.example.resourcehub.repository.RecursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecursoService {

    @Autowired
    RecursoRepository recursoRepository;

    public List<Recurso> obtenerTodos() {
        return recursoRepository.findAll();
    }

    public Optional<Recurso> obtenePorId(Long id) {
        return recursoRepository.findById(id);
    }

    public Recurso crearRecurso(Recurso recurso) {
        //Aqui podria agregar una validacion de negocio
        return recursoRepository.save(recurso);
    }

    //PUT -> Actualizen el objecto completo
    //PATCH -> Actualizacion Parcial

    public Optional<Recurso> actualizarCompleto(Long id, Recurso recursoActualizado) {
        return recursoRepository.findById(id).map(recursoExistente -> {
            //ACTUALIZAR EL OBJECTO COMPLETO
            recursoExistente.setTipo(recursoActualizado.getTitulo());
            recursoExistente.setUrl(recursoActualizado.getUrl());
            recursoExistente.setTipo(recursoActualizado.getTipo());
            recursoExistente.setCategoria(recursoActualizado.getCategoria());
            return recursoRepository.save(recursoExistente);
        });
    }

    public Optional<Recurso> actualizarParcial(Long id, Recurso recursoActualizado) {
        return recursoRepository.findById(id).map(recursoExistente -> {
            //SOLO ACTUALIZAR LOS CAMPOS QUE NO VIENEN NULOS
            if (recursoActualizado.getTitulo() != null) recursoExistente.setTitulo(recursoActualizado.getTitulo());
            if (recursoActualizado.getUrl() != null) recursoExistente.setUrl(recursoActualizado.getTitulo());
            if (recursoActualizado.getTipo() != null) recursoExistente.setTipo(recursoActualizado.getTitulo());
            if (recursoActualizado.getCategoria() != null) recursoExistente.setCategoria(recursoActualizado.getTitulo());
            return recursoRepository.save(recursoExistente);
        });
    }

    public boolean eliminarRecurso(Long id) {
        return recursoRepository.deleteById(id);
    }
}

