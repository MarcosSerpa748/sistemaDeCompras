package com.marcos.sistemaDeCompras.mains;

import com.marcos.sistemaDeCompras.exeptions.ProdutoVencidoException;
import com.marcos.sistemaDeCompras.models.Cliente;
import com.marcos.sistemaDeCompras.services.Exibir;

import java.util.Scanner;


public class MainTeste {
    public static void main(String[]srgs) throws ProdutoVencidoException {
        Scanner sc = new Scanner(System.in);

        Cliente cliente;
        do {
            cliente = Cliente.gerarObjeto(sc);
        }while (cliente ==null);

       Exibir.corpo(cliente,sc);
    }
}
