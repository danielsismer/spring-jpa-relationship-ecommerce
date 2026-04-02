package com.relationship.department.presentation.controller;

import com.relationship.department.application.service.PedidoService;
import com.relationship.department.presentation.dto.request.PedidoRequestDTO;
import com.relationship.department.presentation.dto.response.PedidoResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService service;

    @PostMapping
    public ResponseEntity<PedidoResponseDTO> save(@RequestBody @Valid PedidoRequestDTO pedidoRequestDTO){
        return ResponseEntity
                .status(201)
                .body(service.save(pedidoRequestDTO));
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponseDTO>> findAll(){
        return ResponseEntity
                .status(200)
                .body(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity
                .status(200)
                .body(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> update(@RequestBody @Valid PedidoRequestDTO pedidoRequestDTO, @PathVariable Long id){
        return ResponseEntity
                .status(200)
                .body(service.update(id, pedidoRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity
                .noContent()
                .build();
    }

    @GetMapping("/filtro")
    public ResponseEntity<PedidoResponseDTO> findByIdAndDescription(
            @RequestParam Long id,
            @RequestParam String descricao
    ){
        return ResponseEntity
                .status(200)
                .body(service.findByIdAndDescription(id, descricao));
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<PedidoResponseDTO>> findByClientId(@PathVariable Long clienteId) {
        return ResponseEntity
                .status(200)
                .body(service.buscarPorClienteId(clienteId));
    }

    @GetMapping("/filtro/{nome}")
    public ResponseEntity<List<PedidoResponseDTO>> findByClientName(@PathVariable String nome){
        return ResponseEntity
                .status(200)
                .body(service.findByClientName(nome));
    }



}
