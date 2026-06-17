# Documento de Requisitos - Banco Monetario

## 1. Introducao

Este documento apresenta os requisitos do sistema Banco Monetario, uma aplicacao academica criada para apoiar processos basicos de uma instituicao financeira ficticia.

## 2. Visao geral do documento

O documento descreve o contexto da empresa, usuarios do sistema, requisitos funcionais, requisitos nao funcionais e regras de negocio. Ele serve como referencia para o desenvolvimento do MVP em Java.

## 3. Convencoes, termos e abreviacoes

- RF: Requisito funcional.
- NF: Requisito nao funcional.
- CRUD: Criar, consultar, atualizar e excluir registros.
- MVP: Produto minimo viavel.
- CPF: Cadastro de Pessoa Fisica.

## 4. Descricao geral do sistema

O Banco Monetario e um sistema bancario simples para cadastro de clientes, abertura e gerenciamento de contas, operacoes financeiras basicas e consulta de transacoes.

## 5. Situacao atual da empresa

O Banco Monetario possui processos parcialmente digitais, mas ainda enfrenta lentidao no atendimento, sistemas pouco integrados, risco de erros em operacoes financeiras e dificuldade para gerar relatorios.

## 6. Objetivo do sistema

Automatizar processos principais do banco, melhorar o atendimento, reduzir erros financeiros, integrar informacoes e facilitar a consulta de dados e relatorios.

## 7. Usuarios do sistema

- Cliente: consulta saldo, extrato e realiza transferencias.
- Atendente: cadastra clientes, abre contas, realiza depositos e saques.
- Gerente: gerencia contas, usuarios e relatorios.
- Analista Financeiro: analisa transacoes e gera relatorios financeiros.

## 8. Requisitos funcionais

