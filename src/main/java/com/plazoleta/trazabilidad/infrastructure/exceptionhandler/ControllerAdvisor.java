package com.plazoleta.trazabilidad.infrastructure.exceptionhandler;

import com.plazoleta.trazabilidad.domain.exception.PedidoNoEncontradoException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class ControllerAdvisor {
    private static final String MESSAGE = "message";

    private ResponseEntity<Map<String, String>> buildResponse(String mensaje, HttpStatus status) {
        return new ResponseEntity<>(
                Collections.singletonMap(MESSAGE, mensaje),
                status
        );
    }

    @ExceptionHandler(PedidoNoEncontradoException.class)
    public ResponseEntity<Map<String, String>> handlePedidoNoEncontradoException(PedidoNoEncontradoException e) {
        return buildResponse(e.getMessage(), HttpStatus.NOT_FOUND);
    }

}
