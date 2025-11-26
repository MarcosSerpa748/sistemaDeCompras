package com.marcos.sistemaDeCompras.models;


import com.marcos.sistemaDeCompras.exeptions.PrecoInvalidoException;
import com.marcos.sistemaDeCompras.services.Calculo;
import com.marcos.sistemaDeCompras.services.Descontos;
import com.marcos.sistemaDeCompras.services.Exibir;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Cliente {
    private String nome;
    private Double saldo;
    private Descontos cupom;
    private List<Produto>carrinho = new ArrayList<>();

    public Cliente(String nome, Double saldo,Descontos cupom){
        this.nome = nome;
        if(saldo<0.0) {
            throw new PrecoInvalidoException("Saldo inválido!");
        }else{
            this.saldo = saldo;
        }
        this.cupom =cupom;
    }
    public static Cliente gerarObjeto(Scanner sc){
        System.out.println("Digite seu nome:");
        var nome = sc.nextLine();
        System.out.println("Digite seu saldo:");
        var saldo = sc.nextDouble();

        sc.nextLine();

        Exibir.cupons();
        System.out.println("Digite o nome do seu cupom:");
        var cupom = sc.nextLine();
        try {
            var cupomConvertido = Descontos.valueOf(cupom.toUpperCase());
            return new Cliente(nome, saldo, cupomConvertido);
        }catch (PrecoInvalidoException ex){
            System.out.println(ex.getMessage()+" Tente novamente.");
            return null;
        }catch (IllegalArgumentException ex){
            System.out.println("Nome do cupom escrito incorretamente! Tente novamente.");
            return null;
        }
    }

    public void adicionarProduto(Scanner sc){
        System.out.println("Você deseja adicionar um produto ou produto perecível? (P/PP)");
        var escolha = sc.nextLine();

        if(escolha.equalsIgnoreCase("p")){
            Produto p;
            do {
                p = Produto.gerarProduto(sc);
            } while (p == null);

            System.out.println("Produto adicionado ao seu carrinho.");
            carrinho.add(p);
        }else{
            ProdutoPerecivel pp;
            do {
                pp = ProdutoPerecivel.gerarProduto(sc);
            }while (pp == null);

            System.out.println("Produto adicionado ao seu carrinho.");
            carrinho.add(pp);
        }
    }

    public void removerProduto(Scanner sc){
        carrinho.stream()
                .sorted(Comparator.comparing(Produto::getValor).reversed())
                .forEach(e->System.out.println("produto:"+e.getNome()+"|Preço:R$"+e.getValor()+"|Index:"+carrinho.indexOf(e)));

        System.out.println("Digite o index do produto que você deseja remover:");
        var index = sc.nextInt();
        sc.nextLine();

        try {
            carrinho.remove(index);
            System.out.println("Produto removido do seu carrinho com sucesso!");
        }catch (IndexOutOfBoundsException ex){
            System.out.println("Esse index não existe!");
        }
    }

    public void verificarValidades(){
        List<ProdutoPerecivel> pereciveis = new ArrayList<>();

        for (Produto i:carrinho){
            if (i instanceof ProdutoPerecivel){
                pereciveis.add((ProdutoPerecivel) i);
            }
        }
        pereciveis.stream()
                .forEach(e -> Calculo.exibirDias(e));
    }

    public Double exibirValorTotal(){
        return carrinho.stream().mapToDouble(Produto::getValor).sum();
    }

    public void finalizarCompra(Scanner sc){
        var somaProdutos = exibirValorTotal();

        System.out.println("Você deseja utilizar seu cupom de desconto? (S/N)");
        var escolha = sc.nextLine();

        if (escolha.equalsIgnoreCase("s")){
            somaProdutos -= somaProdutos*getCupom().getValor();
            if (somaProdutos>saldo){
                System.out.println("Saldo insuficiente!"+"\n"+
                                   "Saldo:R$"+getSaldo()+"\n"+
                                   "Preço do carrinho com desconto:R$"+somaProdutos);
            }else{
                saldo-=somaProdutos;
                System.out.println("Compras realizadas com sucesso!");
                carrinho.clear();
            }

        }else{
            if (somaProdutos>saldo){
                System.out.println("Saldo insuficiente!"+"\n"+
                        "Saldo:R$"+getSaldo()+"\n"+
                        "Preço do carrinho sem desconto:R$"+somaProdutos);
            }else{
                saldo-=somaProdutos;
                System.out.println("Compras realizadas com sucesso!");
                carrinho.clear();
            }
        }
    }

    public Descontos getCupom() {
        return cupom;
    }

    public void setCupom(Descontos cupom) {
        this.cupom = cupom;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getSaldo() {
        return saldo;
    }
    public void setSaldo(Double saldo) {
        this.saldo = saldo;
    }

    public List<Produto> getCarrinho(){
        if (carrinho.isEmpty()){
            System.out.println("Carrinho vazio...");
        }
        return carrinho.stream().sorted(Comparator.comparing(Produto::getValor).reversed()).toList();
    }

    public void setCarrinho(List<Produto> carrinho){
        this.carrinho = carrinho;
    }

    @Override
    public String toString() {
        return  "Nome:"+getNome()+"\n"+
                "Saldo:R$"+getSaldo()+"\n"+
                "Cupom:"+ getCupom()+"|Desconto de "+getCupom().getValor()+" porcento.";
    }
}
