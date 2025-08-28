package com.almacen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.almacen.entity.Venta;
import com.almacen.response.ApiResponse;
import com.almacen.service.VentaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("ventas")
public class VentaController {

    @Autowired
    private VentaService service;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> guardar(@Valid @RequestBody Venta request, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        Venta creada = service.guardar(request);
        return ResponseEntity.ok(new ApiResponse<>("Venta registrada correctamente.", HttpStatus.OK.value(), creada));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> listar() {
        List<Venta> ventas = service.listar();
        if (ventas.isEmpty()) {
            return ResponseEntity.ok(new ApiResponse<>("No hay ventas registradas.", HttpStatus.OK.value(), null));
        }
        return ResponseEntity.ok(new ApiResponse<>("Lista de ventas.", HttpStatus.OK.value(), ventas));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> get(@PathVariable Long id) {
        Venta venta = service.get(id);
        if (venta != null) {
            return ResponseEntity.ok(new ApiResponse<>("Venta encontrada.", HttpStatus.OK.value(), venta));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Venta no encontrada.", HttpStatus.NOT_FOUND.value(), null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> actualizar(@PathVariable Long id,
                                                     @Valid @RequestBody Venta request,
                                                     BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        Venta actualizada = service.actualizar(id, request);
        if (actualizada != null) {
            return ResponseEntity.ok(new ApiResponse<>("Venta actualizada correctamente.",
                    HttpStatus.OK.value(), actualizada));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Venta no encontrada.", HttpStatus.NOT_FOUND.value(), null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> eliminar(@PathVariable Long id) {
        boolean eliminado = service.eliminar(id);
        if (eliminado) {
            return ResponseEntity.ok(new ApiResponse<>("Venta eliminada correctamente.",
                    HttpStatus.OK.value(), null));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Venta no encontrada.", HttpStatus.NOT_FOUND.value(), null));
    }
}
