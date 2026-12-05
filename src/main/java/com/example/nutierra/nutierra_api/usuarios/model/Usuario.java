package com.example.nutierra.nutierra_api.usuarios.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    private Integer id;

    private String nombre;
    private String apellido;
    private String correo;
    private String rol;

    @Column(name = "contrasena_hash")
    private String contrasenaHash;

    public Usuario() {}

    public Usuario(Integer id, String nombre, String apellido, String correo, String rol, String contrasenaHash) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.rol = rol;
        this.contrasenaHash = contrasenaHash;
    }

    public Integer getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getCorreo() { return correo; }
    public String getRol() { return rol; }
    public String getContrasenaHash() { return contrasenaHash; }
}