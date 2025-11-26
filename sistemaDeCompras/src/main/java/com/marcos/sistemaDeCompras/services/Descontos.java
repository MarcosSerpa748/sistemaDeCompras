package com.marcos.sistemaDeCompras.services;

public enum Descontos {
    CUPOM1(0.05),
    CUPOM2(0.1),
    CUPOM3(0.15),
    CUPOM0(0.0);

    private final Double valor;

    Descontos(Double valores){
        this.valor = valores;
    }

    public Double getValor() {
        return valor;
    }
}
