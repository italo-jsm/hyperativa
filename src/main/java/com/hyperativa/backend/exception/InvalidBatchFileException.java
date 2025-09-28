package com.hyperativa.backend.exception;

public class InvalidBatchFileException extends RuntimeException{
    public InvalidBatchFileException(String msg){
        super(msg);
    }
}
