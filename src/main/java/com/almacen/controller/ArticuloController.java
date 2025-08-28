package com.almacen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.almacen.entity.Articulo;
import com.almacen.response.ApiResponse;
import com.almacen.service.ArticuloService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("articulos") 
public class ArticuloController {

    @Autowired
    private ArticuloService service;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> guardar(@Valid @RequestBody Articulo request, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        Articulo creado = service.guardar(request);
        return ResponseEntity.ok(new ApiResponse<>("Artículo creado correctamente.", HttpStatus.OK.value(), creado));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> listar() {
        List<Articulo> articulos = service.listar();
        if (articulos.isEmpty()) {
            return ResponseEntity.ok(new ApiResponse<>("No hay artículos registrados.", HttpStatus.OK.value(), null));
        }
        return ResponseEntity.ok(new ApiResponse<>("Lista de artículos.", HttpStatus.OK.value(), articulos));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> get(@PathVariable Long id) {
        Articulo articulo = service.get(id);
        if (articulo != null) {
            return ResponseEntity.ok(new ApiResponse<>("Artículo encontrado.", HttpStatus.OK.value(), articulo));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Artículo no encontrado.", HttpStatus.NOT_FOUND.value(), null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> actualizar(@PathVariable Long id,
                                                     @Valid @RequestBody Articulo request,
                                                     BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        Articulo actualizado = service.actualizar(id, request);
        if (actualizado != null) {
            return ResponseEntity.ok(new ApiResponse<>("Artículo actualizado correctamente.",
                    HttpStatus.OK.value(), actualizado));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Artículo no encontrado.", HttpStatus.NOT_FOUND.value(), null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> eliminar(@PathVariable Long id) {
        boolean eliminado = service.eliminar(id);
        if (eliminado) {
            return ResponseEntity.ok(new ApiResponse<>("Artículo eliminado correctamente.",
                    HttpStatus.OK.value(), null));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Artículo no encontrado.", HttpStatus.NOT_FOUND.value(), null));
    }
}
