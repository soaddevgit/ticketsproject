package com.noticketmaster.noticket.dto;

import java.time.LocalDateTime;

public class ErrorResponseDTO {
    private String message;
    private int status;
    private LocalDateTime time;
    public ErrorResponseDTO(String message, int status) {
        this.message = message;
        this.status = status;
        this.time = LocalDateTime.now();
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public int getStatus() {
        return status;
    }
    public void setStatus(int status) {
        this.status = status;
    }
    public LocalDateTime getTime() {
        return time;
    }
    public void setTime(LocalDateTime time) {
        this.time = time;
    }

}
