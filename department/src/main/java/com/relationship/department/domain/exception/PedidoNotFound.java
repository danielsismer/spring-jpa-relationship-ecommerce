package com.relationship.department.domain.exception;

public class PedidoNotFound extends RuntimeException{
    public PedidoNotFound(){
        super("Pedido não encontrado.");
    }
}
