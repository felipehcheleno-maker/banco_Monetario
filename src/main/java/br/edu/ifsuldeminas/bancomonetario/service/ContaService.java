package br.edu.ifsuldeminas.bancomonetario.service;

import br.edu.ifsuldeminas.bancomonetario.exception.BancoMonetarioException;
import br.edu.ifsuldeminas.bancomonetario.model.Cliente;
import br.edu.ifsuldeminas.bancomonetario.model.Conta;
import br.edu.ifsuldeminas.bancomonetario.model.Transacao;
import br.edu.ifsuldeminas.bancomonetario.repository.ContaRepository;

import java.time.LocalDate;
import java.util.List;

public class ContaService {

    private static final String STATUS_ATIVA = "ATIVA";
    private static final String STATUS_ENCERRADA = "ENCERRADA";

    private final ContaRepository contaRepository;
    private final ClienteService clienteService;
    private final TransacaoService transacaoService;

    public ContaService(ContaRepository contaRepository, ClienteService clienteService, TransacaoService transacaoService) {
        this.contaRepository = contaRepository;
        this.clienteService = clienteService;
        this.transacaoService = transacaoService;
    }

    public Conta abrirConta(String agencia, String tipoConta, Cliente cliente) {
        if (cliente == null || !clienteService.clienteExiste(cliente.getIdCliente())) {
            throw new BancoMonetarioException("Conta so pode ser aberta para cliente cadastrado.");
        }
        Conta conta = new Conta(0, agencia, 0.0, tipoConta, STATUS_ATIVA, LocalDate.now(), cliente);
        return contaRepository.salvar(conta);
    }

    public List<Conta> listarContas() {
        return contaRepository.listarTodas();
    }

    public Conta buscarContaPorNumero(int numeroConta) {
        return contaRepository.buscarPorNumero(numeroConta)
                .orElseThrow(() -> new BancoMonetarioException("Conta nao encontrada."));
    }

    public Conta atualizarDadosDaConta(int numeroConta, String agencia, String tipoConta) {
        Conta conta = buscarContaPorNumero(numeroConta);
        conta.setAgencia(agencia);
        conta.setTipoConta(tipoConta);
        return contaRepository.salvar(conta);
    }

    public Conta encerrarConta(int numeroConta) {
        Conta conta = buscarContaPorNumero(numeroConta);
        conta.setStatusConta(STATUS_ENCERRADA);
        return contaRepository.salvar(conta);
    }

    public Transacao realizarDeposito(int numeroConta, double valor) {
        validarValorPositivo(valor);
        Conta conta = buscarContaPorNumero(numeroConta);
        validarContaAtiva(conta);
        conta.setSaldo(conta.getSaldo() + valor);
        contaRepository.salvar(conta);
        return transacaoService.registrarDeposito(conta, valor);
    }

    public Transacao realizarSaque(int numeroConta, double valor) {
        validarValorPositivo(valor);
        Conta conta = buscarContaPorNumero(numeroConta);
        validarContaAtiva(conta);
        if (conta.getSaldo() < valor) {
            throw new BancoMonetarioException("Saldo insuficiente para saque.");
        }
        conta.setSaldo(conta.getSaldo() - valor);
        contaRepository.salvar(conta);
        return transacaoService.registrarSaque(conta, valor);
    }

    public Transacao realizarTransferencia(int numeroOrigem, int numeroDestino, double valor) {
        validarValorPositivo(valor);
        Conta origem = buscarContaPorNumero(numeroOrigem);
        Conta destino = buscarContaPorNumero(numeroDestino);
        validarContaAtiva(origem);
        validarContaAtiva(destino);
        if (origem.getSaldo() < valor) {
            throw new BancoMonetarioException("Saldo insuficiente para transferencia.");
        }
        origem.setSaldo(origem.getSaldo() - valor);
        destino.setSaldo(destino.getSaldo() + valor);
        contaRepository.salvar(origem);
        contaRepository.salvar(destino);
        return transacaoService.registrarTransferencia(origem, destino, valor);
    }

    public double consultarSaldo(int numeroConta) {
        return buscarContaPorNumero(numeroConta).getSaldo();
    }

    public List<Transacao> listarExtrato(int numeroConta) {
        Conta conta = buscarContaPorNumero(numeroConta);
        return transacaoService.listarExtratoDaConta(conta);
    }

    private void validarContaAtiva(Conta conta) {
        if (!conta.isAtiva()) {
            throw new BancoMonetarioException("Conta encerrada nao pode realizar operacoes.");
        }
    }

    private void validarValorPositivo(double valor) {
        if (valor <= 0) {
            throw new BancoMonetarioException("Valor deve ser maior que zero.");
        }
    }
}
