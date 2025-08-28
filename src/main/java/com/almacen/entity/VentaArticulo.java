package com.almacen.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table(name = "venta_articulo")
@Data
public class VentaArticulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1, message = "La cantidad debe ser al menos 1")
    private Integer cantidad;

    @NotNull(message = "El valor total es obligatorio")
    @Min(value = 0, message = "El valor no puede ser negativo")
    private Double valor;

    @ManyToOne
    @JoinColumn(name = "venta_id", nullable = false)
    @NotNull(message = "La venta es obligatoria")
    private Venta venta;

    @ManyToOne
    @JoinColumn(name = "articulo_id", nullable = false)
    @NotNull(message = "El artículo es obligatorio")
    private Articulo articulo;
}
