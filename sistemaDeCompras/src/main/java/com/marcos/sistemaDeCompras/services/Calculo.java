package com.marcos.sistemaDeCompras.services;

import com.marcos.sistemaDeCompras.models.ProdutoPerecivel;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Calculo {

    public static void exibirDias(ProdutoPerecivel pp){
        System.out.println("O produto "+pp.getNome()+" tem validade de "+calculo(pp)+" dias");
    }

    private static Long calculo(ProdutoPerecivel pp){
        return ChronoUnit.DAYS.between(LocalDate.now(),pp.getValidade());
    }
}
