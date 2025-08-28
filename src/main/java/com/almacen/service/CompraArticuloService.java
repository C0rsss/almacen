package com.almacen.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.CompraArticulo;
import com.almacen.repository.CompraArticuloRepository;

@Service
public class CompraArticuloService {

    @Autowired
    private CompraArticuloRepository repository;

    public CompraArticulo guardar(CompraArticulo request) {
        CompraArticulo nuevo = new CompraArticulo();
        nuevo.setCantidad(request.getCantidad());
        nuevo.setValorUnitario(request.getValorUnitario());
        nuevo.setValor(request.getValor());
        nuevo.setCompra(request.getCompra());
        nuevo.setArticulo(request.getArticulo());
        return repository.save(nuevo);
    }

    public List<CompraArticulo> listar() {
        return repository.findAll();
    }

    public CompraArticulo get(Long id) {
        return repository.findById(id).orElse(null);
    }

    public CompraArticulo actualizar(Long id, CompraArticulo request) {
        Optional<CompraArticulo> ca = repository.findById(id);
        if (ca.isPresent()) {
            CompraArticulo existente = ca.get();
            existente.setCantidad(request.getCantidad());
            existente.setValorUnitario(request.getValorUnitario());
            existente.setValor(request.getValor());
            existente.setCompra(request.getCompra());
            existente.setArticulo(request.getArticulo());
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
