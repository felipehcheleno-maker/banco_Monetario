# Banco Monetario

Sistema bancario simples desenvolvido como trabalho academico de Engenharia de Software.

## Contexto

O Banco Monetario e uma empresa ficticia do ramo de servicos financeiros. A organizacao possui processos parcialmente digitais, mas ainda enfrenta lentidao no atendimento, falta de integracao entre sistemas, dificuldade de controlar contas e transacoes, risco de erros financeiros e dificuldade para gerar relatorios.

## Objetivo

Automatizar os principais processos do Banco Monetario, melhorar o atendimento, reduzir erros em operacoes financeiras, integrar informacoes e facilitar consultas e relatorios.

## Tecnologias utilizadas

- Java 17
- Maven
- JUnit 5
- PlantUML
- Repositorios em memoria com colecoes Java

## Funcionalidades implementadas

- CRUD completo de clientes.
- CRUD completo de contas.
- Deposito em conta ativa.
- Saque com validacao de saldo.
- Transferencia entre contas ativas.
- Consulta de saldo.
- Registro automatico de transacoes.
- Consulta de extrato por conta.
- Menu simples no console.

## CRUDs implementados

### Cliente

- Cadastrar cliente.
- Listar clientes.
- Buscar cliente por ID.
- Buscar cliente por CPF.
- Editar cliente.
- Excluir cliente.

### Conta

- Abrir conta.
- Listar contas.
- Buscar conta por numero.
- Atualizar dados da conta.
- Encerrar conta.

## Regras de negocio atendidas

- CPF de cliente deve ser unico.
- Conta so pode ser aberta para cliente cadastrado.
- Conta inicia com status `ATIVA`.
- Conta encerrada nao pode realizar saque, deposito ou transferencia.
- Saque nao pode ser realizado com saldo insuficiente.
- Transferencia so ocorre entre contas ativas.
- Toda operacao financeira gera uma transacao registrada.
- O saldo e atualizado automaticamente apos deposito, saque ou transferencia.
- O sistema informa sucesso ou erro nas operacoes.

## Estrutura de pastas

```text
banco_Monetario/
+-- pom.xml
+-- README.md
+-- docs/
|   +-- documento-requisitos.md
|   +-- diagrama-caso-uso.puml
|   +-- diagrama-classes.puml
+-- src/main/java/br/edu/ifsuldeminas/bancomonetario/
|   +-- Main.java
|   +-- exception/
|   +-- model/
|   +-- repository/
|   +-- service/
+-- src/test/java/br/edu/ifsuldeminas/bancomonetario/
    +-- ClienteServiceTest.java
    +-- ContaServiceTest.java
    +-- TransacaoServiceTest.java
```

## Como executar o projeto

Compile o projeto:

```bash
mvn compile
```

Execute a aplicacao de console:

```bash
mvn exec:java
```

Tambem e possivel executar a classe `Main` pela IDE.

## Como rodar os testes

```bash
mvn test
```

## Testes criados

### ClienteServiceTest

- `deveCadastrarCliente`
- `naoDeveCadastrarClienteComCpfDuplicado`
- `deveEditarCliente`
- `deveExcluirCliente`
- `deveBuscarClientePorCpf`

### ContaServiceTest

- `deveAbrirContaParaClienteCadastrado`
- `deveRealizarDeposito`
- `deveRealizarSaque`
- `naoDeveSacarComSaldoInsuficiente`
- `deveEncerrarConta`
- `naoDeveOperarContaEncerrada`

### TransacaoServiceTest

- `deveRegistrarDeposito`
- `deveRegistrarSaque`
- `deveRegistrarTransferencia`
- `deveListarExtratoDaConta`

## Documentacao

- Documento de requisitos: `docs/documento-requisitos.md`
- Diagrama de caso de uso: `docs/diagrama-caso-uso.puml`
- Diagrama de classes: `docs/diagrama-classes.puml`

## Como gerar os diagramas PlantUML

Os arquivos `.puml` podem ser abertos em extensoes PlantUML para VS Code, IntelliJ IDEA ou em ferramentas online compativeis.

Tambem e possivel gerar imagens com o PlantUML instalado:

```bash
plantuml docs/diagrama-caso-uso.puml
plantuml docs/diagrama-classes.puml
```

## O que deve ser enviado ao professor

- Codigo-fonte completo do projeto.
- `README.md`.
- Pasta `docs/` com documento de requisitos e diagramas.
- Evidencia de execucao dos testes com `mvn test`.
- Historico de commits no Git.
