package br.edu.ifsuldeminas.bancomonetario.model;

import java.time.LocalDate;

public class Conta {

    private int numeroConta;
    private String agencia;
    private double saldo;
    private String tipoConta;
    private String statusConta;
    private LocalDate dataAbertura;
    private Cliente cliente;

    public Conta() {
    }

    public Conta(int numeroConta, String agencia, double saldo, String tipoConta, String statusConta,
            LocalDate dataAbertura, Cliente cliente) {
        this.numeroConta = numeroConta;
        this.agencia = agencia;
        this.saldo = saldo;
        this.tipoConta = tipoConta;
        this.statusConta = statusConta;
        this.dataAbertura = dataAbertura;
        this.cliente = cliente;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getTipoConta() {
        return tipoConta;
    }

    public void setTipoConta(String tipoConta) {
        this.tipoConta = tipoConta;
    }

    public String getStatusConta() {
        return statusConta;
    }

    public void setStatusConta(String statusConta) {
        this.statusConta = statusConta;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDate dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public boolean isAtiva() {
        return "ATIVA".equalsIgnoreCase(statusConta);
    }

    @Override
    public String toString() {
        return "Conta{" +
                "numeroConta=" + numeroConta +
                ", agencia='" + agencia + '\'' +
                ", saldo=" + saldo +
                ", tipoConta='" + tipoConta + '\'' +
                ", statusConta='" + statusConta + '\'' +
                ", dataAbertura=" + dataAbertura +
                ", cliente=" + (cliente != null ? cliente.getNome() : "sem cliente") +
                '}';
    }
}
