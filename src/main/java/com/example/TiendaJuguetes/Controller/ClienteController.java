package com.example.TiendaJuguetes.Controller;

import com.example.TiendaJuguetes.Codigo.Codigo;
import com.example.TiendaJuguetes.Entities.Cliente;
import com.example.TiendaJuguetes.Entities.DetallePedido;
import com.example.TiendaJuguetes.Entities.Pedidos;
import com.example.TiendaJuguetes.Entities.Producto;
import com.example.TiendaJuguetes.Repository.ClienteRepository;
import com.example.TiendaJuguetes.Request.PedidoRequest;
import com.example.TiendaJuguetes.Services.DetalleService;
import com.example.TiendaJuguetes.Services.PedidoService;
import com.example.TiendaJuguetes.Services.ProductoService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Controller
@RequiredArgsConstructor
@RequestMapping("/cliente")
public class ClienteController {

    private final ClienteRepository clienteRepository;
    private Codigo codigo;
    private final ProductoService productoService;
    private final PedidoService pedidoService;
    private final DetalleService detalleService;

    @GetMapping("/inicio")
    public String Cliente(HttpSession session, Model model, RedirectAttributes redirectAttributes){

        String emailCliente = (String) session.getAttribute("email");
        String nombreUsuario = (String) session.getAttribute("usuario");
        String rol = (String) session.getAttribute("rol");

        Optional<Cliente> clienteOptional = clienteRepository.findByEmail(emailCliente);

        if (clienteOptional.isEmpty()) {
            session.invalidate(); // Cierra la sesión corrupta
            redirectAttributes.addFlashAttribute("errorLoginMensaje", "Tu sesión ha expirado o el usuario ya no existe.");
            return "redirect:/public";
        }

        if (emailCliente == null || nombreUsuario == null || !rol.equals("Cliente")){
            return "redirect:/public?sessionExpired=true";
        }

        model.addAttribute("email", emailCliente);
        model.addAttribute("usuario", nombreUsuario);
        model.addAttribute("listProductos", productoService.listProductos());

        return "cliente/inicio";
    }

    @GetMapping("/pedidos")
    public String pedidosCliente(Model model, HttpSession session){
        String emailCliente = (String) session.getAttribute("email");
        String nombreUsuario = (String) session.getAttribute("usuario");
        String rol = (String) session.getAttribute("rol");

        if (emailCliente == null || nombreUsuario == null || !rol.equals("Cliente")){
            return "redirect:/public?sessionExpired=true";
        }

        Cliente cliente = clienteRepository.findByEmail(emailCliente).orElseThrow();

        pedidoService.pedidosCliente(cliente);
        List<Pedidos> pedidosCliente = pedidoService.pedidosCliente(cliente);
        model.addAttribute("pedidosCliente", pedidosCliente);

        return "cliente/pedidos";
    }

    @PostMapping("/generarPedido")
    public String pedidoAdd(@ModelAttribute PedidoRequest pedidoRequest, @RequestParam List<Integer> idProducto,
                            @RequestParam List<Integer> cantidadProducto,HttpSession session, Model model){

        String emailCliente = (String) session.getAttribute("email");
        model.addAttribute("email", emailCliente);
        String codigo = Codigo.generarCodigo();

        Cliente clienteLog = clienteRepository.findByEmail(emailCliente).orElseThrow();

        List<DetallePedido> detallePedidoList = new ArrayList<>();
        int totalProductos = 0;
        float total = 0;
        Pedidos pedidos = new Pedidos();
        pedidos.setCliente(clienteLog);
        pedidos.setUbicacion(pedidoRequest.getUbicacion());
        pedidos.setTelefono(pedidoRequest.getTelefono());
        pedidos.setTiempo(LocalDateTime.now());
        pedidos.setCodigo(codigo);

        List<DetallePedido> detallePedidos = new ArrayList<>();

        for (int i = 0; i < idProducto.size(); i++) {
            Producto productoAgregado = productoService.buscarProducto(idProducto.get(i));
            if (productoAgregado != null) {
                int cantidad = cantidadProducto.get(i);
                float precioProducto = productoAgregado.getPrecio();
                float subTotal = productoAgregado.getPrecio() * cantidad;
                total += subTotal;
                totalProductos += cantidad;

                DetallePedido detallePedido = new DetallePedido();
                detallePedido.setPedido(pedidos); // ya estará guardado en cascada
                detallePedido.setCantidad(cantidad);
                detallePedido.setPrecioproducto(precioProducto);
                detallePedido.setProductoSeleccionado(productoAgregado);
                detallePedidos.add(detallePedido);
            }
        }

        pedidos.setPrecio(total);
        pedidos.setProductoselegidos(totalProductos);
        pedidos.setDetallePedidoList(detallePedidos);

        pedidoService.generarPedido(pedidos);

        return "redirect:/cliente/pedidos";
    }

    @GetMapping("/pedido/detalle/{id}")
    public String detallePedido(@PathVariable int id, Model model){
        model.addAttribute("detallesPedido", detalleService.buscarDetalleporId(id));
        return "cliente/detallesPedido";
    }

    @GetMapping("/cerrarSesion")
    public String cerraSesion(HttpSession session){
        session.invalidate();
        return "redirect:/public";
    }

}
