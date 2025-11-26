package com.marcos.sistemaDeCompras.services;

import com.marcos.sistemaDeCompras.models.Cliente;

import java.util.Scanner;

public class Exibir{
    public static void opcoes(){
        System.out.println("""
                Digite 1 para adicionar um produto
                Digite 2 para remover um produto
                Digite 3 para visualizar o carrinho
                Digite 4 para verificar os dias restantes dos produto perecíveis
                Digite 5 para finalizar as compras
                Digite 0 para finalizar o programa
                """);
    }

    public static void cupons(){
        for(Descontos i:Descontos.values()){
            System.out.println("Nome:"+i+"|Desconto:"+i.getValor()+" porcento");
        }
    }
    public static void corpo(Cliente cliente, Scanner sc){
        String escolha;
        do{
            Exibir.opcoes();
            escolha = sc.nextLine();
            switch(escolha){
                case"1":
                    cliente.adicionarProduto(sc);
                    break;
                case"2":
                    cliente.removerProduto(sc);
                    break;
                case"3":
                    System.out.println(cliente.getCarrinho()+"\n"+
                            "Valor total:R$"+cliente.exibirValorTotal());
                    break;
                case"4":
                    cliente.verificarValidades();
                    break;
                case"5":
                    cliente.finalizarCompra(sc);
                    break;
                default:
                    break;
            }
        }while (!(escolha.equalsIgnoreCase("0")));
        System.out.printf("Saldo final:R$%f",cliente.getSaldo());

    }
}
