package com.almacen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.almacen.entity.Compra;
import com.almacen.response.ApiResponse;
import com.almacen.service.CompraService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("compras")
public class CompraController {

    @Autowired
    private CompraService service;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> guardar(@Valid @RequestBody Compra request, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        Compra creada = service.guardar(request);
        return ResponseEntity.ok(new ApiResponse<>("Compra registrada correctamente.", HttpStatus.OK.value(), creada));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> listar() {
        List<Compra> compras = service.listar();
        if (compras.isEmpty()) {
            return ResponseEntity.ok(new ApiResponse<>("No hay compras registradas.", HttpStatus.OK.value(), null));
        }
        return ResponseEntity.ok(new ApiResponse<>("Lista de compras.", HttpStatus.OK.value(), compras));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> get(@PathVariable Long id) {
        Compra compra = service.get(id);
        if (compra != null) {
            return ResponseEntity.ok(new ApiResponse<>("Compra encontrada.", HttpStatus.OK.value(), compra));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Compra no encontrada.", HttpStatus.NOT_FOUND.value(), null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> actualizar(@PathVariable Long id,
                                                     @Valid @RequestBody Compra request,
                                                     BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        Compra actualizada = service.actualizar(id, request);
        if (actualizada != null) {
            return ResponseEntity.ok(new ApiResponse<>("Compra actualizada correctamente.",
                    HttpStatus.OK.value(), actualizada));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Compra no encontrada.", HttpStatus.NOT_FOUND.value(), null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> eliminar(@PathVariable Long id) {
        boolean eliminado = service.eliminar(id);
        if (eliminado) {
            return ResponseEntity.ok(new ApiResponse<>("Compra eliminada correctamente.",
                    HttpStatus.OK.value(), null));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Compra no encontrada.", HttpStatus.NOT_FOUND.value(), null));
    }
}
