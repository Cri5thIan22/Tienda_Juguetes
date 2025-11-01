package com.example.TiendaJuguetes.Repository;

import com.example.TiendaJuguetes.Entities.DetallePedido;
import com.example.TiendaJuguetes.Entities.Pedidos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DetalleRepository extends JpaRepository<DetallePedido, Integer> {
    List<DetallePedido> findByPedido(Pedidos pedidos);
}
