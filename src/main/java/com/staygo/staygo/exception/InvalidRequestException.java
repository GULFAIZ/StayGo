package com.staygo.staygo.exception;

public class InvalidRequestException extends RuntimeException{
    public InvalidRequestException(String message){
        super (message);
    }
}
