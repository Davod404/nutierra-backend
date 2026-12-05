package com.example.nutierra.nutierra_api.productos.service;

import com.example.nutierra.nutierra_api.productos.model.Producto;
import com.example.nutierra.nutierra_api.productos.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> obtenerProductos() {
        return repository.findAll();
    }
}