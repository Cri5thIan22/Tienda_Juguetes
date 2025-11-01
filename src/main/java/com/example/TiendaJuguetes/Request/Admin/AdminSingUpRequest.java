package com.example.TiendaJuguetes.Request.Admin;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AdminSingUpRequest {
    private String email;
    private String contraseña;
    private String nombre;
    private String apellido;
    private MultipartFile foto;
    private String rol;
}
