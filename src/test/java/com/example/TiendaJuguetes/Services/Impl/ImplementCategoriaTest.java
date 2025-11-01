package com.example.TiendaJuguetes.Services.Impl;

import com.example.TiendaJuguetes.Entities.Almacen;
import com.example.TiendaJuguetes.Entities.Categoria;
import com.example.TiendaJuguetes.Repository.AlmacenRepository;
import com.example.TiendaJuguetes.Repository.CategoriaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ImplementCategoriaTest {

    @Mock
    private Categoria categoria;

    @Mock
    private CategoriaRepository categoriaRepository;

    @InjectMocks
    private ImplementCategoria implementCategoria;


    @Test
    void listCategoria() {
        Almacen almacen1 = new Almacen(1,"Almacen 1",null);
        Almacen almacen2 = new Almacen(2,"Almacen 2",null);

        Categoria categoria1 = new Categoria(1,"Mujer",0,null,almacen1);
        Categoria categoria2 = new Categoria(2,"Varon",0,null,almacen2);

        List<Categoria> categoriaList = Arrays.asList(categoria1,categoria2);

        when(categoriaRepository.findAll()).thenReturn(categoriaList);

        List<Categoria> resultado = implementCategoria.listCategoria();

        assertEquals(2, resultado.size());
        assertEquals("Mujer", resultado.get(0).getNombreCategoria());
        assertEquals("Varon", resultado.get(1).getNombreCategoria());
    }

}