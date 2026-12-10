Sistema de Gerenciamento de Pedidos ☕

Projeto desenvolvido em Java com o objetivo de praticar e consolidar os fundamentos da Programação Orientada a Objetos (POO).

A aplicação simula um sistema de gerenciamento de pedidos, permitindo cadastrar clientes, criar pedidos, adicionar produtos com suas respectivas quantidades e preços e calcular automaticamente o valor total da compra.

🚀 Funcionalidades
Cadastro de clientes: Armazenamento de nome, e-mail e data de nascimento.
Criação de pedidos: Registro de pedidos com data e status.
Cadastro de produtos: Adição de diferentes produtos a um pedido.
Gerenciamento de itens: Associação entre produtos, preços e quantidades.
Cálculo de subtotal: Cálculo automático do subtotal de cada item.
Cálculo do valor total: Soma dos subtotais de todos os itens do pedido.
Resumo do pedido: Exibição dos dados do cliente, informações do pedido e produtos adicionados.
🛠️ Tecnologias utilizadas
Java
Java Time API (LocalDate e LocalDateTime)
Java Collections Framework (List e ArrayList)
Enumerações (Enum)
📚 Conceitos de Programação Orientada a Objetos aplicados

Durante o desenvolvimento, foram trabalhados os seguintes conceitos:

Encapsulamento: Utilização de atributos privados e métodos getters e setters.
Composição: Um pedido possui uma lista de itens.
Associação: Um pedido está associado a um cliente.
Enumerações: Utilização de Enum para representar os possíveis status de um pedido.
Coleções: Utilização de ArrayList para armazenar os itens do pedido.
Construtores: Inicialização dos objetos com seus respectivos atributos.
Sobrescrita de métodos: Implementação do método toString() para personalizar a apresentação dos objetos.
Responsabilidade das classes: Separação das funcionalidades de acordo com a responsabilidade de cada entidade.
📂 Estrutura do projeto
text
src
├── application
│   └── Program.java
│
└── model
    ├── entities
    │   ├── Client.java
    │   ├── Order.java
    │   ├── OrderItem.java
    │   └── Product.java
    │
    └── enums
        └── OrderStatus.java

📦 Status dos pedidos

O projeto utiliza uma enumeração (OrderStatus) para representar os possíveis estados de um pedido:

PENDING_PAYMENT – Aguardando pagamento.
PROCESSING – Em processamento.
SHIPPED – Enviado.
DELIVERED – Entregue.
💻 Como executar o projeto
Clone este repositório:
bash
git clone https://github.com/SEU_USUARIO/java-order-management-system.git

Abra o projeto em sua IDE Java de preferência (IntelliJ IDEA, Eclipse ou VS Code).
Certifique-se de ter o JDK instalado e configurado.
Localize a classe Program.java, dentro do pacote application.
Execute o método main() e siga as instruções apresentadas no console.
🖥️ Exemplo de execução
text
Enter the client data:
Name:
John Smith
Email:
john@email.com
Birth date (DD/MM/YYYY):
15/05/1995

Enter order data:
Status:
PROCESSING

How many items to this order?
2

Enter #1 item data:
Product name:
Laptop
Product price:
3500.00
Quantity:
1

Enter #2 item data:
Product name:
Mouse
Product price:
120.00
Quantity:
2

ORDER SUMMARY
Moment: 09/12/2026 15:30
Status: PROCESSING
Client: John Smith

ORDER ITEMS:
Laptop, R$ 3500.0, Quantity: 1, Subtotal: R$ 3500.0
Mouse, R$ 120.0, Quantity: 2, Subtotal: R$ 240.0

Total Price: $3740.00


Observação: Os dados apresentados são ilustrativos. A data e o horário do pedido são gerados automaticamente.

🎯 Objetivo do projeto

Este projeto faz parte do meu processo de aprendizado em desenvolvimento Java, com foco na compreensão dos fundamentos da Programação Orientada a Objetos e na construção de aplicações com responsabilidades bem definidas.

O desenvolvimento permite colocar em prática a criação de classes, instanciação de objetos, relacionamentos entre entidades, manipulação de coleções e implementação de regras de negócio.

Projeto desenvolvido durante meus estudos de Java, com foco em Programação Orientada a Objetos e boas práticas de desenvolvimento de software.
