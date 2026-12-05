package com.example.nutierra.nutierra_api.pedidos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    private Integer id;

    private String codigo;

    @Column(name = "usuario_id")
    private Integer usuarioId;

    private Long fecha;
    private Integer total;

    @Column(name = "cantidad_productos")
    private Integer cantidadProductos;

    @Column(name = "cantidad_unidades")
    private Integer cantidadUnidades;

    private String estado;

    public Pedido() {}

    public Pedido(Integer id, String codigo, Integer usuarioId, Long fecha, Integer total, Integer cantidadProductos, Integer cantidadUnidades, String estado) {
        this.id = id;
        this.codigo = codigo;
        this.usuarioId = usuarioId;
        this.fecha = fecha;
        this.total = total;
        this.cantidadProductos = cantidadProductos;
        this.cantidadUnidades = cantidadUnidades;
        this.estado = estado;
    }

    public Integer getId() { return id; }
    public String getCodigo() { return codigo; }
    public Integer getUsuarioId() { return usuarioId; }
    public Long getFecha() { return fecha; }
    public Integer getTotal() { return total; }
    public Integer getCantidadProductos() { return cantidadProductos; }
    public Integer getCantidadUnidades() { return cantidadUnidades; }
    public String getEstado() { return estado; }
}