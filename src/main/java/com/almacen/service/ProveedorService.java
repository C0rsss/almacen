package com.almacen.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.Proveedor;
import com.almacen.repository.ProveedorRepository;

@Service
public class ProveedorService {

    @Autowired
    private ProveedorRepository repository;

    public Proveedor guardar(Proveedor request) {
        Proveedor nuevo = new Proveedor();
        nuevo.setNombre(request.getNombre());
        nuevo.setCorreo(request.getCorreo());
        nuevo.setTelefono(request.getTelefono());
        nuevo.setDireccion(request.getDireccion());
        return repository.save(nuevo);
    }

    public List<Proveedor> listar() {
        return repository.findAll();
    }

    public Proveedor get(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Proveedor actualizar(Long id, Proveedor request) {
        Optional<Proveedor> p = repository.findById(id);
        if (p.isPresent()) {
            Proveedor existente = p.get();
            existente.setNombre(request.getNombre());
            existente.setCorreo(request.getCorreo());
            existente.setTelefono(request.getTelefono());
            existente.setDireccion(request.getDireccion());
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
