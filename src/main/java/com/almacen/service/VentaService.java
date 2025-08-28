package com.almacen.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.almacen.entity.Venta;
import com.almacen.repository.VentaRepository;

@Service
public class VentaService {

    @Autowired
    private VentaRepository repository;

    public Venta guardar(Venta request) {
        Venta nueva = new Venta();
        nueva.setFecha(request.getFecha());
        nueva.setValor(request.getValor());
        nueva.setCliente(request.getCliente());
        nueva.setArticulos(request.getArticulos());

        return repository.save(nueva);
    }

    public List<Venta> listar() {
        return repository.findAll();
    }

    public Venta get(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Venta actualizar(Long id, Venta request) {
        Optional<Venta> v = repository.findById(id);

        if (v.isPresent()) {
            Venta existente = v.get();
            existente.setFecha(request.getFecha());
            existente.setValor(request.getValor());
            existente.setCliente(request.getCliente());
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
