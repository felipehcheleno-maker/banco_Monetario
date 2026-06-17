package br.edu.ifsuldeminas.bancomonetario;

import br.edu.ifsuldeminas.bancomonetario.exception.BancoMonetarioException;
import br.edu.ifsuldeminas.bancomonetario.model.Cliente;
import br.edu.ifsuldeminas.bancomonetario.model.Conta;
import br.edu.ifsuldeminas.bancomonetario.repository.ClienteRepository;
import br.edu.ifsuldeminas.bancomonetario.repository.ContaRepository;
import br.edu.ifsuldeminas.bancomonetario.repository.TransacaoRepository;
import br.edu.ifsuldeminas.bancomonetario.service.ClienteService;
import br.edu.ifsuldeminas.bancomonetario.service.ContaService;
import br.edu.ifsuldeminas.bancomonetario.service.TransacaoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ContaServiceTest {

    private ClienteService clienteService;
    private ContaService contaService;

    @BeforeEach
    void setUp() {
        clienteService = new ClienteService(new ClienteRepository());
        TransacaoService transacaoService = new TransacaoService(new TransacaoRepository());
        contaService = new ContaService(new ContaRepository(), clienteService, transacaoService);
    }

    @Test
    void deveAbrirContaParaClienteCadastrado() {
        Cliente cliente = clienteService.cadastrarCliente(criarCliente("11122233344"));

        Conta conta = contaService.abrirConta("0001", "CORRENTE", cliente);

        assertEquals(1001, conta.getNumeroConta());
        assertEquals("ATIVA", conta.getStatusConta());
    }

    @Test
    void deveRealizarDeposito() {
        Conta conta = abrirContaPadrao();

        contaService.realizarDeposito(conta.getNumeroConta(), 200.0);

        assertEquals(200.0, contaService.consultarSaldo(conta.getNumeroConta()));
    }

    @Test
    void deveRealizarSaque() {
        Conta conta = abrirContaPadrao();
        contaService.realizarDeposito(conta.getNumeroConta(), 200.0);

        contaService.realizarSaque(conta.getNumeroConta(), 50.0);

        assertEquals(150.0, contaService.consultarSaldo(conta.getNumeroConta()));
    }

    @Test
    void naoDeveSacarComSaldoInsuficiente() {
        Conta conta = abrirContaPadrao();

        assertThrows(BancoMonetarioException.class,
                () -> contaService.realizarSaque(conta.getNumeroConta(), 50.0));
    }

    @Test
    void deveEncerrarConta() {
        Conta conta = abrirContaPadrao();

        contaService.encerrarConta(conta.getNumeroConta());

        assertEquals("ENCERRADA", contaService.buscarContaPorNumero(conta.getNumeroConta()).getStatusConta());
    }

    @Test
    void naoDeveOperarContaEncerrada() {
        Conta conta = abrirContaPadrao();
        contaService.encerrarConta(conta.getNumeroConta());

        assertThrows(BancoMonetarioException.class,
                () -> contaService.realizarDeposito(conta.getNumeroConta(), 100.0));
    }

    private Conta abrirContaPadrao() {
        Cliente cliente = clienteService.cadastrarCliente(criarCliente("11122233344"));
        return contaService.abrirConta("0001", "CORRENTE", cliente);
    }

    private Cliente criarCliente(String cpf) {
        return new Cliente(0, "Maria Silva", cpf, "35999999999", "cliente@email.com", "Rua Central",
                LocalDate.of(1995, 1, 10));
    }
}
