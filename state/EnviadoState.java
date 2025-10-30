// package com.lojavirtual.state;

import com.lojavirtual.context.Order;

public class EnviadoState implements IOrderState {
    private final Order order;

    public EnviadoState(Order order) {
        this.order = order;
    }

    @Override
    public void pagar() {
        System.out.println("ERRO: O pedido já foi pago e enviado.");
    }

    @Override
    public void enviar() {
        System.out.println("ERRO: O pedido já foi enviado.");
    }

    @Override
    public void entregar() {
        System.out.println("Pedido entregue ao cliente. Alterando estado para 'Entregue'.");
        order.setState(new EntregueState(order));
    }

    @Override
    public void cancelar() {
        System.out.println("ERRO: Não é possível cancelar um pedido que já está em trânsito.");
    }
}