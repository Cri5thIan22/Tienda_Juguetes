package com.example.TiendaJuguetes.Controller;

import com.example.TiendaJuguetes.Entities.*;
import com.example.TiendaJuguetes.Repository.*;
import com.example.TiendaJuguetes.Request.Admin.AdminAlmacenRequest;
import com.example.TiendaJuguetes.Request.Admin.AdminCategoriaRequest;
import com.example.TiendaJuguetes.Request.Admin.AdminProductRequest;
import com.example.TiendaJuguetes.Request.Admin.AdminSingUpRequest;
import com.example.TiendaJuguetes.Services.*;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {

    private final ClienteService clienteService;
    private final ProductoService productoService;
    private final AlmacenService almacenService;
    private final CategoriaService categoriaService;
    private final AdminstradorService adminstradorService;
    private final PedidoService pedidoService;
    private final DetalleService detalleService;
    private final RolRepository rolRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final AlmacenRepository almacenRepository;

    @GetMapping("/panel")
    public String panelControl(HttpSession session, Model model){
        String emailAdmin = (String) session.getAttribute("email");
        String nombreUsuario = (String) session.getAttribute("usuario");
        String rol = (String) session.getAttribute("rol");

        if (emailAdmin == null || nombreUsuario == null || !rol.equals("Administrador")){
            return "redirect:/public?sessionExpired=true";
        }

        model.addAttribute("email", emailAdmin);
        model.addAttribute("usuario", nombreUsuario);

        List<Cliente> listClientes = clienteService.listClientes();
        List<Producto> listProductos = productoService.listProductos();
        List<Categoria> listCategoria = categoriaService.listCategoria();
        List<Almacen> listAlmacenes = almacenService.listAlmacenes();
        List<Pedidos> listPedidos = pedidoService.listPedidos();

        model.addAttribute("clientes", listClientes.stream().count());
        model.addAttribute("productos", listProductos.stream().count());
        model.addAttribute("categorias", listCategoria.stream().count());
        model.addAttribute("almacenes", listAlmacenes.stream().count());
        model.addAttribute("pedidos", listPedidos.stream().count());

        return "admin/GestionPanel";
    }

    //TODOS LOS CLIENTES
    @GetMapping("/cliente/all")
    public String crearCliente(Model model, HttpSession session){
        String rol = (String) session.getAttribute("rol");
        String nombreUsuario = (String) session.getAttribute("usuario");
        model.addAttribute("usuario", nombreUsuario);
        // Asegúrate de validar también email y usuario si es necesario
        if (rol == null || !rol.equals("Administrador")){
            return "redirect:/public?sessionExpired=true"; // O una página de acceso denegado
        }
        model.addAttribute("listRoles", rolRepository.findAll());
        model.addAttribute("listClientes", clienteService.listClientes());
        return "admin/GestionUsuario";
    }

    //CREAR-CLIENTE
    @PostMapping("/guardarCliente")
    public String guardarCliente(@ModelAttribute AdminSingUpRequest adminSingUpRequest, RedirectAttributes mensaje){
        String ClienteServicio = adminstradorService.createUsuario(adminSingUpRequest);
        mensaje.addFlashAttribute("resultado", ClienteServicio);
        return "redirect:/admin/cliente/all";
    }

    //BUSCAR-CLIENTE
    @GetMapping("/cliente/{id}")
    public String formActualizarCliente(@ModelAttribute AdminSingUpRequest adminSingUpRequest, @PathVariable int id, Model model, HttpSession session){
        String nombreUsuario = (String) session.getAttribute("usuario");
        model.addAttribute("usuario", nombreUsuario);
        Optional<Cliente> clienteOptional = clienteRepository.findById(id);

        if (clienteOptional.isPresent()) {
            model.addAttribute("cliente", clienteOptional.get());
        } else {
            return "redirect:/admin/cliente/all";
        }

        model.addAttribute("listRoles", rolRepository.findAll());
        return "admin/actualizar/ClienteActualizar";
    }

    //ACTUALIZAR-CLIENTE
    @PostMapping("/actualizar/cliente/{id}")
    public String actualizarCliente(@ModelAttribute AdminSingUpRequest adminSingUpRequest, @PathVariable int id){
        adminstradorService.actualizarUsuario(id, adminSingUpRequest);
        return "redirect:/admin/cliente/all";
    }

    //ELIMINAR-CLIENTE
    @GetMapping("/eliminarCliente/{id}")
    public String eliminarCliente(@PathVariable int id){
        adminstradorService.eliminarUsuario(id);
        return "redirect:/admin/cliente/all";
    }

    //TODOS LOS PRODUCTOS
    @GetMapping("/productos/all")
    public String crearProducto(Model model, HttpSession session){
        String rol = (String) session.getAttribute("rol");
        String nombreUsuario = (String) session.getAttribute("usuario");
        model.addAttribute("usuario", nombreUsuario);
        // Asegúrate de validar también email y usuario si es necesario
        if (rol == null || !rol.equals("Administrador")){
            return "redirect:/public?sessionExpired=true"; // O una página de acceso denegado
        }
        model.addAttribute("listProductos", productoService.listProductos());
        model.addAttribute("listCategoria", categoriaService.listCategoria());
        return "admin/GestionJuguetes";
    }

    //CREAR-PRODUCTOS
    @PostMapping("/guardarProducto")
    public String guardarProducto(@ModelAttribute AdminProductRequest adminProductRequest, RedirectAttributes mensaje){
        String ProductoServicio = adminstradorService.createProducto(adminProductRequest);
        mensaje.addFlashAttribute("resultado", ProductoServicio);
        return "redirect:/admin/productos/all";
    }

    //BUSCAR-PRODUCTO
    @GetMapping("/producto/{id}")
    public String formActualizarProducto(@ModelAttribute AdminProductRequest adminProductRequest, @PathVariable int id, Model model){
        Optional<Producto> productoOptional = productoRepository.findById(id);

        if (productoOptional.isPresent()) {
            model.addAttribute("producto", productoOptional.get());
        } else {
            return "redirect:/admin/productos/all";
        }

        model.addAttribute("listCategoria", categoriaRepository.findAll());
        return "admin/actualizar/JuguetesActualizar";
    }

    //ACTUALIZAR-PRODUCTO
    @PostMapping("/actualizar/producto/{id}")
    public String actualizarProducto(@ModelAttribute AdminProductRequest adminProductRequest , @PathVariable int id){
        adminstradorService.actualizarProducto(id, adminProductRequest);
        return "redirect:/admin/productos/all";
    }

    //ELIMINAR-PRODUCTO
    @GetMapping("/eliminarProducto/{id}")
    public String eliminarProducto(@PathVariable int id){
        adminstradorService.eliminarProducto(id);
        return "redirect:/admin/productos/all";
    }

    //TODAS LAS CATEGORIAS
    @GetMapping("/categoria/all")
    public String crearCategoria(Model model, HttpSession session){
        String rol = (String) session.getAttribute("rol");
        // Asegúrate de validar también email y usuario si es necesario
        String nombreUsuario = (String) session.getAttribute("usuario");
        model.addAttribute("usuario", nombreUsuario);
        if (rol == null || !rol.equals("Administrador")){
            return "redirect:/public?sessionExpired=true";
        }

        model.addAttribute("listAlmacenes", almacenService.listAlmacenes());
        model.addAttribute("listCategorias",categoriaService.listCategoria());
        return "admin/GestionCategoria";
    }

    //CREAR-CATEGORIA
    @PostMapping("/guardarCategoria")
    public String guardarCategoria(@ModelAttribute AdminCategoriaRequest adminCategoriaRequest, RedirectAttributes mensaje){
        String CategoriaServicio = adminstradorService.createCategoria(adminCategoriaRequest);
        mensaje.addFlashAttribute("resultado", CategoriaServicio);
        return "redirect:/admin/categoria/all";
    }

    //BUSCAR-CATEGORIA
    @GetMapping("/categoria/{id}")
    public String formActualizarCategoria(@ModelAttribute AdminCategoriaRequest adminCategoriaRequest, @PathVariable int id, Model model){
        model.addAttribute("categoria", categoriaRepository.findById(id));
        return "admin/actualizar/CategoriaActualizar";
    }

    //ACTUALIZAR-CATEGORIA
    @PostMapping("/actualizar/categoria/{id}")
    public String actualizarCategoria(@ModelAttribute AdminCategoriaRequest adminCategoriaRequest , @PathVariable int id){
        adminstradorService.actualizarCategoria(id, adminCategoriaRequest);
        return "redirect:/admin/categoria/all";
    }

    //ELIMINAR-CATEGORIA
    @GetMapping("/eliminarCategoria/{id}")
    public String eliminarCategoria(@PathVariable int id){
        adminstradorService.eliminarCategoria(id);
        return "redirect:/admin/categoria/all";
    }

    //TODOS LOS ALMACENES
    @GetMapping("/almacen/all")
    public String crearAlmacen(Model model, HttpSession session){
        String rol = (String) session.getAttribute("rol");
        String nombreUsuario = (String) session.getAttribute("usuario");
        model.addAttribute("usuario", nombreUsuario);
        // Asegúrate de validar también email y usuario si es necesario
        if (rol == null || !rol.equals("Administrador")){
            return "redirect:/public?sessionExpired=true"; // O una página de acceso denegado
        }

        model.addAttribute("listAlmacenes", almacenService.listAlmacenes());
        return "admin/GestionAlmacen";
    }

    //CREAR-ALMACEN
    @PostMapping("/guardarAlmacen")
    public String guardarAlmacen(@ModelAttribute AdminAlmacenRequest adminAlmacenRequest, RedirectAttributes mensaje){
        String AlmacenServicio = adminstradorService.createAlmacen(adminAlmacenRequest);
        mensaje.addFlashAttribute("resultado", adminAlmacenRequest);
        return "redirect:/admin/almacen/all";
    }

    //BUSCAR-ALMACEN
    @GetMapping("/almacen/{id}")
    public String formActualizarAlmacen(@ModelAttribute AdminAlmacenRequest adminAlmacenRequest, @PathVariable int id, Model model){
        model.addAttribute("almacen", almacenRepository.findById(id));
        return "admin/actualizar/AlmacenActualizar";
    }

    //ACTUALIZAR-ALMACEN
    @PostMapping("/actualizar/almacen/{id}")
    public String actualizarAlmacen(@ModelAttribute AdminAlmacenRequest adminAlmacenRequest , @PathVariable int id){
        adminstradorService.actualizarAlmacen(id, adminAlmacenRequest);
        return "redirect:/admin/almacen/all";
    }

    //ELIMINAR-ALMACEN
    @GetMapping("/eliminarAlmacen/{id}")
    public String eliminarAlmacen(@PathVariable int id){
        adminstradorService.eliminarAlmacen(id);
        return "redirect:/admin/almacen/all";
    }

    //TODOS LOS PEDIDOS
    @GetMapping("/pedidos/all")
    public String pedidos(Model model, HttpSession session){
        String rol = (String) session.getAttribute("rol");
        String nombreUsuario = (String) session.getAttribute("usuario");
        model.addAttribute("usuario", nombreUsuario);
        // Asegúrate de validar también email y usuario si es necesario
        if (rol == null || !rol.equals("Administrador")){
            return "redirect:/public?sessionExpired=true"; // O una página de acceso denegado
        }
        model.addAttribute("listPedidos", pedidoService.listPedidos());
        return "admin/GestionPedidos";
    }

    //TODOS LOS DETALLES DE PEDIDO
    @GetMapping("/pedidos/detalles/{id}")
    public String detallesPedido(@PathVariable int id, Model model, HttpSession session){
        String rol = (String) session.getAttribute("rol");
        String nombreUsuario = (String) session.getAttribute("usuario");
        model.addAttribute("usuario", nombreUsuario);

        if (rol == null || !rol.equals("Administrador")){
            return "redirect:/public?sessionExpired=true";
        }
        model.addAttribute("detallesPedido", detalleService.buscarDetalleporId(id));
        return "admin/GestionDetalles";
    }

    @GetMapping("/cerrarSesion")
    public String cerraSesion(HttpSession session){
        session.invalidate();
        return "redirect:/public";
    }


}
