package com.example.demo.models;

import java.math.BigDecimal;

public class Banco {

    private Long Id;
    private String nombre;
    private BigDecimal totalTransferencia;

    public Banco(Long id, String nombre, BigDecimal totalTransferencia) {
        Id = id;
        this.nombre = nombre;
        this.totalTransferencia = totalTransferencia;
    }

    public Banco() {
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getTotalTransferencia() {
        return totalTransferencia;
    }

    public void setTotalTransferencia(BigDecimal totalTransferencia) {
        this.totalTransferencia = totalTransferencia;
    }

}