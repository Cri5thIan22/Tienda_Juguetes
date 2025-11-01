package com.example.TiendaJuguetes.Services.Impl;

import com.example.TiendaJuguetes.Entities.Cliente;
import com.example.TiendaJuguetes.Entities.Roles;
import com.example.TiendaJuguetes.Repository.ClienteRepository;
import com.example.TiendaJuguetes.Repository.RolRepository;
import com.example.TiendaJuguetes.Request.SingInRequest;
import com.example.TiendaJuguetes.Request.SingUpRequest;
import com.example.TiendaJuguetes.Services.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class ImplementCliente implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final UploadImages uploadImages;
    private final RolRepository rolRepository;

    @Override
    public String SingUp(SingUpRequest singUpRequest) {
        String foto = uploadImages.guardarImagenCliente(singUpRequest.getFoto());
        Optional<Cliente> existente = clienteRepository.findByEmail(singUpRequest.getEmail());

        if (existente.isPresent()){
            return "Ya existe un cliente con el email registrado";
        }

        Cliente c1 = getEntity(singUpRequest,foto);

        Optional<Roles> rol = rolRepository.findByRolnombre("Administrador");

        if (rol.isEmpty()) {
            System.err.println("Error: El rol 'CLIENTE' no se encontró en la base de datos. Asegúrate de precargarlo.");
            return "Error al registrar: Rol 'CLIENTE' no disponible.";
        }

        Roles rolExistente = rol.get();

        c1.setRol(rolExistente);
        clienteRepository.save(c1);
        return "Cliente registrado exitosamente";
    }

    @Override
    public String SingIn(SingInRequest singInRequest) {
        Optional<Cliente> cliente = clienteRepository.findByEmail(singInRequest.getEmail());

        if (cliente.isPresent()){
            Cliente existente = cliente.get();
            if (existente.getPassword().equals(singInRequest.getPassword())){
                return "Bienvenido";
            }else {
                return "Contraseña Incorrecta";
            }
        }
        return "Cliente no encontrado en la base de datos";
    }

    @Override
    public Cliente findById(int id) {
        Optional<Cliente> clienteOptional = clienteRepository.findById(id);

        if (clienteOptional.isEmpty()){
            return null;
        }
        Cliente clienteEncontrado = clienteOptional.get();

        return clienteEncontrado;
    }

    @Override
    public List<Cliente> listClientes() {
        return clienteRepository.findAll();
    }

    public Cliente getEntity(SingUpRequest singUpRequest, String foto){
        Cliente cliente = new Cliente();
        cliente.setEmail(singUpRequest.getEmail());
        cliente.setPassword(singUpRequest.getPassword());
        cliente.setNombre(singUpRequest.getNombre());
        cliente.setApellido(singUpRequest.getApellido());
        cliente.setFoto(foto);
        return cliente;
    }
}
