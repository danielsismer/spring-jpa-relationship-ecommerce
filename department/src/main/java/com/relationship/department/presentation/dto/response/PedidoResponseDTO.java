package com.relationship.department.presentation.dto.response;

import java.time.LocalDate;

public record PedidoResponseDTO (
        Long id,
        String nome,
        String descricao,
        LocalDate data_pedido,
        String nome_cliente
){
}
