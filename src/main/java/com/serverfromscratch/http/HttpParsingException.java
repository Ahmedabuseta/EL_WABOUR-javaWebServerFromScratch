package com.serverfromscratch.http;

public class HttpParsingException extends Exception {
    private final HttpStatusCode errCode;

    public HttpParsingException(HttpStatusCode errCode) {
        super(errCode.MESSAGE);
        this.errCode = errCode;
    }
    
    public HttpStatusCode getErrCode(){
        return errCode;
    }

}
