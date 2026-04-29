package com.abel.gestor_gastos.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "categoria")
@Data
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria")
    private Long idCategoria;

    private String nombre;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @Column(name = "es_personalizada", nullable = false)
    private boolean esPersonalizada = false;

    // relación inversa: una categoria puede tener muchos gastos
    @OneToMany(mappedBy = "categoria")
    @JsonIgnore
    private List<Gasto> gastos;
}
