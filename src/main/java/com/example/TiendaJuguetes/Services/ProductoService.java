package com.example.TiendaJuguetes.Services;

import com.example.TiendaJuguetes.Entities.Producto;

import java.util.List;

public interface ProductoService {
    Producto buscarProducto(int id);
    List<Producto> listProductos();
}
