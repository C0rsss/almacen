package com.almacen.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.VentaArticulo;
import com.almacen.repository.VentaArticuloRepository;

@Service
public class VentaArticuloService {

    @Autowired
    private VentaArticuloRepository repository;

    public VentaArticulo guardar(VentaArticulo request) {
        VentaArticulo nuevo = new VentaArticulo();
        nuevo.setCantidad(request.getCantidad());
        nuevo.setValor(request.getValor());
        nuevo.setVenta(request.getVenta());
        nuevo.setArticulo(request.getArticulo());
        return repository.save(nuevo);
    }

    public List<VentaArticulo> listar() {
        return repository.findAll();
    }

    public VentaArticulo get(Long id) {
        return repository.findById(id).orElse(null);
    }

    public VentaArticulo actualizar(Long id, VentaArticulo request) {
        Optional<VentaArticulo> va = repository.findById(id);
        if (va.isPresent()) {
            VentaArticulo existente = va.get();
            existente.setCantidad(request.getCantidad());
            existente.setValor(request.getValor());
            existente.setVenta(request.getVenta());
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
