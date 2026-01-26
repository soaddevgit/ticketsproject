package com.noticketmaster.noticket.exception;

public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(String text){
        super(text);
    }
}
