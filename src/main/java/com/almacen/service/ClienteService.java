package com.almacen.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.Cliente;
import com.almacen.repository.ClienteRepository;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repository;

    public Cliente guardar(Cliente request) {
        Cliente nuevo = new Cliente();
        nuevo.setNombre(request.getNombre());
        nuevo.setCorreo(request.getCorreo());
        nuevo.setTelefono(request.getTelefono());
        nuevo.setDireccion(request.getDireccion());
        return repository.save(nuevo);
    }

    public List<Cliente> listar() {
        return repository.findAll();
    }

    public Cliente get(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Cliente actualizar(Long id, Cliente request) {
        Optional<Cliente> f = repository.findById(id);
        if (f.isPresent()) {
            Cliente existente = f.get();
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
