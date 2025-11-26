package com.marcos.sistemaDeCompras.exeptions;

public class PrecoInvalidoException extends RuntimeException{
    private final String mensagem;
    public PrecoInvalidoException(String mensagem) {
        this.mensagem = mensagem;
    }

    @Override
    public String getMessage() {
        return this.mensagem;
    }
}
