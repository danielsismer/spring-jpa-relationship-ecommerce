package com.relationship.department.application.service;

import com.relationship.department.application.mapper.ClienteMapper;
import com.relationship.department.domain.entity.Cliente;
import com.relationship.department.domain.exception.ClientNotFound;
import com.relationship.department.infrastructure.repository.ClienteRepository;
import com.relationship.department.presentation.dto.request.ClienteRequestDTO;
import com.relationship.department.presentation.dto.response.ClienteResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteMapper mapper;
    private final ClienteRepository repository;

    public ClienteResponseDTO save(ClienteRequestDTO clienteRequestDTO) {
        return mapper.toResponse(repository.save(mapper.toEntity(clienteRequestDTO)));
    }

    public List<ClienteResponseDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public ClienteResponseDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(ClientNotFound::new);
    }

    public ClienteResponseDTO update(ClienteRequestDTO clienteRequestDTO, Long id) {
        Cliente cliente = repository.findById(id)
                .orElseThrow(ClientNotFound::new);

        cliente.setNome(clienteRequestDTO.nome());
        cliente.setTelefone(clienteRequestDTO.telefone());

        return mapper.toResponse(repository.save(cliente));

    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
