package com.example.TiendaJuguetes.Repository;

import com.example.TiendaJuguetes.Entities.Categoria;
import com.example.TiendaJuguetes.Entities.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto,Integer> {
    Optional<Producto> findByProducto(String nombre);
    int countByCategoria(Categoria categoria);
}
