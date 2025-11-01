package com.example.TiendaJuguetes.Services.Impl;

import com.example.TiendaJuguetes.Entities.Almacen;
import com.example.TiendaJuguetes.Entities.Categoria;
import com.example.TiendaJuguetes.Entities.Producto;
import com.example.TiendaJuguetes.Repository.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ImplementProductoTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ImplementProducto implementProducto;

    @Test
    void buscarProducto() {
        Almacen almacen1 = new Almacen(1,"Almacen 1",null);
        Categoria categoria1 = new Categoria(1,"Mujer",0,null,almacen1);
        Producto producto1 = new Producto(1,"#PPP","Muñeca",28,5,"muñeca.png",categoria1);
        int id = producto1.getId();

        when(productoRepository.findById(id)).thenReturn(Optional.of(producto1));

        Producto producto = implementProducto.buscarProducto(id);

        assertNotNull(producto);
        assertEquals(producto1.getId(), producto.getId());
        assertEquals(producto1.getProducto(), producto.getProducto());
    }

    @Test
    void buscarProducto_noExistente_Excepcion() {
        int id = 99;

        when(productoRepository.findById(id)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            implementProducto.buscarProducto(id);
        });

        assertEquals("Producto no encontrado", exception.getMessage());
    }

    @Test
    void listProductos() {
        Almacen almacen1 = new Almacen(1,"Almacen 1",null);
        Almacen almacen2 = new Almacen(2,"Almacen 2",null);

        Categoria categoria1 = new Categoria(1,"Mujer",0,null,almacen1);
        Categoria categoria2 = new Categoria(2,"Varon",0,null,almacen2);

        Producto producto1 = new Producto(1,"#PPP","Muñeca",28,5,"muñeca.png",categoria1);
        Producto producto2 = new Producto(2,"#FFF","Carro",25,5,"carro.png", categoria2);

        List<Producto> productoList = Arrays.asList(producto1,producto2);

        when(productoRepository.findAll()).thenReturn(productoList);

        List<Producto> resultado = implementProducto.listProductos();

        assertEquals(2, resultado.size());
        assertEquals("Muñeca", resultado.get(0).getProducto());
        assertEquals("Carro", resultado.get(1).getProducto());
    }
}