package com.example.TiendaJuguetes.Services.Impl;

import com.example.TiendaJuguetes.Entities.DetallePedido;
import com.example.TiendaJuguetes.Entities.Pedidos;
import com.example.TiendaJuguetes.Repository.DetalleRepository;
import com.example.TiendaJuguetes.Repository.PedidoRepository;
import com.example.TiendaJuguetes.Services.DetalleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ImplementDetalle implements DetalleService {
    private final DetalleRepository detalleRepository;
    private final PedidoRepository pedidoRepository;

    @Override
    public DetallePedido guardarDetallePedido(DetallePedido detallePedido) {
        return detalleRepository.save(detallePedido);
    }

    @Override
    public List<DetallePedido> buscarDetalleporId(int id) {
        Pedidos pedidos = pedidoRepository.findById(id).orElseThrow();
        return detalleRepository.findByPedido(pedidos);
    }
}
