package com.example.nutierra.nutierra_api.productos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    private Integer id;

    private String nombre;
    private String categoria;
    private Integer precio;
    private Integer stock;
    private String peso;

    @Column(name = "imagen_uri")
    private String imagenUri;

    public Producto() {}

    public Producto(Integer id, String nombre, String categoria, Integer precio, Integer stock, String peso, String imagenUri) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
        this.peso = peso;
        this.imagenUri = imagenUri;
    }

    public Integer getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public Integer getPrecio() { return precio; }
    public Integer getStock() { return stock; }
    public String getPeso() { return peso; }
    public String getImagenUri() { return imagenUri; }
}