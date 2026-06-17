package br.edu.ifsuldeminas.bancomonetario.service;

import br.edu.ifsuldeminas.bancomonetario.exception.BancoMonetarioException;
import br.edu.ifsuldeminas.bancomonetario.model.Cliente;
import br.edu.ifsuldeminas.bancomonetario.repository.ClienteRepository;

import java.util.List;

public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente cadastrarCliente(Cliente cliente) {
        validarCliente(cliente);
        if (clienteRepository.buscarPorCpf(cliente.getCpf()).isPresent()) {
            throw new BancoMonetarioException("CPF ja cadastrado.");
        }
        return clienteRepository.salvar(cliente);
    }

    public List<Cliente> listarClientes() {
        return clienteRepository.listarTodos();
    }

    public Cliente buscarClientePorId(int idCliente) {
        return clienteRepository.buscarPorId(idCliente)
                .orElseThrow(() -> new BancoMonetarioException("Cliente nao encontrado."));
    }

    public Cliente buscarClientePorCpf(String cpf) {
        return clienteRepository.buscarPorCpf(cpf)
                .orElseThrow(() -> new BancoMonetarioException("Cliente nao encontrado."));
    }

    public Cliente editarCliente(int idCliente, Cliente dadosAtualizados) {
        validarCliente(dadosAtualizados);
        Cliente cliente = buscarClientePorId(idCliente);

        clienteRepository.buscarPorCpf(dadosAtualizados.getCpf())
                .filter(clienteComCpf -> clienteComCpf.getIdCliente() != idCliente)
                .ifPresent(clienteComCpf -> {
                    throw new BancoMonetarioException("CPF ja cadastrado para outro cliente.");
                });

        cliente.setNome(dadosAtualizados.getNome());
        cliente.setCpf(dadosAtualizados.getCpf());
        cliente.setTelefone(dadosAtualizados.getTelefone());
        cliente.setEmail(dadosAtualizados.getEmail());
        cliente.setEndereco(dadosAtualizados.getEndereco());
        cliente.setDataNascimento(dadosAtualizados.getDataNascimento());
        return clienteRepository.salvar(cliente);
    }

    public void excluirCliente(int idCliente) {
        if (!clienteRepository.existePorId(idCliente)) {
            throw new BancoMonetarioException("Cliente nao encontrado.");
        }
        clienteRepository.excluir(idCliente);
    }

    public boolean clienteExiste(int idCliente) {
        return clienteRepository.existePorId(idCliente);
    }

    private void validarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new BancoMonetarioException("Cliente nao pode ser nulo.");
        }
        if (textoVazio(cliente.getNome()) || textoVazio(cliente.getCpf())) {
            throw new BancoMonetarioException("Nome e CPF sao obrigatorios.");
        }
    }

    private boolean textoVazio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }
}
