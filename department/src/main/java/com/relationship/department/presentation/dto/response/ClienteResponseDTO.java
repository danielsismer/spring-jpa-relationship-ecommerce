package com.relationship.department.presentation.dto.response;

import com.relationship.department.domain.entity.Pedido;

import java.time.LocalDate;
import java.util.List;

public record ClienteResponseDTO (
        Long id,
        String nome,
        String telefone,
        List<Pedido> pedidos
){
}
