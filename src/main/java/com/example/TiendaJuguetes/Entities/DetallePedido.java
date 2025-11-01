package com.example.TiendaJuguetes.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "detalle_pedido")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DetallePedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Producto productoSeleccionado;
    private float precioproducto;
    private int cantidad;
    @ManyToOne
    @JoinColumn(name = "pedido_id")
    private Pedidos pedido;
}
