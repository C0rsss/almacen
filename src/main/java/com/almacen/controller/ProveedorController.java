package com.almacen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.almacen.entity.Proveedor;
import com.almacen.response.ApiResponse;
import com.almacen.service.ProveedorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("Proveedor")
public class ProveedorController {

    @Autowired
    private ProveedorService service;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> guardar(@Valid @RequestBody Proveedor request, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        Proveedor creado = service.guardar(request);
        return ResponseEntity.ok(new ApiResponse<>("Proveedor creado correctamente.", HttpStatus.OK.value(), creado));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> listar() {
        List<Proveedor> proveedores = service.listar();
        if (proveedores.isEmpty()) {
            return ResponseEntity.ok(new ApiResponse<>("No hay proveedores creados.", HttpStatus.OK.value(), null));
        }
        return ResponseEntity.ok(new ApiResponse<>("Lista de proveedores.", HttpStatus.OK.value(), proveedores));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> get(@PathVariable Long id) {
        Proveedor proveedor = service.get(id);
        if (proveedor != null) {
            return ResponseEntity.ok(new ApiResponse<>("Proveedor encontrado.", HttpStatus.OK.value(), proveedor));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Proveedor no encontrado.", HttpStatus.NOT_FOUND.value(), null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> actualizar(@PathVariable Long id,
                                                     @Valid @RequestBody Proveedor request,
                                                     BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        Proveedor actualizado = service.actualizar(id, request);
        if (actualizado != null) {
            return ResponseEntity.ok(new ApiResponse<>("Proveedor actualizado correctamente.",
                    HttpStatus.OK.value(), actualizado));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Proveedor no encontrado.", HttpStatus.NOT_FOUND.value(), null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> eliminar(@PathVariable Long id) {
        boolean eliminado = service.eliminar(id);
        if (eliminado) {
            return ResponseEntity.ok(new ApiResponse<>("Proveedor eliminado correctamente.",
                    HttpStatus.OK.value(), null));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Proveedor no encontrado.", HttpStatus.NOT_FOUND.value(), null));
    }
}
