package com.example.TiendaJuguetes.Request.Admin;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AdminCategoriaRequest {
    private String nombreCategoria;
    private int almacen;
}
