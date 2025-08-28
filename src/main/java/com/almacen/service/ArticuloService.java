package com.almacen.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.Articulo;
import com.almacen.repository.ArticuloRepository;

@Service
public class ArticuloService {

    @Autowired
    private ArticuloRepository repository;

    public Articulo guardar(Articulo request) {
        Articulo nuevo = new Articulo();
        nuevo.setNombre(request.getNombre());
        nuevo.setDescripcion(request.getDescripcion());
        nuevo.setCantidad(request.getCantidad());
        nuevo.setEstado(request.getEstado());
        nuevo.setCategoria(request.getCategoria());

        return repository.save(nuevo);
    }

    public List<Articulo> listar() {
        return repository.findAll();
    }

    public Articulo get(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Articulo actualizar(Long id, Articulo request) {
        Optional<Articulo> a = repository.findById(id);

        if (a.isPresent()) {
            Articulo existente = a.get();
            existente.setNombre(request.getNombre());
            existente.setDescripcion(request.getDescripcion());
            existente.setCantidad(request.getCantidad());
            existente.setEstado(request.getEstado());
            existente.setCategoria(request.getCategoria());

            return repository.save(existente);
        } else {
            return null;
        }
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
