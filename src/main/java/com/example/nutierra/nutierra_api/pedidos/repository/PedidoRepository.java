package com.example.nutierra.nutierra_api.pedidos.repository;

import com.example.nutierra.nutierra_api.pedidos.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
}