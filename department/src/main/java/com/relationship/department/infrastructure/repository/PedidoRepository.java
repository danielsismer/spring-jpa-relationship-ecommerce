package com.relationship.department.infrastructure.repository;

import com.relationship.department.domain.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    Optional<Pedido> findByIdAndDescricao(Long id, String descricao);

    List<Pedido> findByClienteId(Long clienteId);

    List<Pedido> findByClienteNomeContaining(String nome);
}
