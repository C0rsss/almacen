package com.almacen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.almacen.entity.Caracteristica;
import com.almacen.response.ApiResponse;
import com.almacen.service.CaracteristicaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("caracteristicas")
public class CaracteristicaController {

    @Autowired
    private CaracteristicaService service;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> guardar(@Valid @RequestBody Caracteristica request, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        Caracteristica creada = service.guardar(request);
        return ResponseEntity.ok(new ApiResponse<>("Característica creada correctamente.", HttpStatus.OK.value(), creada));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> listar() {
        List<Caracteristica> caracteristicas = service.listar();
        if (caracteristicas.isEmpty()) {
            return ResponseEntity.ok(new ApiResponse<>("No hay características registradas.", HttpStatus.OK.value(), null));
        }
        return ResponseEntity.ok(new ApiResponse<>("Lista de características.", HttpStatus.OK.value(), caracteristicas));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> get(@PathVariable Long id) {
        Caracteristica caracteristica = service.get(id);
        if (caracteristica != null) {
            return ResponseEntity.ok(new ApiResponse<>("Característica encontrada.", HttpStatus.OK.value(), caracteristica));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Característica no encontrada.", HttpStatus.NOT_FOUND.value(), null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> actualizar(@PathVariable Long id,
                                                     @Valid @RequestBody Caracteristica request,
                                                     BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        Caracteristica actualizada = service.actualizar(id, request);
        if (actualizada != null) {
            return ResponseEntity.ok(new ApiResponse<>("Característica actualizada correctamente.",
                    HttpStatus.OK.value(), actualizada));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Característica no encontrada.", HttpStatus.NOT_FOUND.value(), null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> eliminar(@PathVariable Long id) {
        boolean eliminado = service.eliminar(id);
        if (eliminado) {
            return ResponseEntity.ok(new ApiResponse<>("Característica eliminada correctamente.",
                    HttpStatus.OK.value(), null));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Característica no encontrada.", HttpStatus.NOT_FOUND.value(), null));
    }
}
