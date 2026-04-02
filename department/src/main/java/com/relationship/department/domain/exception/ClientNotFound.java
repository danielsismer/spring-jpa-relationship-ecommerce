package com.relationship.department.domain.exception;

public class ClientNotFound extends RuntimeException{
    public ClientNotFound(){
        super("Cliente não encontrado.");
    }
}
