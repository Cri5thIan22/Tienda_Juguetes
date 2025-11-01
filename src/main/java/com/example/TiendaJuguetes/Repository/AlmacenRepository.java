package com.example.TiendaJuguetes.Repository;

import com.example.TiendaJuguetes.Entities.Almacen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AlmacenRepository extends JpaRepository<Almacen, Integer> {
    Optional<Almacen> findByNombreAlmacen(String nombreAlmacen);
}
