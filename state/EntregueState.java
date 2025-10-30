// package com.lojavirtual.state;

import com.lojavirtual.context.Order;

public class EntregueState implements IOrderState {
    private final Order order;

    public EntregueState(Order order) {
        this.order = order;
    }

    private void printFinalStateError() {
        System.out.println("ERRO: O pedido já foi entregue e finalizado. Nenhuma outra ação é possível.");
    }

    @Override
    public void pagar() {
        printFinalStateError();
    }

    @Override
    public void enviar() {
        printFinalStateError();
    }

    @Override
    public void entregar() {
        printFinalStateError();
    }

    @Override
    public void cancelar() {
        printFinalStateError();
    }
}