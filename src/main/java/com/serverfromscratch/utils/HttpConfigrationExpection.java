package com.serverfromscratch.utils;

public class HttpConfigrationExpection extends RuntimeException{

    public HttpConfigrationExpection() {
    }

    public HttpConfigrationExpection(String message) {
        super(message);
    }

    public HttpConfigrationExpection(Throwable cause) {
        super(cause);
    }

    public HttpConfigrationExpection(String message, Throwable cause) {
        super(message, cause);
    }

    public HttpConfigrationExpection(String message, Throwable cause, boolean enableSuppression,
            boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }


}
