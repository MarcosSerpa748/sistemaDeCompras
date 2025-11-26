package com.marcos.sistemaDeCompras.models;

import com.marcos.sistemaDeCompras.exeptions.PrecoInvalidoException;

import java.util.Scanner;

public class Produto {
    private String nome;
    private Double valor;

    public Produto(String nome,Double valor){
        this.nome = nome;
        if (valor <= 0.0){
            throw new PrecoInvalidoException("Preço inválido!");
        }
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }
    public static Produto gerarProduto(Scanner sc){
        System.out.println("Digite o nome do produto:");
        var nome = sc.nextLine();
        System.out.println("Digite o preço do produto:");
        var preco = sc.nextDouble();
        sc.nextLine();

        try {
            return new Produto(nome, preco);
        }catch (PrecoInvalidoException ex){
            System.out.println(ex.getMessage()+"Tente novamente.");
            return null;
        }

    }
    @Override
    public String toString() {
        return  "Nome:"+getNome()+"|Preço:R$"+getValor()+"\n";
    }
}
