package com.almacen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.almacen.entity.VentaArticulo;
import com.almacen.response.ApiResponse;
import com.almacen.service.VentaArticuloService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("venta-articulos")
public class VentaArticuloController {

    @Autowired
    private VentaArticuloService service;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> guardar(@Valid @RequestBody VentaArticulo request, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        VentaArticulo creado = service.guardar(request);
        return ResponseEntity.ok(new ApiResponse<>("Venta-Articulo creado correctamente.", HttpStatus.OK.value(), creado));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> listar() {
        List<VentaArticulo> lista = service.listar();
        if (lista.isEmpty()) {
            return ResponseEntity.ok(new ApiResponse<>("No hay Venta-Articulos registrados.", HttpStatus.OK.value(), null));
        }
        return ResponseEntity.ok(new ApiResponse<>("Lista de Venta-Articulos.", HttpStatus.OK.value(), lista));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> get(@PathVariable Long id) {
        VentaArticulo va = service.get(id);
        if (va != null) {
            return ResponseEntity.ok(new ApiResponse<>("Venta-Articulo encontrado.", HttpStatus.OK.value(), va));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Venta-Articulo no encontrado.", HttpStatus.NOT_FOUND.value(), null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> actualizar(@PathVariable Long id,
                                                     @Valid @RequestBody VentaArticulo request,
                                                     BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        VentaArticulo actualizado = service.actualizar(id, request);
        if (actualizado != null) {
            return ResponseEntity.ok(new ApiResponse<>("Venta-Articulo actualizado correctamente.",
                    HttpStatus.OK.value(), actualizado));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Venta-Articulo no encontrado.", HttpStatus.NOT_FOUND.value(), null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> eliminar(@PathVariable Long id) {
        boolean eliminado = service.eliminar(id);
        if (eliminado) {
            return ResponseEntity.ok(new ApiResponse<>("Venta-Articulo eliminado correctamente.",
                    HttpStatus.OK.value(), null));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Venta-Articulo no encontrado.", HttpStatus.NOT_FOUND.value(), null));
    }
}
