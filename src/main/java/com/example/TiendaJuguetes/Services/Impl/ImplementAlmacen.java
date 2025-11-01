package com.example.TiendaJuguetes.Services.Impl;

import com.example.TiendaJuguetes.Entities.Almacen;
import com.example.TiendaJuguetes.Repository.AlmacenRepository;
import com.example.TiendaJuguetes.Services.AlmacenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ImplementAlmacen implements AlmacenService {

    private final AlmacenRepository almacenRepository;

    @Override
    public List<Almacen> listAlmacenes() {
        return almacenRepository.findAll();
    }
}
