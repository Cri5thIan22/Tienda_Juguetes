package com.example.TiendaJuguetes.Repository;

import com.example.TiendaJuguetes.Entities.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoriaRepository extends JpaRepository<Categoria,Integer> {
    Optional<Categoria> findByNombreCategoria(String nombreCategoria);
}
