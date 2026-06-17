package br.edu.ifsuldeminas.bancomonetario;

import br.edu.ifsuldeminas.bancomonetario.model.Cliente;
import br.edu.ifsuldeminas.bancomonetario.model.Conta;
import br.edu.ifsuldeminas.bancomonetario.model.Transacao;
import br.edu.ifsuldeminas.bancomonetario.repository.ClienteRepository;
import br.edu.ifsuldeminas.bancomonetario.repository.ContaRepository;
import br.edu.ifsuldeminas.bancomonetario.repository.TransacaoRepository;
import br.edu.ifsuldeminas.bancomonetario.service.ClienteService;
import br.edu.ifsuldeminas.bancomonetario.service.ContaService;
import br.edu.ifsuldeminas.bancomonetario.service.TransacaoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransacaoServiceTest {

    private ClienteService clienteService;
    private ContaService contaService;
    private TransacaoService transacaoService;

    @BeforeEach
    void setUp() {
        clienteService = new ClienteService(new ClienteRepository());
        transacaoService = new TransacaoService(new TransacaoRepository());
        contaService = new ContaService(new ContaRepository(), clienteService, transacaoService);
    }

    @Test
    void deveRegistrarDeposito() {
        Conta conta = abrirConta("11122233344");

        contaService.realizarDeposito(conta.getNumeroConta(), 100.0);

        List<Transacao> extrato = transacaoService.listarExtratoDaConta(conta);
        assertEquals(1, extrato.size());
        assertEquals("DEPOSITO", extrato.get(0).getTipoTransacao());
    }

    @Test
    void deveRegistrarSaque() {
        Conta conta = abrirConta("11122233344");
        contaService.realizarDeposito(conta.getNumeroConta(), 100.0);

        contaService.realizarSaque(conta.getNumeroConta(), 40.0);

        List<Transacao> extrato = transacaoService.listarExtratoDaConta(conta);
        assertEquals(2, extrato.size());
        assertEquals("SAQUE", extrato.get(1).getTipoTransacao());
    }

    @Test
    void deveRegistrarTransferencia() {
        Conta origem = abrirConta("11122233344");
        Conta destino = abrirConta("55566677788");
        contaService.realizarDeposito(origem.getNumeroConta(), 100.0);

        contaService.realizarTransferencia(origem.getNumeroConta(), destino.getNumeroConta(), 30.0);

        List<Transacao> extratoOrigem = transacaoService.listarExtratoDaConta(origem);
        assertEquals("TRANSFERENCIA", extratoOrigem.get(1).getTipoTransacao());
        assertEquals(70.0, contaService.consultarSaldo(origem.getNumeroConta()));
        assertEquals(30.0, contaService.consultarSaldo(destino.getNumeroConta()));
    }

    @Test
    void deveListarExtratoDaConta() {
        Conta conta = abrirConta("11122233344");
        contaService.realizarDeposito(conta.getNumeroConta(), 100.0);
        contaService.realizarSaque(conta.getNumeroConta(), 20.0);

        List<Transacao> extrato = contaService.listarExtrato(conta.getNumeroConta());

        assertEquals(2, extrato.size());
    }

    private Conta abrirConta(String cpf) {
        Cliente cliente = clienteService.cadastrarCliente(
                new Cliente(0, "Cliente " + cpf, cpf, "35999999999", "cliente@email.com", "Rua Central",
                        LocalDate.of(1995, 1, 10)));
        return contaService.abrirConta("0001", "CORRENTE", cliente);
    }
}
