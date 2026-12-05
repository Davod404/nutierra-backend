package com.example.nutierra.nutierra_api.usuarios.service;

import com.example.nutierra.nutierra_api.usuarios.model.Usuario;
import com.example.nutierra.nutierra_api.usuarios.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<Usuario> obtenerUsuarios() {
        return repository.findAll();
    }
}