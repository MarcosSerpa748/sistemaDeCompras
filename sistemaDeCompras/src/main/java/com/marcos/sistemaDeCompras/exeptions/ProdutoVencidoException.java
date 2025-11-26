package com.marcos.sistemaDeCompras.exeptions;

public class ProdutoVencidoException extends RuntimeException {
    private final String mensagem;
    public ProdutoVencidoException(String mensagem){
        this.mensagem = mensagem;
    }

    @Override
    public String getMessage() {
        return this.mensagem;
    }
}
