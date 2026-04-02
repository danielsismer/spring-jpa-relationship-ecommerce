package com.relationship.department.presentation.handler;

import com.relationship.department.domain.exception.ClientNotFound;
import com.relationship.department.domain.exception.PedidoNotFound;
import com.relationship.department.presentation.dto.response.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalHandlerException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleMethodArgument(MethodArgumentNotValidException ex){
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult()
                .getFieldErrors()
                .forEach(
                        error -> {
                            errors.put(error.getField(), error.getDefaultMessage());
                        }
                );

        return buildResponse(HttpStatus.BAD_REQUEST, "Dados inválidos: verifique os campos obrigatórios.", errors);

    }

    @ExceptionHandler(ClientNotFound.class)
    public ResponseEntity<ErrorResponseDTO> handleDepartamentoNotFound(ClientNotFound ex){
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), null);
    }

    @ExceptionHandler(PedidoNotFound.class)
    public ResponseEntity<ErrorResponseDTO> handleFuncionarioNotFound(PedidoNotFound ex){
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), null);
    }

    public ResponseEntity<ErrorResponseDTO> buildResponse(HttpStatus status, String message, Map<String, String> errors){
        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(
                LocalDateTime.now(),
                message,
                status.value(),
                errors
        );
        return ResponseEntity.status(status).body(errorResponseDTO);
    }
}