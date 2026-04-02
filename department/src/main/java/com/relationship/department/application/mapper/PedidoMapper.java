package com.relationship.department.application.mapper;

import com.relationship.department.domain.entity.Pedido;
import com.relationship.department.presentation.dto.request.PedidoRequestDTO;
import com.relationship.department.presentation.dto.response.PedidoResponseDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class PedidoMapper {

    public Pedido toEntity(PedidoRequestDTO pedidoRequestDTO){
        return new Pedido(
                pedidoRequestDTO.nome(),
                pedidoRequestDTO.descricao(),
                LocalDate.now()
        );
    }

    public PedidoResponseDTO toResponse(Pedido pedido){
        return new PedidoResponseDTO(
                pedido.getId(),
                pedido.getNome(),
                pedido.getDescricao(),
                pedido.getData_pedido(),
                pedido.getCliente().getNome()
        );
    }

}