| Codigo | Nome | Descricao | Prioridade | Entrada/pre-condicao | Saida/pos-condicao |
|---|---|---|---|---|---|
| RF001 | Cadastrar cliente | Permitir cadastro de cliente. | Essencial | Dados do cliente e CPF unico. | Cliente cadastrado. |
| RF002 | Editar cliente | Permitir alteracao dos dados do cliente. | Essencial | Cliente existente. | Dados atualizados. |
| RF003 | Excluir cliente | Permitir exclusao de cliente. | Essencial | Cliente existente. | Cliente removido. |
| RF004 | Visualizar cliente | Permitir consulta de clientes. | Essencial | Cliente cadastrado. | Dados exibidos. |
| RF005 | Abrir conta bancaria | Criar conta para cliente cadastrado. | Essencial | Cliente existente. | Conta ativa criada. |
| RF006 | Encerrar conta bancaria | Alterar status da conta para encerrada. | Essencial | Conta existente. | Conta encerrada. |
| RF007 | Consultar contas | Listar ou buscar contas. | Essencial | Contas cadastradas. | Contas exibidas. |
| RF008 | Realizar deposito | Creditar valor em conta ativa. | Essencial | Conta ativa e valor positivo. | Saldo aumentado e transacao registrada. |
| RF009 | Realizar saque | Debitar valor de conta ativa. | Essencial | Conta ativa, valor positivo e saldo suficiente. | Saldo reduzido e transacao registrada. |
| RF010 | Realizar transferencia | Transferir valor entre contas ativas. | Essencial | Contas ativas e saldo suficiente. | Saldos atualizados e transacao registrada. |
| RF011 | Verificar saldo antes do saque | Validar saldo disponivel. | Essencial | Solicitacao de saque. | Saque autorizado ou negado. |
| RF012 | Verificar saldo antes da transferencia | Validar saldo antes de transferir. | Essencial | Solicitacao de transferencia. | Transferencia autorizada ou negada. |
| RF013 | Consultar saldo | Exibir saldo da conta. | Essencial | Conta existente. | Saldo exibido. |
| RF014 | Consultar extrato | Listar transacoes de uma conta. | Essencial | Conta existente. | Extrato exibido. |
| RF015 | Registrar transacoes | Registrar operacoes financeiras. | Essencial | Operacao realizada. | Transacao armazenada. |
| RF016 | Armazenar historico de transacoes | Manter historico em memoria. | Essencial | Transacoes registradas. | Historico consultavel. |
| RF017 | Cadastrar usuarios | Permitir cadastro de usuarios do sistema. | Desejavel | Dados do usuario. | Usuario cadastrado. |
| RF018 | Realizar login | Autenticar usuario. | Desejavel | Login e senha. | Acesso autorizado. |
| RF019 | Realizar logout | Encerrar sessao do usuario. | Desejavel | Usuario autenticado. | Sessao encerrada. |
| RF020 | Gerenciar usuarios | Alterar dados e permissoes. | Desejavel | Usuario existente. | Usuario atualizado. |
| RF021 | Definir permissoes | Controlar permissoes por cargo. | Desejavel | Usuario cadastrado. | Permissao definida. |
| RF022 | Gerar relatorios financeiros | Gerar relatorio financeiro. | Importante | Transacoes existentes. | Relatorio gerado. |
| RF023 | Gerar relatorios de contas | Gerar relatorio de contas. | Importante | Contas cadastradas. | Relatorio gerado. |
| RF024 | Gerar relatorios de clientes | Gerar relatorio de clientes. | Importante | Clientes cadastrados. | Relatorio gerado. |
| RF025 | Analisar transacoes | Permitir avaliacao das transacoes. | Importante | Transacoes registradas. | Analise realizada. |
| RF026 | Filtrar transacoes por periodo | Filtrar historico por datas. | Desejavel | Periodo informado. | Transacoes filtradas. |
| RF027 | Buscar clientes | Buscar cliente por ID ou CPF. | Essencial | Parametro de busca. | Cliente encontrado ou erro informado. |
| RF028 | Buscar contas | Buscar conta por numero. | Essencial | Numero da conta. | Conta encontrada ou erro informado. |
| RF029 | Atualizar saldo em tempo real | Atualizar saldo apos operacoes. | Essencial | Operacao financeira valida. | Saldo atualizado. |
| RF030 | Notificar operacoes | Informar sucesso ou erro. | Importante | Operacao solicitada. | Mensagem exibida. |
| RF031 | Consultar historico detalhado | Exibir detalhes das transacoes. | Importante | Conta existente. | Historico detalhado exibido. |
| RF032 | Exportar relatorios | Permitir exportacao futura de relatorios. | Desejavel | Relatorio gerado. | Relatorio exportado. |

## 9. Requisitos nao funcionais

| Codigo | Nome | Descricao |
|---|---|---|
| NF001 | Seguranca | O sistema deve prever autenticacao por login e senha. |
| NF002 | Desempenho | As operacoes devem responder em ate 2 segundos. |
| NF003 | Disponibilidade | O sistema deve ser planejado para disponibilidade continua. |
| NF004 | Integridade dos dados | O sistema deve manter consistencia nas operacoes financeiras. |
| NF005 | Usabilidade | A interface deve ser simples, amigavel e intuitiva. |

## 10. Regras de negocio

- CPF de cliente deve ser unico.
- Uma conta so pode ser aberta para um cliente cadastrado.
- Uma conta deve iniciar com status ATIVA.
- Uma conta encerrada nao pode realizar saque, deposito ou transferencia.
- Saque nao pode ser realizado se o saldo for insuficiente.
- Transferencia so pode ocorrer entre contas ativas.
- Toda operacao financeira deve gerar uma transacao registrada.
- O saldo deve ser atualizado automaticamente apos deposito, saque ou transferencia.
- O sistema deve informar sucesso ou erro nas operacoes.

## 11. Referencias

- Especificacao do trabalho no README.md.
- Documentacao oficial do Java 17.
- Documentacao oficial do Maven.
- Documentacao oficial do JUnit 5.
