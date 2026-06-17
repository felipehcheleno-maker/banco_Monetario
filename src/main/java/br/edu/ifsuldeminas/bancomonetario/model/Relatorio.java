package br.edu.ifsuldeminas.bancomonetario.model;

import java.time.LocalDateTime;

public class Relatorio {

    private int idRelatorio;
    private String tipoRelatorio;
    private LocalDateTime dataGeracao;
    private String descricao;

    public Relatorio() {
    }

    public Relatorio(int idRelatorio, String tipoRelatorio, LocalDateTime dataGeracao, String descricao) {
        this.idRelatorio = idRelatorio;
        this.tipoRelatorio = tipoRelatorio;
        this.dataGeracao = dataGeracao;
        this.descricao = descricao;
    }

    public int getIdRelatorio() {
        return idRelatorio;
    }

    public void setIdRelatorio(int idRelatorio) {
        this.idRelatorio = idRelatorio;
    }

    public String getTipoRelatorio() {
        return tipoRelatorio;
    }

    public void setTipoRelatorio(String tipoRelatorio) {
        this.tipoRelatorio = tipoRelatorio;
    }

    public LocalDateTime getDataGeracao() {
        return dataGeracao;
    }

    public void setDataGeracao(LocalDateTime dataGeracao) {
        this.dataGeracao = dataGeracao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
