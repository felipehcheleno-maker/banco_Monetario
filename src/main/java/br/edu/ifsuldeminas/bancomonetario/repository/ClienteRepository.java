package br.edu.ifsuldeminas.bancomonetario.repository;

import br.edu.ifsuldeminas.bancomonetario.model.Cliente;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ClienteRepository {

    private final Map<Integer, Cliente> clientes = new LinkedHashMap<>();
    private int proximoId = 1;

    public Cliente salvar(Cliente cliente) {
        if (cliente.getIdCliente() == 0) {
            cliente.setIdCliente(proximoId++);
        }
        clientes.put(cliente.getIdCliente(), cliente);
        return cliente;
    }

    public List<Cliente> listarTodos() {
        return new ArrayList<>(clientes.values());
    }

    public Optional<Cliente> buscarPorId(int idCliente) {
        return Optional.ofNullable(clientes.get(idCliente));
    }

    public Optional<Cliente> buscarPorCpf(String cpf) {
        return clientes.values().stream()
                .filter(cliente -> cliente.getCpf().equals(cpf))
                .findFirst();
    }

    public void excluir(int idCliente) {
        clientes.remove(idCliente);
    }

    public boolean existePorId(int idCliente) {
        return clientes.containsKey(idCliente);
    }
}
