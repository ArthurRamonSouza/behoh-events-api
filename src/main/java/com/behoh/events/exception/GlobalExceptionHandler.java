package com.behoh.events.exception;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.springframework.web.servlet.NoHandlerFoundException;

import com.behoh.events.dto.error.ErrorResponse;

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusiness(BusinessException ex) {
        ErrorResponse erro = ErrorResponse.builder()
        .titulo("Regra de Negócio Violada")
        .status(HttpStatus.BAD_REQUEST.value())
        .timestamp(LocalDateTime.now())
        .mensagem(ex.getMessage())
        .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
        ErrorResponse erro = ErrorResponse.builder()
        .titulo("Recurso não encontrado")
        .status(HttpStatus.NOT_FOUND.value())
        .timestamp(LocalDateTime.now())
        .mensagem(ex.getMessage())
        .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        List<ErrorResponse.CampoErro> campos = ex.getBindingResult().getFieldErrors().stream()
        .map(f -> new ErrorResponse.CampoErro(f.getField(), f.getDefaultMessage()))
        .toList();

        ErrorResponse erro = ErrorResponse.builder()
        .titulo("Erro de validação nos campos")
        .status(HttpStatus.BAD_REQUEST.value())
        .timestamp(LocalDateTime.now())
        .mensagem("Um ou mais campos estão inválidos")
        .campos(campos)
        .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleConstraint(ConstraintViolationException ex) {
        ErrorResponse erro = ErrorResponse.builder()
        .titulo("Parâmetro inválido")
        .status(HttpStatus.BAD_REQUEST.value())
        .timestamp(LocalDateTime.now())
        .mensagem(ex.getMessage())
        .build();

        return ResponseEntity.badRequest().body(erro);
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ErrorResponse> handleNoHandlerFound(NoHandlerFoundException ex) {
        ErrorResponse erro = ErrorResponse.builder()
        .titulo("Caminho não encontrado")
        .status(HttpStatus.NOT_FOUND.value())
        .timestamp(LocalDateTime.now())
        .mensagem(String.format("A rota %s não foi encontrada. Verifique a URL (evite barras extras no final).", ex.getRequestURL()))
        .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex) {
        ErrorResponse erro = ErrorResponse.builder()
        .titulo("Erro interno no servidor")
        .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
        .timestamp(LocalDateTime.now())
        .mensagem("Ocorreu um erro inesperado. Tente novamente mais tarde.")
        .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro);
    }
}