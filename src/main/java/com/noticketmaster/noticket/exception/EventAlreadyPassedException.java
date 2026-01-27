package com.noticketmaster.noticket.exception;

public class EventAlreadyPassedException extends RuntimeException{

    public EventAlreadyPassedException(String text){
        super(text);
    }
}
