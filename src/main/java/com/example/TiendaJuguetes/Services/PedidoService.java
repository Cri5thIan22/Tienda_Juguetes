package com.example.TiendaJuguetes.Services;

import com.example.TiendaJuguetes.Entities.Cliente;
import com.example.TiendaJuguetes.Entities.Pedidos;

import java.util.List;

public interface PedidoService {
    Pedidos generarPedido(Pedidos pedidos);
    List<Pedidos> pedidosCliente(Cliente cliente);
    List<Pedidos> listPedidos();
}
