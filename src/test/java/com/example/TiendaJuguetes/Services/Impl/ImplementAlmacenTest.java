package com.example.TiendaJuguetes.Services.Impl;

import com.example.TiendaJuguetes.Entities.Almacen;
import com.example.TiendaJuguetes.Repository.AlmacenRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class ImplementAlmacenTest {
    @Mock
    private AlmacenRepository almacenRepository;

    @InjectMocks
    private ImplementAlmacen implementAlmacen;

    @Test
    void listAlmacenes() {
        Almacen almacen1 = new Almacen();
        almacen1.setId(1);
        almacen1.setNombreAlmacen("Almacen Principal");

        Almacen almacen2 = new Almacen();
        almacen2.setId(2);
        almacen2.setNombreAlmacen("Almacen Secundario");

        List<Almacen> almacenList = Arrays.asList(almacen2,almacen1);

        // Simular comportamiento del repositorio
        when(almacenRepository.findAll()).thenReturn(almacenList);

        // Llamar al método que estamos probando
        List<Almacen> actualAlmacenes = implementAlmacen.listAlmacenes();

        // Verificar resultado
        assertEquals(almacenList, actualAlmacenes);

    }
}