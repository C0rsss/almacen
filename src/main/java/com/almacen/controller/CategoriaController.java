package com.almacen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.almacen.entity.Categoria;
import com.almacen.response.ApiResponse;
import com.almacen.service.CategoriaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("Categoria")
public class CategoriaController {

    @Autowired
    private CategoriaService service;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> guardar(@Valid @RequestBody Categoria request, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        Categoria creada = service.guardar(request);
        return ResponseEntity.ok(new ApiResponse<>("Categoría creada correctamente.", HttpStatus.OK.value(), creada));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> listar() {
        List<Categoria> categorias = service.listar();
        if (categorias.isEmpty()) {
            return ResponseEntity.ok(new ApiResponse<>("No hay categorías creadas.", HttpStatus.OK.value(), null));
        }
        return ResponseEntity.ok(new ApiResponse<>("Lista de categorías.", HttpStatus.OK.value(), categorias));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> get(@PathVariable Long id) {
        Categoria categoria = service.get(id);
        if (categoria != null) {
            return ResponseEntity.ok(new ApiResponse<>("Categoría encontrada.", HttpStatus.OK.value(), categoria));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Categoría no encontrada.", HttpStatus.NOT_FOUND.value(), null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> actualizar(@PathVariable Long id,
                                                     @Valid @RequestBody Categoria request,
                                                     BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        Categoria actualizada = service.actualizar(id, request);
        if (actualizada != null) {
            return ResponseEntity.ok(new ApiResponse<>("Categoría actualizada correctamente.",
                    HttpStatus.OK.value(), actualizada));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Categoría no encontrada.", HttpStatus.NOT_FOUND.value(), null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> eliminar(@PathVariable Long id) {
        boolean eliminado = service.eliminar(id);
        if (eliminado) {
            return ResponseEntity.ok(new ApiResponse<>("Categoría eliminada correctamente.",
                    HttpStatus.OK.value(), null));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Categoría no encontrada.", HttpStatus.NOT_FOUND.value(), null));
    }
}
