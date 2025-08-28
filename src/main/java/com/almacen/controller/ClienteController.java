package com.almacen.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.almacen.entity.Cliente;
import com.almacen.response.ApiResponse;
import com.almacen.service.ClienteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("Cliente")
public class ClienteController {

    @Autowired
    private ClienteService service;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> guardar(@Valid @RequestBody Cliente request, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        Cliente creado = service.guardar(request);
        return ResponseEntity.ok(new ApiResponse<>("Cliente creado correctamente.", HttpStatus.OK.value(), creado));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> listar() {
        List<Cliente> clientes = service.listar();
        if (clientes.isEmpty()) {
            return ResponseEntity.ok(new ApiResponse<>("No hay clientes creados.", HttpStatus.OK.value(), null));
        }
        return ResponseEntity.ok(new ApiResponse<>("Lista de clientes.", HttpStatus.OK.value(), clientes));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> get(@PathVariable Long id) {
        Cliente cliente = service.get(id);
        if (cliente != null) {
            return ResponseEntity.ok(new ApiResponse<>("Cliente encontrado.", HttpStatus.OK.value(), cliente));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Cliente no encontrado.", HttpStatus.NOT_FOUND.value(), null));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> actualizar(@PathVariable Long id,
                                                     @Valid @RequestBody Cliente request,
                                                     BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(bindingResult.getFieldError().getDefaultMessage(),
                            HttpStatus.BAD_REQUEST.value(), null));
        }
        Cliente actualizado = service.actualizar(id, request);
        if (actualizado != null) {
            return ResponseEntity.ok(new ApiResponse<>("Cliente actualizado correctamente.",
                    HttpStatus.OK.value(), actualizado));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Cliente no encontrado.", HttpStatus.NOT_FOUND.value(), null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> eliminar(@PathVariable Long id) {
        boolean eliminado = service.eliminar(id);
        if (eliminado) {
            return ResponseEntity.ok(new ApiResponse<>("Cliente eliminado correctamente.",
                    HttpStatus.OK.value(), null));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>("Cliente no encontrado.", HttpStatus.NOT_FOUND.value(), null));
    }
}
