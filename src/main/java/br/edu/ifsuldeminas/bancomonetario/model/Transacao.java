package br.edu.ifsuldeminas.bancomonetario.model;

import java.time.LocalDateTime;

public class Transacao {

    private int idTransacao;
    private String tipoTransacao;
    private double valor;
    private LocalDateTime dataHora;
    private String status;
    private Conta contaOrigem;
    private Conta contaDestino;

    public Transacao() {
    }

    public Transacao(int idTransacao, String tipoTransacao, double valor, LocalDateTime dataHora, String status,
            Conta contaOrigem, Conta contaDestino) {
        this.idTransacao = idTransacao;
        this.tipoTransacao = tipoTransacao;
        this.valor = valor;
        this.dataHora = dataHora;
        this.status = status;
        this.contaOrigem = contaOrigem;
        this.contaDestino = contaDestino;
    }

    public int getIdTransacao() {
        return idTransacao;
    }

    public void setIdTransacao(int idTransacao) {
        this.idTransacao = idTransacao;
    }

    public String getTipoTransacao() {
        return tipoTransacao;
    }

    public void setTipoTransacao(String tipoTransacao) {
        this.tipoTransacao = tipoTransacao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Conta getContaOrigem() {
        return contaOrigem;
    }

    public void setContaOrigem(Conta contaOrigem) {
        this.contaOrigem = contaOrigem;
    }

    public Conta getContaDestino() {
        return contaDestino;
    }

    public void setContaDestino(Conta contaDestino) {
        this.contaDestino = contaDestino;
    }

    @Override
    public String toString() {
        return "Transacao{" +
                "idTransacao=" + idTransacao +
                ", tipoTransacao='" + tipoTransacao + '\'' +
                ", valor=" + valor +
                ", dataHora=" + dataHora +
                ", status='" + status + '\'' +
                ", contaOrigem=" + (contaOrigem != null ? contaOrigem.getNumeroConta() : "-") +
                ", contaDestino=" + (contaDestino != null ? contaDestino.getNumeroConta() : "-") +
                '}';
    }
}
