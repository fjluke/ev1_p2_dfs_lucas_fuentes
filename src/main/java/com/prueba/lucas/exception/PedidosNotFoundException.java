package com.prueba.lucas.exception;

public class PedidosNotFoundException extends RuntimeException {

    public PedidosNotFoundException(int id) {
        super("Pedido con id " + id + " no encontrado/a");
    }

}
