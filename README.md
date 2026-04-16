# Cap 8 – Herança em Java | Fintech

Atividade prática do Capítulo 8 do curso de Java na FIAP, com foco em **herança e polimorfismo**. Evolução do projeto Fintech anterior, agora com hierarquia de classes: tipos de conta, tipos de produto/serviço, lançamentos financeiros e categorias de gasto usando herança.

## Tecnologias

- Java (IntelliJ IDEA)
- Paradigma Orientado a Objetos com Herança

## Estrutura do Projeto

```
src/br/com/fintech/
├── model/
│   ├── Pessoa.java               # Classe base para pessoas
│   ├── Cliente.java              # Herda de Pessoa – dados do cliente
│   ├── Conta.java                # Conta bancária base
│   ├── ContaCorrente.java        # Herda de Conta – com cheque especial
│   ├── ContaPoupanca.java        # Herda de Conta – com rendimento
│   ├── ProdutoServico.java       # Classe base de produtos e serviços
│   ├── Produto.java              # Herda de ProdutoServico
│   ├── Servico.java              # Herda de ProdutoServico
│   ├── Lancamento.java           # Base para registros financeiros
│   ├── Receita.java              # Herda de Lancamento
│   ├── Despesa.java              # Herda de Lancamento
│   ├── Gasto.java                # Registro de gastos
│   ├── TipoGasto.java            # Categorias de gasto
│   ├── Catalogo.java             # Catálogo de produtos e serviços
│   └── CalculadoraFinanceira.java # Cálculos financeiros
└── view/
    ├── TesteCalculadora.java      # Testes da calculadora
    ├── TesteProdutosServicos.java # Testes de produtos e serviços
    └── TesteTipoGasto.java        # Testes de categorias de gasto
```

## Hierarquia de Classes

```
Pessoa
  └── Cliente

Conta
  ├── ContaCorrente   (+ cheque especial)
  └── ContaPoupanca   (+ taxa de rendimento)

ProdutoServico
  ├── Produto
  └── Servico

Lancamento
  ├── Receita
  └── Despesa
```

## Funcionalidades

- Criação de contas corrente e poupança com comportamentos específicos
- Uso do cheque especial na ContaCorrente
- Rendimento automático na ContaPoupanca
- Catálogo de produtos e serviços com polimorfismo
- Calculadora financeira com juros compostos e simulações
- Registro de receitas e despesas com herança de Lancamento

## Como Executar

1. Abra o projeto no IntelliJ IDEA
2. Execute qualquer uma das classes `Teste*.java` na pasta `view/`
3. Apenas JDK instalado é necessário

## Conceitos Abordados

- Herança com `extends`
- Sobrescrita de métodos (`@Override`)
- Chamada ao construtor pai com `super()`
- Polimorfismo e reaproveitamento de código
- Visibilidade `protected`
- Hierarquia de classes em domínio financeiro
