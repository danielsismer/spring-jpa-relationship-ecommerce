package com.relationship.department.application.service;

import com.relationship.department.application.mapper.PedidoMapper;
import com.relationship.department.domain.entity.Cliente;
import com.relationship.department.domain.entity.Pedido;
import com.relationship.department.domain.exception.ClientNotFound;
import com.relationship.department.domain.exception.PedidoNotFound;
import com.relationship.department.infrastructure.repository.ClienteRepository;
import com.relationship.department.infrastructure.repository.PedidoRepository;
import com.relationship.department.presentation.dto.request.PedidoRequestDTO;
import com.relationship.department.presentation.dto.response.PedidoResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoMapper mapper;
    private final PedidoRepository repository;
    private final ClienteRepository clienteRepository;

    public PedidoResponseDTO save(PedidoRequestDTO pedidoRequestDTO) {
        Cliente cliente = clienteRepository.findById(pedidoRequestDTO.cliente_id())
                .orElseThrow(ClientNotFound::new);

        Pedido pedido = mapper.toEntity(pedidoRequestDTO);

        pedido.setCliente(cliente);

        return mapper.toResponse(repository.save(pedido));
    }

    public List<PedidoResponseDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public PedidoResponseDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(PedidoNotFound::new);
    }

    public PedidoResponseDTO update(Long id, PedidoRequestDTO pedidoRequestDTO) {
        Cliente cliente = clienteRepository.findById(pedidoRequestDTO.cliente_id())
                .orElseThrow(ClientNotFound::new);

        Pedido pedido = repository.findById(id)
                .orElseThrow(PedidoNotFound::new);

        pedido.setCliente(cliente);
        pedido.setNome(pedidoRequestDTO.nome());
        pedido.setDescricao(pedido.getDescricao());

        return mapper.toResponse(repository.save(pedido));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public PedidoResponseDTO findByIdAndDescription(Long id, String descricao) {
        Pedido pedido = repository.findById(id)
                .orElseThrow(PedidoNotFound::new);

        return repository.findByIdAndDescricao(id, descricao)
                .map(mapper::toResponse)
                .orElseThrow();
    }

    public List<PedidoResponseDTO> buscarPorClienteId(Long clienteId) {
        return repository.findByClienteId(clienteId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public List<PedidoResponseDTO> findByClientName(String nome) {
        return repository.findByClienteNomeContaining(nome)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}
