package com.example.TiendaJuguetes.Services;

import com.example.TiendaJuguetes.Request.Admin.AdminAlmacenRequest;
import com.example.TiendaJuguetes.Request.Admin.AdminCategoriaRequest;
import com.example.TiendaJuguetes.Request.Admin.AdminProductRequest;
import com.example.TiendaJuguetes.Request.Admin.AdminSingUpRequest;

public interface AdminstradorService {
    String createProducto(AdminProductRequest adminProductRequest);
    String createUsuario(AdminSingUpRequest adminSingUpRequest);
    String createAlmacen(AdminAlmacenRequest adminAlmacenRequest);
    String createCategoria(AdminCategoriaRequest adminCategoriaRequest);
    String actualizarProducto(int id,AdminProductRequest adminProductRequest);
    String actualizarUsuario(int id, AdminSingUpRequest adminSingUpRequest);
    String actualizarAlmacen(int id,AdminAlmacenRequest adminAlmacenRequest);
    String actualizarCategoria(int id, AdminCategoriaRequest adminCategoriaRequest);
    void eliminarProducto(int id);
    void eliminarUsuario(int id);
    void eliminarAlmacen(int id);
    void eliminarCategoria(int id);
}
