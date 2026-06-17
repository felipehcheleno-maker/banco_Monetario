package br.edu.ifsuldeminas.bancomonetario.exception;

public class BancoMonetarioException extends RuntimeException {

    public BancoMonetarioException(String mensagem) {
        super(mensagem);
    }
}
