package com.example.TiendaJuguetes.Services;

import com.example.TiendaJuguetes.Entities.DetallePedido;

import java.util.List;

public interface DetalleService {
    DetallePedido guardarDetallePedido(DetallePedido detallePedido);
    List<DetallePedido> buscarDetalleporId(int id);
}
