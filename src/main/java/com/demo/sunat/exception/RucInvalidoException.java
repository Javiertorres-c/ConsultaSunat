package com.demo.sunat.exception;
//RuntimeException--> chequeada se obligan a implementarlas porque el sistema no puede seguir
public class RucInvalidoException extends RuntimeException{

    public RucInvalidoException(String message) {
        super(message);
    }
}
