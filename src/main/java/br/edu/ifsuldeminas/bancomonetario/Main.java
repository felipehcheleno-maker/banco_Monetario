package br.edu.ifsuldeminas.bancomonetario;

import br.edu.ifsuldeminas.bancomonetario.exception.BancoMonetarioException;
import br.edu.ifsuldeminas.bancomonetario.model.Cliente;
import br.edu.ifsuldeminas.bancomonetario.repository.ClienteRepository;
import br.edu.ifsuldeminas.bancomonetario.repository.ContaRepository;
import br.edu.ifsuldeminas.bancomonetario.repository.TransacaoRepository;
import br.edu.ifsuldeminas.bancomonetario.service.ClienteService;
import br.edu.ifsuldeminas.bancomonetario.service.ContaService;
import br.edu.ifsuldeminas.bancomonetario.service.TransacaoService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    private static final Scanner SCANNER = new Scanner(System.in);

    private final ClienteService clienteService;
    private final ContaService contaService;

    public Main() {
        ClienteRepository clienteRepository = new ClienteRepository();
        ContaRepository contaRepository = new ContaRepository();
        TransacaoRepository transacaoRepository = new TransacaoRepository();
        TransacaoService transacaoService = new TransacaoService(transacaoRepository);
        this.clienteService = new ClienteService(clienteRepository);
        this.contaService = new ContaService(contaRepository, clienteService, transacaoService);
    }

    public static void main(String[] args) {
        new Main().executar();
    }

    private void executar() {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Opcao: ");
            try {
                executarOpcao(opcao);
            } catch (BancoMonetarioException ex) {
                System.out.println("Erro: " + ex.getMessage());
            }
        } while (opcao != 0);
    }

    private void exibirMenu() {
        System.out.println();
        System.out.println("=== Banco Monetario ===");
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Listar clientes");
        System.out.println("3 - Buscar cliente por CPF");
        System.out.println("4 - Editar cliente");
        System.out.println("5 - Excluir cliente");
        System.out.println("6 - Abrir conta");
        System.out.println("7 - Listar contas");
        System.out.println("8 - Buscar conta");
        System.out.println("9 - Atualizar conta");
        System.out.println("10 - Encerrar conta");
        System.out.println("11 - Depositar");
        System.out.println("12 - Sacar");
        System.out.println("13 - Transferir");
        System.out.println("14 - Consultar saldo");
        System.out.println("15 - Consultar extrato");
        System.out.println("0 - Sair");
    }

    private void executarOpcao(int opcao) {
        switch (opcao) {
            case 1 -> cadastrarCliente();
            case 2 -> clienteService.listarClientes().forEach(System.out::println);
            case 3 -> buscarClientePorCpf();
            case 4 -> editarCliente();
            case 5 -> excluirCliente();
            case 6 -> abrirConta();
            case 7 -> contaService.listarContas().forEach(System.out::println);
            case 8 -> buscarConta();
            case 9 -> atualizarConta();
            case 10 -> encerrarConta();
            case 11 -> depositar();
            case 12 -> sacar();
            case 13 -> transferir();
            case 14 -> consultarSaldo();
            case 15 -> consultarExtrato();
            case 0 -> System.out.println("Sistema encerrado.");
            default -> System.out.println("Opcao invalida.");
        }
    }

    private void cadastrarCliente() {
        Cliente cliente = new Cliente(
                0,
                lerTexto("Nome: "),
                lerTexto("CPF: "),
                lerTexto("Telefone: "),
                lerTexto("Email: "),
                lerTexto("Endereco: "),
                lerData("Data de nascimento (AAAA-MM-DD): "));
        clienteService.cadastrarCliente(cliente);
        System.out.println("Cliente cadastrado com sucesso.");
    }

    private void buscarClientePorCpf() {
        Cliente cliente = clienteService.buscarClientePorCpf(lerTexto("CPF: "));
        System.out.println(cliente);
    }

    private void editarCliente() {
        int idCliente = lerInteiro("ID do cliente: ");
        Cliente cliente = new Cliente(
                idCliente,
                lerTexto("Novo nome: "),
                lerTexto("Novo CPF: "),
                lerTexto("Novo telefone: "),
                lerTexto("Novo email: "),
                lerTexto("Novo endereco: "),
                lerData("Nova data de nascimento (AAAA-MM-DD): "));
        clienteService.editarCliente(idCliente, cliente);
        System.out.println("Cliente atualizado com sucesso.");
    }

    private void excluirCliente() {
        clienteService.excluirCliente(lerInteiro("ID do cliente: "));
        System.out.println("Cliente excluido com sucesso.");
    }

    private void abrirConta() {
        int idCliente = lerInteiro("ID do cliente: ");
        Cliente cliente = clienteService.buscarClientePorId(idCliente);
        contaService.abrirConta(lerTexto("Agencia: "), lerTexto("Tipo da conta: "), cliente);
        System.out.println("Conta aberta com sucesso.");
    }

    private void buscarConta() {
        System.out.println(contaService.buscarContaPorNumero(lerInteiro("Numero da conta: ")));
    }

    private void atualizarConta() {
        int numeroConta = lerInteiro("Numero da conta: ");
        String agencia = lerTexto("Nova agencia: ");
        String tipoConta = lerTexto("Novo tipo da conta: ");
        contaService.atualizarDadosDaConta(numeroConta, agencia, tipoConta);
        System.out.println("Conta atualizada com sucesso.");
    }

    private void encerrarConta() {
        contaService.encerrarConta(lerInteiro("Numero da conta: "));
        System.out.println("Conta encerrada com sucesso.");
    }

    private void depositar() {
        contaService.realizarDeposito(lerInteiro("Numero da conta: "), lerDouble("Valor: "));
        System.out.println("Deposito realizado com sucesso.");
    }

    private void sacar() {
        contaService.realizarSaque(lerInteiro("Numero da conta: "), lerDouble("Valor: "));
        System.out.println("Saque realizado com sucesso.");
    }

    private void transferir() {
        int origem = lerInteiro("Conta origem: ");
        int destino = lerInteiro("Conta destino: ");
        double valor = lerDouble("Valor: ");
        contaService.realizarTransferencia(origem, destino, valor);
        System.out.println("Transferencia realizada com sucesso.");
    }

    private void consultarSaldo() {
        double saldo = contaService.consultarSaldo(lerInteiro("Numero da conta: "));
        System.out.printf("Saldo atual: R$ %.2f%n", saldo);
    }

    private void consultarExtrato() {
        contaService.listarExtrato(lerInteiro("Numero da conta: ")).forEach(System.out::println);
    }

    private String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return SCANNER.nextLine();
    }

    private LocalDate lerData(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = SCANNER.nextLine();
            try {
                return LocalDate.parse(texto);
            } catch (DateTimeParseException ex) {
                System.out.println("Data invalida. Use o formato AAAA-MM-DD. Exemplo: 1998-05-21.");
            }
        }
    }

    private int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        int valor = Integer.parseInt(SCANNER.nextLine());
        return valor;
    }

    private double lerDouble(String mensagem) {
        System.out.print(mensagem);
        double valor = Double.parseDouble(SCANNER.nextLine());
        return valor;
    }
}
