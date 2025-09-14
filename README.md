# 💸 Aplicativo de Controle de Transações

Este projeto é um sistema bancário simples desenvolvido em Java, com foco em operações de conta e investimentos. Ele simula funcionalidades básicas de um banco digital, permitindo a criação de contas, depósitos, saques, transferências e gerenciamento de investimentos.

## 🚀 Funcionalidades

- **Criação de contas com múltiplas chaves Pix**
- **Depósito e saque em contas**
- **Transferência entre contas via Pix**
- **Criação de investimentos com taxa personalizada**
- **Aplicação e resgate de investimentos**
- **Atualização automática de rendimentos**
- **Listagem de contas, investimentos e carteiras**
- **Histórico de transações financeiras**

## 🖥️ Tecnologias Utilizadas

- **Java 24**
- **Gradle** como sistema de build
- **Lombok** para simplificação de código (getters/setters)
- **IntelliJ IDEA** como ambiente de desenvolvimento recomendadoS

## 🧱 Estrutura do Projeto
```text
src/
└── main/
    └── java/
        └── org/
            ├── model/         # Modelos de dados: AccountWallet, InvestmentWallet, etc.
            ├── repository/    # Repositórios que gerenciam contas e investimentos
            └── exception/     # Exceções personalizadas para regras de negócio
