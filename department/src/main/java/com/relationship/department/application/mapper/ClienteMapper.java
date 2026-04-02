package com.relationship.department.application.mapper;

import com.relationship.department.domain.entity.Cliente;
import com.relationship.department.presentation.dto.request.ClienteRequestDTO;
import com.relationship.department.presentation.dto.response.ClienteResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public Cliente toEntity(ClienteRequestDTO clienteRequestDTO){
        return new Cliente(
                clienteRequestDTO.nome(),
                clienteRequestDTO.telefone()
        );
    }

    public ClienteResponseDTO toResponse(Cliente cliente){
        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getTelefone(),
                cliente.getPedidos()
        );
    }
}
