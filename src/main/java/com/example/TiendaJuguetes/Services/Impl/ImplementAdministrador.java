package com.example.TiendaJuguetes.Services.Impl;

import com.example.TiendaJuguetes.Codigo.Codigo;
import com.example.TiendaJuguetes.Entities.*;
import com.example.TiendaJuguetes.Repository.*;
import com.example.TiendaJuguetes.Request.Admin.AdminAlmacenRequest;
import com.example.TiendaJuguetes.Request.Admin.AdminCategoriaRequest;
import com.example.TiendaJuguetes.Request.Admin.AdminProductRequest;
import com.example.TiendaJuguetes.Request.Admin.AdminSingUpRequest;
import com.example.TiendaJuguetes.Services.AdminstradorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ImplementAdministrador implements AdminstradorService {

    private final ClienteRepository clienteRepository;
    private final AlmacenRepository almacenRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;
    private final RolRepository rolRepository;
    private final UploadImages uploadImages;
    private Codigo codigo;


    @Override
    public String createProducto(AdminProductRequest adminProductRequest) {
        String codigo = Codigo.generarCodigo();
        String nombreCategoria = adminProductRequest.getCategoria();
        String nombreProducto = adminProductRequest.getNombre();

        Optional<Producto> productoExistente = productoRepository.findByProducto(nombreProducto);
        Optional<Categoria> categoriaExistente = categoriaRepository.findByNombreCategoria(nombreCategoria);

        if (productoExistente.isPresent()) {
            return "El producto con este nombre ya existe.";
        }
        if (categoriaExistente.isEmpty()) {
            return "La categoría especificada no existe.";
        }

        Categoria categoriaActualizar = categoriaExistente.get();

        String foto = uploadImages.guardarImagen(adminProductRequest.getImagen());

        Producto guardarProducto = getProducto(adminProductRequest,foto); // Asume que getProducto crea una nueva instancia
        guardarProducto.setCodigo(codigo);
        guardarProducto.setCategoria(categoriaActualizar);

        // 1. Guarda el nuevo producto PRIMERO en la base de datos.
        productoRepository.save(guardarProducto);

        // 2. Luego, recalcula la cantidad de productos para la categoría.
        // El producto que acabas de guardar AHORA será incluido en este conteo.
        categoriaActualizar.setCantidadProducto(productoRepository.countByCategoria(categoriaActualizar));
        // 3. Guarda la categoría con el conteo actualizado.
        categoriaRepository.save(categoriaActualizar);

        return "Producto creado con exito";
    }

    @Override
    public String createUsuario(AdminSingUpRequest adminSingUpRequest) {
        Optional<Cliente> clienteExistente = clienteRepository.findByEmail(adminSingUpRequest.getEmail());

        if (clienteExistente.isPresent()){
            return "Ya existe un cliente registrado con el email ingresado";
        }

        String foto = uploadImages.guardarImagenCliente(adminSingUpRequest.getFoto());

        Cliente guardarCliente = getCliente(adminSingUpRequest,foto);

        Optional<Roles> rol = rolRepository.findByRolnombre(adminSingUpRequest.getRol());

        guardarCliente.setRol(rol.get());

        clienteRepository.save(guardarCliente);

        return "Usuario creado con exito";
    }

    @Override
    public String createAlmacen(AdminAlmacenRequest adminAlmacenRequest) {
        Optional<Almacen> almacenExistente = almacenRepository.findByNombreAlmacen(adminAlmacenRequest.getNombreAlmacen());

        if (almacenExistente.isPresent()){
            return "El nombre del almacen ya existe";
        }

        Almacen guardarAlmacen = getAlmacen(adminAlmacenRequest);

        almacenRepository.save(guardarAlmacen);

        return "Almacen creado con exito";
    }

    @Override
    public String createCategoria(AdminCategoriaRequest adminCategoriaRequest) {
        String nombreCategoria = adminCategoriaRequest.getNombreCategoria();

        Optional<Almacen> almacenExistente = almacenRepository.findById(adminCategoriaRequest.getAlmacen());
        Optional<Categoria> categoriaExistente = categoriaRepository.findByNombreCategoria(nombreCategoria);

        if (categoriaExistente.isPresent()) {
            return "El nombre de la categoria ya existe";
        }

        if (almacenExistente.isPresent()) { // Si el almacén existe
            Almacen almacenGuardar = almacenExistente.get();
            Categoria categoriaGuardar = getCategoria(adminCategoriaRequest);
            categoriaGuardar.setAlmacen(almacenGuardar);
            almacenGuardar.setCategoria(categoriaGuardar);
            categoriaGuardar.setProductoList(new ArrayList<>());
            categoriaRepository.save(categoriaGuardar);
            almacenRepository.save(almacenGuardar);
            return"Categoria creada con exito";
        }
        return "No se pudo crear la categoria porque el almacén no existe.";
    }

    @Override
    public String actualizarProducto(int id, AdminProductRequest adminProductRequest) {
        Optional<Producto> productoExistente = productoRepository.findById(id);
        Optional<Categoria> categoriaExistente = categoriaRepository.findByNombreCategoria(adminProductRequest.getCategoria());
        Producto actualizarProducto = productoExistente.get();
        Categoria actualizarCategoria = categoriaExistente.get();

        String fotoNueva = uploadImages.guardarImagen(adminProductRequest.getImagen());

        actualizarProducto.setProducto(adminProductRequest.getNombre());
        actualizarProducto.setPrecio(adminProductRequest.getPrecio());
        actualizarProducto.setStock(adminProductRequest.getStock());
        actualizarProducto.setFoto(fotoNueva);
        actualizarProducto.setCategoria(actualizarCategoria);

        productoRepository.save(actualizarProducto);

        return "Producto actualizado con exito";
    }

    @Override
    public String actualizarUsuario(int id, AdminSingUpRequest adminSingUpRequest) {
        Optional<Cliente> clienteExistente = clienteRepository.findById(id);
        Optional<Roles> rolAdquirido = rolRepository.findByRolnombre(adminSingUpRequest.getRol());

        Cliente clienteActualziar = clienteExistente.get();
        Roles rolActualizar = rolAdquirido.get();

        String fotonueva = uploadImages.guardarImagenCliente(adminSingUpRequest.getFoto());

        clienteActualziar.setEmail(adminSingUpRequest.getEmail());
        clienteActualziar.setPassword(adminSingUpRequest.getContraseña());
        clienteActualziar.setNombre(adminSingUpRequest.getNombre());
        clienteActualziar.setApellido(adminSingUpRequest.getApellido());
        clienteActualziar.setFoto(fotonueva);
        clienteActualziar.setRol(rolActualizar);

        clienteRepository.save(clienteActualziar);

        return "Cliente actualizado con exito";
    }

    @Override
    public String actualizarAlmacen(int id, AdminAlmacenRequest adminAlmacenRequest) {
        Optional<Almacen> almacenExistente = almacenRepository.findById(id);
        Optional<Categoria> categoriaExistente = categoriaRepository.findByNombreCategoria(adminAlmacenRequest.getNombreAlmacen());

        Almacen almacenActualizar = almacenExistente.get();
        Categoria categoriaActualizar = categoriaExistente.get();

        almacenActualizar.setNombreAlmacen(adminAlmacenRequest.getNombreAlmacen());
        almacenActualizar.setCategoria(categoriaActualizar);

        almacenRepository.save(almacenActualizar);

        return "Almacen actualizado con exito";
    }

    @Override
    public String actualizarCategoria(int id, AdminCategoriaRequest adminCategoriaRequest) {
        Optional<Categoria> categoriaExistente = categoriaRepository.findById(id);
        Optional<Almacen> almacenExistente = almacenRepository.findByNombreAlmacen(adminCategoriaRequest.getNombreCategoria());

        Categoria categoriaActualizar = categoriaExistente.get();
        Almacen almacenActualizar = almacenExistente.get();

        categoriaActualizar.setNombreCategoria(adminCategoriaRequest.getNombreCategoria());
        categoriaActualizar.setAlmacen(almacenActualizar);

        categoriaRepository.save(categoriaActualizar);

        return "Categoria actualizada con exito";
    }

    @Override
    public void eliminarProducto(int id) {
        productoRepository.deleteById(id);
    }

    @Override
    public void eliminarUsuario(int id) {
        clienteRepository.deleteById(id);
    }

    @Override
    public void eliminarAlmacen(int id) {
        almacenRepository.deleteById(id);
    }

    @Override
    public void eliminarCategoria(int id) {
        categoriaRepository.deleteById(id);
    }

    public Producto getProducto(AdminProductRequest adminProductRequest, String imagen){
        Producto nuevoProducto = new Producto();
        nuevoProducto.setProducto(adminProductRequest.getNombre());
        nuevoProducto.setPrecio(adminProductRequest.getPrecio());
        nuevoProducto.setStock(adminProductRequest.getStock());
        nuevoProducto.setFoto(imagen);
        return nuevoProducto;
    }

    public Cliente getCliente(AdminSingUpRequest adminSingUpRequest, String imagen){
        Cliente nuevoCliente = new Cliente();
        nuevoCliente.setEmail(adminSingUpRequest.getEmail());
        nuevoCliente.setPassword(adminSingUpRequest.getContraseña());
        nuevoCliente.setNombre(adminSingUpRequest.getNombre());
        nuevoCliente.setApellido(adminSingUpRequest.getApellido());
        nuevoCliente.setFoto(imagen);
        return nuevoCliente;
    }

    public Almacen getAlmacen(AdminAlmacenRequest adminAlmacenRequest){
        Almacen nuevoAlmacen = new Almacen();
        nuevoAlmacen.setNombreAlmacen(adminAlmacenRequest.getNombreAlmacen());
        return nuevoAlmacen;
    }

    public Categoria getCategoria(AdminCategoriaRequest adminCategoriaRequest){
        Categoria nuevaCategoria = new Categoria();
        nuevaCategoria.setNombreCategoria(adminCategoriaRequest.getNombreCategoria());
        nuevaCategoria.setCantidadProducto(0);
        return nuevaCategoria;
    }

}
