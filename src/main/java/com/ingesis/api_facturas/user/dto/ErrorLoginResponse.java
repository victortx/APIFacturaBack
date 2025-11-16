package com.ingesis.api_facturas.user.dto;

public class ErrorLoginResponse
{
    private String message;

    public ErrorLoginResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
