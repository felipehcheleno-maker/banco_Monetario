package br.edu.ifsuldeminas.bancomonetario.service;

import br.edu.ifsuldeminas.bancomonetario.model.Conta;
import br.edu.ifsuldeminas.bancomonetario.model.Transacao;
import br.edu.ifsuldeminas.bancomonetario.repository.TransacaoRepository;

import java.time.LocalDateTime;
import java.util.List;

public class TransacaoService {

    private final TransacaoRepository transacaoRepository;

    public TransacaoService(TransacaoRepository transacaoRepository) {
        this.transacaoRepository = transacaoRepository;
    }

    public Transacao registrarDeposito(Conta conta, double valor) {
        return registrar("DEPOSITO", valor, conta, null);
    }

    public Transacao registrarSaque(Conta conta, double valor) {
        return registrar("SAQUE", valor, conta, null);
    }

    public Transacao registrarTransferencia(Conta contaOrigem, Conta contaDestino, double valor) {
        return registrar("TRANSFERENCIA", valor, contaOrigem, contaDestino);
    }

    public List<Transacao> listarExtratoDaConta(Conta conta) {
        return transacaoRepository.listarPorConta(conta);
    }

    public List<Transacao> listarTodas() {
        return transacaoRepository.listarTodas();
    }

    private Transacao registrar(String tipo, double valor, Conta contaOrigem, Conta contaDestino) {
        Transacao transacao = new Transacao(
                0,
                tipo,
                valor,
                LocalDateTime.now(),
                "REALIZADA",
                contaOrigem,
                contaDestino);
        return transacaoRepository.salvar(transacao);
    }
}
