package com.almacen.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.Categoria;
import com.almacen.repository.CategoriaRepository;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repository;

    public Categoria guardar(Categoria request) {
        return repository.save(request);
    }

    public List<Categoria> listar() {
        return repository.findAll();
    }

    public Categoria get(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Categoria actualizar(Long id, Categoria request) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setDescripcion(request.getDescripcion());
                    return repository.save(existente);
                })
                .orElse(null);
    }

    public boolean eliminar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}
