package com.almacen.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table(name = "compra_articulo")
@Data
public class CompraArticulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1, message = "La cantidad debe ser al menos 1")
    private Integer cantidad;

    @NotNull(message = "El valor unitario es obligatorio")
    @Min(value = 0, message = "El valor unitario no puede ser negativo")
    private Double valorUnitario;

    @NotNull(message = "El valor total es obligatorio")
    @Min(value = 0, message = "El valor no puede ser negativo")
    private Double valor;

    @ManyToOne
    @JoinColumn(name = "compra_id", nullable = false)
    @NotNull(message = "La compra es obligatoria")
    private Compra compra;

    @ManyToOne
    @JoinColumn(name = "articulo_id", nullable = false)
    @NotNull(message = "El artículo es obligatorio")
    private Articulo articulo;
}
