package com.almacen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.almacen.entity.ArticuloCaracteristica;
import com.almacen.response.ApiResponse;
import com.almacen.service.ArticuloCaracteristicaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("articulo-caracteristicas")
public class ArticuloCaracteristicaController {

    @Autowired
    private ArticuloCaracteristicaService service;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> guardar(@Valid @RequestBody ArticuloCaracteristica request, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        ArticuloCaracteristica creada = service.guardar(request);
        return ResponseEntity.ok(new ApiResponse<>("Artículo-Característica creada correctamente.", HttpStatus.OK.value(), creada));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> listar() {
        List<ArticuloCaracteristica> lista = service.listar();
        if (lista.isEmpty()) {
            return ResponseEntity.ok(new ApiResponse<>("No hay relaciones artículo-característica registradas.", HttpStatus.OK.value(), null));
        }
        return ResponseEntity.ok(new ApiResponse<>("Lista de Artículo-Característica.", HttpStatus.OK.value(), lista));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> get(@PathVariable Long id) {
        ArticuloCaracteristica ac = service.get(id);
        if (ac != null) {
            return ResponseEntity.ok(new ApiResponse<>("Artículo-Característica encontrada.", HttpStatus.OK.value(), ac));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Artículo-Característica no encontrada.", HttpStatus.NOT_FOUND.value(), null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> actualizar(@PathVariable Long id,
                                                     @Valid @RequestBody ArticuloCaracteristica request,
                                                     BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        ArticuloCaracteristica actualizada = service.actualizar(id, request);
        if (actualizada != null) {
            return ResponseEntity.ok(new ApiResponse<>("Artículo-Característica actualizada correctamente.",
                    HttpStatus.OK.value(), actualizada));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Artículo-Característica no encontrada.", HttpStatus.NOT_FOUND.value(), null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> eliminar(@PathVariable Long id) {
        boolean eliminado = service.eliminar(id);
        if (eliminado) {
            return ResponseEntity.ok(new ApiResponse<>("Artículo-Característica eliminada correctamente.",
                    HttpStatus.OK.value(), null));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Artículo-Característica no encontrada.", HttpStatus.NOT_FOUND.value(), null));
    }
}
