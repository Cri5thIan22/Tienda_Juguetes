package com.example.TiendaJuguetes.Request.Admin;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AdminProductRequest {
    private String nombre;
    private float precio;
    private int stock;
    private MultipartFile imagen;
    private String categoria;
}
