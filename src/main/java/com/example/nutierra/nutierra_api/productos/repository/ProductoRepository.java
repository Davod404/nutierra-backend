package com.example.nutierra.nutierra_api.productos.repository;

import com.example.nutierra.nutierra_api.productos.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
}