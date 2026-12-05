package com.example.nutierra.nutierra_api.usuarios.controller;

import com.example.nutierra.nutierra_api.usuarios.model.Usuario;
import com.example.nutierra.nutierra_api.usuarios.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public List<Usuario> getUsuarios() {
        return usuarioService.obtenerUsuarios();
    }

    @PostMapping("/login")
    public Usuario login(@RequestBody Map<String, String> body) {
        String correo = body.get("correo");
        String contrasena = body.get("contrasena");

        if ("admin@nutierra.cl".equals(correo) && "AdminMaster2025!".equals(contrasena)) {
            return new Usuario(1, "Administrador", "Nutierra", correo, "ADMIN", "");
        } else if ("cliente@nutierra.cl".equals(correo) && "Semillas2025!".equals(contrasena)) {
            return new Usuario(2, "Cliente", "Demo", correo, "CLIENTE", "");
        } else {
            throw new RuntimeException("Credenciales incorrectas");
        }
    }
}