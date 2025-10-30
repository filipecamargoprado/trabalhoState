// package com.lojavirtual;

import com.lojavirtual.context.Order;

/**
 * Classe Client: Simula as interações do usuário com o sistema de pedidos.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Simulação de um Pedido Bem-Sucedido ---");
        Order order1 = new Order();

        order1.pagar(); // Válido: Novo -> Pago
        order1.enviar(); // Válido: Pago -> Enviado
        order1.entregar(); // Válido: Enviado -> Entregue
        order1.cancelar(); // Inválido: Já foi entregue

        System.out.println("\n--- Simulação de um Pedido Cancelado ---");
        Order order2 = new Order();

        order2.enviar(); // Inválido: Não foi pago
        order2.pagar(); // Válido: Novo -> Pago
        order2.cancelar(); // Válido: Pago -> Cancelado
        order2.enviar(); // Inválido: Já foi cancelado

        System.out.println("\nStatus final do Pedido 1: " + order1.getCurrentStateName());
        System.out.println("Status final do Pedido 2: " + order2.getCurrentStateName());
    }
}