package br.edu.ifsuldeminas.bancomonetario.repository;

import br.edu.ifsuldeminas.bancomonetario.model.Conta;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ContaRepository {

    private final Map<Integer, Conta> contas = new LinkedHashMap<>();
    private int proximoNumero = 1001;

    public Conta salvar(Conta conta) {
        if (conta.getNumeroConta() == 0) {
            conta.setNumeroConta(proximoNumero++);
        }
        contas.put(conta.getNumeroConta(), conta);
        return conta;
    }

    public List<Conta> listarTodas() {
        return new ArrayList<>(contas.values());
    }

    public Optional<Conta> buscarPorNumero(int numeroConta) {
        return Optional.ofNullable(contas.get(numeroConta));
    }

    public boolean existePorNumero(int numeroConta) {
        return contas.containsKey(numeroConta);
    }
}
