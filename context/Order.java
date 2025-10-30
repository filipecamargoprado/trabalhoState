// package com.lojavirtual.context;

import com.lojavirtual.state.IOrderState;
import com.lojavirtual.state.NovoState;

/**
 * Contexto: A classe cujo comportamento muda de acordo com o seu estado.
 * Delega as chamadas de ação para o objeto de estado atual.
 */
public class Order {
    private IOrderState currentState;

    public Order() {
        // Todo pedido começa no estado "Novo"
        this.currentState = new NovoState(this);
        System.out.println("Novo pedido criado. Estado inicial: Novo");
    }

    // Método que permite que os objetos de estado mudem o estado do contexto.
    public void setState(IOrderState state) {
        this.currentState = state;
    }

    // Delega as ações para o objeto de estado atual.
    public void pagar() {
        currentState.pagar();
    }

    public void enviar() {
        currentState.enviar();
    }

    public void entregar() {
        currentState.entregar();
    }

    public void cancelar() {
        currentState.cancelar();
    }

    public String getCurrentStateName() {
        return currentState.getClass().getSimpleName();
    }
}