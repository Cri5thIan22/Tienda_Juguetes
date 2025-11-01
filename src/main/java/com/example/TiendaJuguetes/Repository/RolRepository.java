package com.example.TiendaJuguetes.Repository;

import com.example.TiendaJuguetes.Entities.Roles;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;


public interface RolRepository extends JpaRepository<Roles,Integer> {
    Optional<Roles> findByRolnombre(String rolnombre);
}
