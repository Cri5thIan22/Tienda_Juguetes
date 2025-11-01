package com.example.TiendaJuguetes.Services.Impl;

import com.example.TiendaJuguetes.Codigo.Codigo;
import com.example.TiendaJuguetes.Entities.*;
import com.example.TiendaJuguetes.Repository.ClienteRepository;
import com.example.TiendaJuguetes.Repository.PedidoRepository;
import com.example.TiendaJuguetes.Repository.ProductoRepository;
import com.example.TiendaJuguetes.Request.PedidoRequest;
import com.example.TiendaJuguetes.Services.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ImplementPedido implements PedidoService {

    private Codigo codigo;
    private final ClienteRepository clienteRepository;
    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;

    @Override
    public Pedidos generarPedido(Pedidos pedidos) {

        return pedidoRepository.save(pedidos);
    }

    @Override
    public List<Pedidos> pedidosCliente(Cliente cliente) {
        return pedidoRepository.findByCliente(cliente);
    }

    @Override
    public List<Pedidos> listPedidos() {
        return pedidoRepository.findAll();
    }

}
