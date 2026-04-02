package com.relationship.department.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PedidoRequestDTO(
    @NotBlank
    String nome,
    @NotBlank
    String descricao,
    @NotNull
    Long cliente_id
) {
}
