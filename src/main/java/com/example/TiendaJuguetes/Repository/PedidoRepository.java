package com.example.TiendaJuguetes.Repository;

import com.example.TiendaJuguetes.Entities.Cliente;
import com.example.TiendaJuguetes.Entities.Pedidos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedidos, Integer> {
    List<Pedidos> findByCliente(Cliente cliente);
}
