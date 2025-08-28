package com.almacen.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.ArticuloCaracteristica;
import com.almacen.repository.ArticuloCaracteristicaRepository;

@Service
public class ArticuloCaracteristicaService {

    @Autowired
    private ArticuloCaracteristicaRepository repository;

    // Crear
    public ArticuloCaracteristica guardar(ArticuloCaracteristica request) {
        ArticuloCaracteristica nueva = new ArticuloCaracteristica();
        nueva.setValor(request.getValor());
        nueva.setArticulo(request.getArticulo());
        nueva.setCaracteristica(request.getCaracteristica());

        return repository.save(nueva);
    }

    // Listar
    public List<ArticuloCaracteristica> listar() {
        return repository.findAll();
    }

    // Buscar por ID
    public ArticuloCaracteristica get(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Actualizar
    public ArticuloCaracteristica actualizar(Long id, ArticuloCaracteristica request) {
        Optional<ArticuloCaracteristica> ac = repository.findById(id);

        if (ac.isPresent()) {
            ArticuloCaracteristica existente = ac.get();
            existente.setValor(request.getValor());
            existente.setArticulo(request.getArticulo());
            existente.setCaracteristica(request.getCaracteristica());
            return repository.save(existente);
        } else {
            return null;
        }
    }

    // Eliminar
    public boolean eliminar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}
