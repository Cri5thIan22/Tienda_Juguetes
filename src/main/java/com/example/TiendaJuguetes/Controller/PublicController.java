package com.example.TiendaJuguetes.Controller;

import com.example.TiendaJuguetes.Entities.Cliente;
import com.example.TiendaJuguetes.Entities.DetallePedido;
import com.example.TiendaJuguetes.Repository.ClienteRepository;
import com.example.TiendaJuguetes.Request.PedidoRequest;
import com.example.TiendaJuguetes.Request.SingInRequest;
import com.example.TiendaJuguetes.Request.SingUpRequest;
import com.example.TiendaJuguetes.Services.ClienteService;
import com.example.TiendaJuguetes.Services.ProductoService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@RequiredArgsConstructor
@Controller
public class PublicController {

    private final ClienteService clienteService;
    private final ClienteRepository clienteRepository;
    private final ProductoService productoService;

    @GetMapping("/public")
    public String publico(Model model){
        model.addAttribute("listProductos", productoService.listProductos());
        return "public";
    }

    @PostMapping("/singUp")
    public String SingUpForm(@ModelAttribute SingUpRequest singUpRequest, HttpSession session ,RedirectAttributes redirectAttributes){
        String respuesta = clienteService.SingUp(singUpRequest);
        if (respuesta.equals("Cliente registrado exitosamente")){

            redirectAttributes.addFlashAttribute("Exito", respuesta);
            return "redirect:/public";
        }
        redirectAttributes.addFlashAttribute("Error", respuesta);
        return "redirect:/public";
    }

    @PostMapping("/singIn")
    public String SingInForm(@ModelAttribute SingInRequest singInRequest, HttpSession session, RedirectAttributes redirectAttributes) {
        String respuesta = clienteService.SingIn(singInRequest);
        if (respuesta.equals("Bienvenido")) {
            Optional<Cliente> clienteOptional = clienteRepository.findByEmail(singInRequest.getEmail());

            if (clienteOptional.isEmpty()) {
                redirectAttributes.addFlashAttribute("errorLoginMensaje", "Error interno: Usuario no encontrado después de autenticación exitosa.");
                return "redirect:/public";
            }

            Cliente clienteLogueado = clienteOptional.get();

            session.setAttribute("email", clienteLogueado.getEmail());
            session.setAttribute("usuario", clienteLogueado.getNombre());
            session.setAttribute("rol",clienteLogueado.getRol().getRolnombre());

            session.setMaxInactiveInterval(30 * 60);

            if (clienteLogueado.getRol().getRolnombre().equals("Cliente")){
                redirectAttributes.addFlashAttribute("Exito", "Bienvenido");
                return "redirect:/cliente/inicio";
            }

            if (clienteLogueado.getRol().getRolnombre().equals("Administrador")) {
                redirectAttributes.addFlashAttribute("Exito", "Bienvenido Administrador");
                return "redirect:/admin/panel";
            }
        }
        redirectAttributes.addFlashAttribute("Error", respuesta);
        return "redirect:/public";
    }

}
