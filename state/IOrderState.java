// package com.lojavirtual.state;

/**
 * State: A interface que define os métodos de comportamento,
 * representando as ações que podem ser executadas em um pedido.
 */
public interface IOrderState {
    void pagar();
    void enviar();
    void entregar();
    void cancelar();
}