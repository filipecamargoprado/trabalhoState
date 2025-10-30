// package com.lojavirtual.state;

import com.lojavirtual.context.Order;

public class NovoState implements IOrderState {
    private final Order order;

    public NovoState(Order order) {
        this.order = order;
    }

    @Override
    public void pagar() {
        System.out.println("Pagamento confirmado. Alterando estado para 'Pago'.");
        order.setState(new PagoState(order));
    }

    @Override
    public void enviar() {
        System.out.println("ERRO: Não é possível enviar um pedido que ainda não foi pago.");
    }

    @Override
    public void entregar() {
        System.out.println("ERRO: Não é possível entregar um pedido que não foi enviado.");
    }

    @Override
    public void cancelar() {
        System.out.println("Pedido cancelado com sucesso.");
        order.setState(new CanceladoState(order));
    }
}