package com.example.TiendaJuguetes.Request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SingUpRequest {
    private String email;
    private String password;
    private String nombre;
    private String apellido;
    private MultipartFile foto;
}
