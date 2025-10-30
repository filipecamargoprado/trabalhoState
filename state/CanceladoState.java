// package com.lojavirtual.state;

import com.lojavirtual.context.Order;

public class CanceladoState implements IOrderState {
    private final Order order;

    public CanceladoState(Order order) {
        this.order = order;
    }

    private void printFinalStateError() {
        System.out.println("ERRO: O pedido está cancelado. Nenhuma outra ação é possível.");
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