package com.almacen.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.Compra;
import com.almacen.repository.CompraRepository;

@Service
public class CompraService {

    @Autowired
    private CompraRepository repository;

    public Compra guardar(Compra request) {
        Compra nueva = new Compra();
        nueva.setFecha(request.getFecha());
        nueva.setValor(request.getValor());
        nueva.setProveedor(request.getProveedor());
        nueva.setArticulos(request.getArticulos()); 
        return repository.save(nueva);
    }

    public List<Compra> listar() {
        return repository.findAll();
    }

    public Compra get(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Compra actualizar(Long id, Compra request) {
        Optional<Compra> c = repository.findById(id);

        if (c.isPresent()) {
            Compra existente = c.get();
            existente.setFecha(request.getFecha());
            existente.setValor(request.getValor());
            existente.setProveedor(request.getProveedor());
            existente.setArticulos(request.getArticulos());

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
