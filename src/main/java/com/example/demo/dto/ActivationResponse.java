
package com.example.demo.dto;

public class ActivationResponse {

    private String message;

    public ActivationResponse() {
    }

    public ActivationResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
