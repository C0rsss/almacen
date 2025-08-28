package com.almacen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.almacen.entity.CompraArticulo;
import com.almacen.response.ApiResponse;
import com.almacen.service.CompraArticuloService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("compra-articulos")
public class CompraArticuloController {

    @Autowired
    private CompraArticuloService service;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> guardar(@Valid @RequestBody CompraArticulo request, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        CompraArticulo creado = service.guardar(request);
        return ResponseEntity.ok(new ApiResponse<>("Compra-Articulo creado correctamente.", HttpStatus.OK.value(), creado));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> listar() {
        List<CompraArticulo> lista = service.listar();
        if (lista.isEmpty()) {
            return ResponseEntity.ok(new ApiResponse<>("No hay Compra-Articulos registrados.", HttpStatus.OK.value(), null));
        }
        return ResponseEntity.ok(new ApiResponse<>("Lista de Compra-Articulos.", HttpStatus.OK.value(), lista));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> get(@PathVariable Long id) {
        CompraArticulo ca = service.get(id);
        if (ca != null) {
            return ResponseEntity.ok(new ApiResponse<>("Compra-Articulo encontrado.", HttpStatus.OK.value(), ca));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Compra-Articulo no encontrado.", HttpStatus.NOT_FOUND.value(), null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> actualizar(@PathVariable Long id,
                                                     @Valid @RequestBody CompraArticulo request,
                                                     BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        CompraArticulo actualizado = service.actualizar(id, request);
        if (actualizado != null) {
            return ResponseEntity.ok(new ApiResponse<>("Compra-Articulo actualizado correctamente.",
                    HttpStatus.OK.value(), actualizado));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Compra-Articulo no encontrado.", HttpStatus.NOT_FOUND.value(), null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> eliminar(@PathVariable Long id) {
        boolean eliminado = service.eliminar(id);
        if (eliminado) {
            return ResponseEntity.ok(new ApiResponse<>("Compra-Articulo eliminado correctamente.",
                    HttpStatus.OK.value(), null));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Compra-Articulo no encontrado.", HttpStatus.NOT_FOUND.value(), null));
    }
}
