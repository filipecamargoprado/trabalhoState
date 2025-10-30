# Sistema de Gestão de Pedidos com Padrão State

Este projeto é uma implementação do Padrão de Projeto Comportamental **State**. O objetivo é gerenciar o ciclo de vida de um pedido (`Order`) em um sistema de e-commerce, onde o comportamento do pedido muda drasticamente dependendo do seu estado atual (Novo, Pago, Enviado, etc.).

## O Problema

O ciclo de vida de um pedido pode ser complexo. Um pedido pode transitar por vários estados, e as ações permitidas em cada estado são diferentes. Por exemplo, só se pode `enviar()` um pedido que já foi `Pago`. Implementar essa lógica com condicionais (`if/else` ou `switch`) dentro da classe `Order` a tornaria uma "máquina de estados" gigante, difícil de ler, manter e estender.

## A Solução: Padrão de Projeto State

O padrão State resolve esse problema encapsulando todo o comportamento relacionado a um estado particular em seu próprio objeto.

-   A classe principal, `Order` (o **Contexto**), mantém uma referência a um objeto de estado (`IOrderState`).
-   Quando uma ação é solicitada (`pagar()`, `enviar()`), o `Order` delega essa ação para seu objeto de estado atual.
-   Cada objeto de estado concreto (`NovoState`, `PagoState`) implementa o comportamento específico para aquela ação e é responsável por transicionar o `Order` para o próximo estado.

Isso limpa a classe `Order`, elimina condicionais complexos e torna a adição de novos estados muito mais fácil.

## Diagrama de Classes da Arquitetura

O diagrama abaixo ilustra como o padrão State foi aplicado para gerenciar o ciclo de vida dos pedidos.

-   **Context (`Order`)**: A classe principal que contém uma referência para um `IOrderState`.
-   **State (`IOrderState`)**: A interface que define as ações que podem ser executadas.
-   **Concrete States (`NovoState`, `PagoState`, etc.)**: As implementações que fornecem o comportamento específico para cada estado e gerenciam as transições.

```mermaid
classDiagram
    direction TD

    class Order {
        <<Context>>
        -currentState: IOrderState
        +setState(IOrderState state)
        +pagar()
        +enviar()
        +entregar()
        +cancelar()
    }

    class IOrderState {
        <<Interface>>
        <<State>>
        +pagar()
        +enviar()
        +entregar()
        +cancelar()
    }

    Order o-- IOrderState : "state"

    class NovoState {
        <<ConcreteState>>
        +pagar()
        +cancelar()
    }
    class PagoState {
        <<ConcreteState>>
        +enviar()
        +cancelar()
    }
    class EnviadoState {
        <<ConcreteState>>
        +entregar()
    }
    class EntregueState {
        <<ConcreteState>>
    }
    class CanceladoState {
        <<ConcreteState>>
    }

    IOrderState <|.. NovoState
    IOrderState <|.. PagoState
    IOrderState <|.. EnviadoState
    IOrderState <|.. EntregueState
    IOrderState <|.. CanceladoState

    NovoState ..> PagoState : transition
    NovoState ..> CanceladoState : transition
    PagoState ..> EnviadoState : transition
    PagoState ..> CanceladoState : transition
    EnviadoState ..> EntregueState : transition

```

## Como Compilar e Executar

### Pré-requisitos
-   Java Development Kit (JDK) 11 ou superior.
-   Visual Studio Code com o **Extension Pack for Java**.

### Executando pelo VS Code (Recomendado)
1.  Abra a pasta raiz do projeto (`order-management-state`) no VS Code.
2.  Aguarde a extensão Java inicializar.
3.  Abra o arquivo `src/com/lojavirtual/Main.java`.
4.  Clique no botão **Run** que aparece acima do método `main`.
5.  A simulação do ciclo de vida dos pedidos será exibida no painel do Terminal.

### Executando Manualmente pelo Terminal
1.  Abra um terminal na pasta raiz do projeto.
2.  Compile todos os arquivos `.java`:
    ```sh
    javac -d bin src/com/lojavirtual/**/*.java
    ```
3.  Execute a classe principal:
    ```sh
    java -cp bin com.lojavirtual.Main
    ```
