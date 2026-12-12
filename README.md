# Sistema de Gerenciamento de Pedidos ☕

## Sobre o projeto

Projeto desenvolvido em Java com o objetivo de praticar e consolidar os fundamentos da Programação Orientada a Objetos (POO).

A aplicação simula um sistema de gerenciamento de pedidos, permitindo cadastrar clientes, criar pedidos, adicionar produtos com suas respectivas quantidades e preços e calcular automaticamente o valor total da compra.

## Funcionalidades

- **Cadastro de clientes:** armazenamento de nome, e-mail e data de nascimento.
- **Criação de pedidos:** registro de pedidos com data e status.
- **Cadastro de produtos:** adição de diferentes produtos a um pedido.
- **Gerenciamento de itens:** associação entre produtos, preços e quantidades.
- **Cálculo de subtotal:** cálculo automático do subtotal de cada item.
- **Cálculo do valor total:** soma dos subtotais de todos os itens do pedido.
- **Resumo do pedido:** exibição dos dados do cliente, informações do pedido e produtos adicionados.

## Conceitos de Programação Orientada a Objetos

Durante o desenvolvimento, foram trabalhados os seguintes conceitos:

- **Encapsulamento:** utilização de atributos privados e métodos getters e setters.
- **Composição:** um pedido possui uma lista de itens.
- **Associação:** um pedido está associado a um cliente.
- **Enumerações (Enum):** utilização de Enum para representar os possíveis status de um pedido.
- **Coleções:** utilização de `ArrayList` para armazenar os itens do pedido.
- **Construtores:** inicialização dos objetos com seus respectivos atributos.
- **Sobrescrita de métodos:** implementação do método `toString()` para personalizar a apresentação dos objetos.
- **Responsabilidade das classes:** separação das funcionalidades de acordo com a responsabilidade de cada entidade.

## Estrutura do projeto

```text
src/
├── application/
│   └── Program.java
│
└── model/
    ├── entities/
    │   ├── Client.java
    │   ├── Order.java
    │   ├── OrderItem.java
    │   └── Product.java
    │
    └── enums/
        └── OrderStatus.java
