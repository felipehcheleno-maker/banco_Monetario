package br.edu.ifsuldeminas.bancomonetario.repository;

import br.edu.ifsuldeminas.bancomonetario.model.Conta;
import br.edu.ifsuldeminas.bancomonetario.model.Transacao;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TransacaoRepository {

    private final List<Transacao> transacoes = new ArrayList<>();
    private int proximoId = 1;

    public Transacao salvar(Transacao transacao) {
        if (transacao.getIdTransacao() == 0) {
            transacao.setIdTransacao(proximoId++);
        }
        transacoes.add(transacao);
        return transacao;
    }

    public List<Transacao> listarTodas() {
        return new ArrayList<>(transacoes);
    }

    public List<Transacao> listarPorConta(Conta conta) {
        return transacoes.stream()
                .filter(transacao -> mesmaConta(transacao.getContaOrigem(), conta)
                        || mesmaConta(transacao.getContaDestino(), conta))
                .collect(Collectors.toList());
    }

    private boolean mesmaConta(Conta primeira, Conta segunda) {
        return primeira != null
                && segunda != null
                && primeira.getNumeroConta() == segunda.getNumeroConta();
    }
}
