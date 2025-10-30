// package com.lojavirtual.state;

import com.lojavirtual.context.Order;

public class PagoState implements IOrderState {
    private final Order order;

    public PagoState(Order order) {
        this.order = order;
    }

    @Override
    public void pagar() {
        System.out.println("ERRO: O pedido já foi pago.");
    }

    @Override
    public void enviar() {
        System.out.println("Pedido enviado para o cliente. Alterando estado para 'Enviado'.");
        order.setState(new EnviadoState(order));
    }

    @Override
    public void entregar() {
        System.out.println("ERRO: Não é possível entregar um pedido que não foi enviado.");
    }

    @Override
    public void cancelar() {
        System.out.println("Pedido cancelado e pagamento estornado.");
        order.setState(new CanceladoState(order));
    }
}