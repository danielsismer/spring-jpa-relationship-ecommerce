package com.relationship.department.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;

public record ClienteRequestDTO(

        @NotBlank
        String nome,

        @NotBlank
        String telefone
) {

}
