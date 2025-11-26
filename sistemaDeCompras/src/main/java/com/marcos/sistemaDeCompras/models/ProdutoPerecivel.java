package com.marcos.sistemaDeCompras.models;

import com.marcos.sistemaDeCompras.exeptions.PrecoInvalidoException;
import com.marcos.sistemaDeCompras.exeptions.ProdutoVencidoException;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class ProdutoPerecivel extends Produto{
    private final LocalDate validade;

    public ProdutoPerecivel(String nome, Double valor,LocalDate validade) throws ProdutoVencidoException {
        super(nome, valor);
        if (ChronoUnit.DAYS.between(LocalDate.now(),validade)<0)
            throw new ProdutoVencidoException("O produto está vencido!");
        this.validade = validade;
    }

    public LocalDate getValidade() {
        return validade;
    }

    public static ProdutoPerecivel gerarProduto(Scanner sc) throws ProdutoVencidoException {
        System.out.println("Digite o nome do produto:");
        var nome = sc.nextLine();
        System.out.println("Digite o preço do produto:");
        var preco = sc.nextDouble();
        System.out.println("Digite o ano da validade:");
        var ano = sc.nextInt();
        System.out.println("Digite o número que representa o mês da validade");
        var mes = sc.nextInt();
        System.out.println("Digite o dia da validade:");
        var dia = sc.nextInt();
        sc.nextLine();

        try {
            return new ProdutoPerecivel(nome, preco, LocalDate.of(ano, mes, dia));
        }catch (PrecoInvalidoException ex){
            System.out.println(ex.getMessage()+"Tente novamente.");
            return null;
        }catch (ProdutoVencidoException ex){
            System.out.println(ex.getMessage()+"Adicione outro");
            return null;
        }catch (DateTimeException ex){
            System.out.println("Valor do mês ou do dia inválido!Tente novamente");
            return null;
        }
    }

    @Override
    public String toString() {
        return "Nome:"+getNome()+"|Preço:R$"+getValor()+"|Validade:"+getValidade()+"\n";
    }
}
