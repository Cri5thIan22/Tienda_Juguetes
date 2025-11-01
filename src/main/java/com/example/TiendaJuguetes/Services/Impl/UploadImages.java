package com.example.TiendaJuguetes.Services.Impl;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class UploadImages {
    public String guardarImagen(MultipartFile imagen) {
        try {
            String carpeta = "uploads/";
            String nombreArchivo = System.currentTimeMillis() + "_" + imagen.getOriginalFilename();
            Path rutaCarpeta = Paths.get(carpeta);

            if (Files.notExists(rutaCarpeta)) {
                Files.createDirectories(rutaCarpeta);
            }

            Path rutaCompleta = rutaCarpeta.resolve(nombreArchivo);
            Files.write(rutaCompleta, imagen.getBytes());

            return carpeta + "/" + nombreArchivo;
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar la imagen: ", e);
        }
    }

    public String guardarImagenCliente(MultipartFile foto){
        try {
            String carpeta = "usuarios/";
            String nombreArchivo = System.currentTimeMillis() + "_" + foto.getOriginalFilename();
            Path rutaCliente = Paths.get(carpeta);

            if (Files.notExists(rutaCliente)){
               Files.createDirectories(rutaCliente);
            }

            Path rutaCompleta = rutaCliente.resolve(nombreArchivo);
            Files.write(rutaCompleta, foto.getBytes());

            return carpeta + "/" + nombreArchivo;

        } catch (IOException e) {
            throw new RuntimeException("Error al guardar la foto: ", e);
        }
    }
}
