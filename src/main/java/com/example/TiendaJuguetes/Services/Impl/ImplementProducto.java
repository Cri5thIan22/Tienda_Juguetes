package com.example.TiendaJuguetes.Services.Impl;

import com.example.TiendaJuguetes.Codigo.Codigo;
import com.example.TiendaJuguetes.Entities.Producto;
import com.example.TiendaJuguetes.Repository.AlmacenRepository;
import com.example.TiendaJuguetes.Repository.CategoriaRepository;
import com.example.TiendaJuguetes.Repository.ProductoRepository;
import com.example.TiendaJuguetes.Services.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ImplementProducto implements ProductoService {

    private final ProductoRepository productoRepository;
    private final UploadImages uploadImages;
    private final CategoriaRepository categoriaRepository;
    private final AlmacenRepository almacenRepository;
    private Codigo codigo;

    @Override
    public Producto buscarProducto(int id) {
        Optional<Producto> productoBuscar = productoRepository.findById(id);
        if (productoBuscar.isPresent()) {
            return productoBuscar.get();
        } else {
            throw new NoSuchElementException("Producto con ID " + id + " no encontrado.");
        }
    }

    @Override
    public List<Producto> listProductos() {
        return productoRepository.findAll();
    }

}
