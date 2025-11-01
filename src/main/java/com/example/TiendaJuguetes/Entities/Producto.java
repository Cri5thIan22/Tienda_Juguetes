package com.example.TiendaJuguetes.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "Productos")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String codigo;
    private String producto;
    private float precio;
    private int stock;
    private String foto;
    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;
}
