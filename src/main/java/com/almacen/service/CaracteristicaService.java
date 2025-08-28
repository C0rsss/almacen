package com.almacen.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.Caracteristica;
import com.almacen.repository.CaracteristicaRepository;

@Service
public class CaracteristicaService {

    @Autowired
    private CaracteristicaRepository repository;

    public Caracteristica guardar(Caracteristica request) {
        Caracteristica nueva = new Caracteristica();
        nueva.setDescripcion(request.getDescripcion());
        return repository.save(nueva);
    }

    public List<Caracteristica> listar() {
        return repository.findAll();
    }

    public Caracteristica get(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Caracteristica actualizar(Long id, Caracteristica request) {
        Optional<Caracteristica> c = repository.findById(id);

        if (c.isPresent()) {
            Caracteristica existente = c.get();
            existente.setDescripcion(request.getDescripcion());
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
