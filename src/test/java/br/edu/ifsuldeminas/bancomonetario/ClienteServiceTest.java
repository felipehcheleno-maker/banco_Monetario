package br.edu.ifsuldeminas.bancomonetario;

import br.edu.ifsuldeminas.bancomonetario.exception.BancoMonetarioException;
import br.edu.ifsuldeminas.bancomonetario.model.Cliente;
import br.edu.ifsuldeminas.bancomonetario.repository.ClienteRepository;
import br.edu.ifsuldeminas.bancomonetario.service.ClienteService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ClienteServiceTest {

    private ClienteService clienteService;

    @BeforeEach
    void setUp() {
        clienteService = new ClienteService(new ClienteRepository());
    }

    @Test
    void deveCadastrarCliente() {
        Cliente cliente = clienteService.cadastrarCliente(criarCliente("Maria Silva", "11122233344"));

        assertEquals(1, cliente.getIdCliente());
        assertEquals("Maria Silva", cliente.getNome());
    }

    @Test
    void naoDeveCadastrarClienteComCpfDuplicado() {
        clienteService.cadastrarCliente(criarCliente("Maria Silva", "11122233344"));

        assertThrows(BancoMonetarioException.class,
                () -> clienteService.cadastrarCliente(criarCliente("Joao Santos", "11122233344")));
    }

    @Test
    void deveEditarCliente() {
        Cliente cliente = clienteService.cadastrarCliente(criarCliente("Maria Silva", "11122233344"));
        Cliente atualizado = criarCliente("Maria Souza", "55566677788");

        clienteService.editarCliente(cliente.getIdCliente(), atualizado);

        assertEquals("Maria Souza", clienteService.buscarClientePorId(cliente.getIdCliente()).getNome());
        assertEquals("55566677788", clienteService.buscarClientePorId(cliente.getIdCliente()).getCpf());
    }

    @Test
    void deveExcluirCliente() {
        Cliente cliente = clienteService.cadastrarCliente(criarCliente("Maria Silva", "11122233344"));

        clienteService.excluirCliente(cliente.getIdCliente());

        assertThrows(BancoMonetarioException.class,
                () -> clienteService.buscarClientePorId(cliente.getIdCliente()));
    }

    @Test
    void deveBuscarClientePorCpf() {
        clienteService.cadastrarCliente(criarCliente("Maria Silva", "11122233344"));

        Cliente cliente = clienteService.buscarClientePorCpf("11122233344");

        assertEquals("Maria Silva", cliente.getNome());
    }

    private Cliente criarCliente(String nome, String cpf) {
        return new Cliente(0, nome, cpf, "35999999999", "cliente@email.com", "Rua Central",
                LocalDate.of(1995, 1, 10));
    }
}
