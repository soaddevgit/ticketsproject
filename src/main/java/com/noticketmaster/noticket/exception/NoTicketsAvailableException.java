package com.noticketmaster.noticket.exception;

public class NoTicketsAvailableException extends RuntimeException{

    public NoTicketsAvailableException(String text){
        super(text);
    }
}
