package com.example.TiendaJuguetes.Services;

import com.example.TiendaJuguetes.Entities.Cliente;
import com.example.TiendaJuguetes.Request.SingInRequest;
import com.example.TiendaJuguetes.Request.SingUpRequest;

import java.util.List;

public interface ClienteService {
    String SingUp(SingUpRequest singUpRequest);
    String SingIn(SingInRequest singInRequest);
    Cliente findById(int id);
    List<Cliente> listClientes();
}
