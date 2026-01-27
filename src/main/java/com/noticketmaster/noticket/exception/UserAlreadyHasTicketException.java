package com.noticketmaster.noticket.exception;

public class UserAlreadyHasTicketException extends RuntimeException{

    public UserAlreadyHasTicketException(String text){
        super(text);
    }
}
