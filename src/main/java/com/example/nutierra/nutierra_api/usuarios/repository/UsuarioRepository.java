package com.example.nutierra.nutierra_api.usuarios.repository;

import com.example.nutierra.nutierra_api.usuarios.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}