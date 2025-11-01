package com.example.TiendaJuguetes.Services.Impl;

import com.example.TiendaJuguetes.Entities.Categoria;
import com.example.TiendaJuguetes.Repository.CategoriaRepository;
import com.example.TiendaJuguetes.Services.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ImplementCategoria implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    @Override
    public List<Categoria> listCategoria() {
        return categoriaRepository.findAll();
    }
}
