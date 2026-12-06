
package com.example.Ecomerce_AuthService.model;

import java.time.Instant;

public class ErrorResponse {

    private Instant timeStamp;
    private String error;
    private String message;
    private String requestUri;

    public ErrorResponse() {
    }

    public ErrorResponse(Instant timeStamp, String error,
                         String message, String requestUri) {
        this.timeStamp = timeStamp;
        this.error = error;
        this.message = message;
        this.requestUri = requestUri;
    }

    public Instant getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(Instant timeStamp) {
        this.timeStamp = timeStamp;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getRequestUri() {
        return requestUri;
    }

    public void setRequestUri(String requestUri) {
        this.requestUri = requestUri;
    }
}
