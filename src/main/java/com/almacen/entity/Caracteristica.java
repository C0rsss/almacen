package com.almacen.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "caracteristica")
@Data
public class Caracteristica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La descripción de la característica es obligatoria")
    @Size(min = 2, max = 100, message = "La descripción debe tener entre 2 y 100 caracteres")
    private String descripcion;

    @OneToMany(mappedBy = "caracteristica", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ArticuloCaracteristica> articulos;
}
