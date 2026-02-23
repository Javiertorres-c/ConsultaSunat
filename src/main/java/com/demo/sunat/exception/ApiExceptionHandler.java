package com.demo.sunat.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(RucInvalidoException.class)
    public Map<String, String>  rucInvalido(RucInvalidoException exception) {
        return Map.of("Message", exception.getMessage());
    }
    @ResponseStatus(HttpStatus.BAD_GATEWAY)
    @ExceptionHandler(RucProviderException.class)
    public Map<String, String>  proveedorFallo(RucProviderException exception) {
        return Map.of("Message", exception.getMessage());
    }
}
