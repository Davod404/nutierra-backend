package com.example.nutierra.nutierra_api.pedidos.service;

import com.example.nutierra.nutierra_api.pedidos.model.Pedido;
import com.example.nutierra.nutierra_api.pedidos.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    public List<Pedido> obtenerPedidos() {
        return repository.findAll();
    }
}