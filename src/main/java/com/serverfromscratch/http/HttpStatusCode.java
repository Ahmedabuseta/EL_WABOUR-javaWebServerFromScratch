package com.serverfromscratch.http;

public enum HttpStatusCode {

    // CLIENTERRORS
    CLIENT_ERROR_400_BAD_REQUEST(400,"bad REQUEST"),
    CLIENT_ERROR_401_METHOD_NOT_ALLOWED(401,"method not allowed"),
    CLIENT_ERROR_414_YRI_TO_LONG(414,"uri too long"),
    // SERVER_ERRORS
    SERVER_ERROR_500_INTERNAL_ERROR(500,"internal server error"),
    SERVER_ERROR_501_NOT_IMPLEMENTED_YET(501,"not implemented yet"),

    ;
    
    
    public final int STATUS_CODE;
    public final String MESSAGE;

    HttpStatusCode(int SSTATUS_CODE, String MESSAGE){
        this.MESSAGE = MESSAGE;
        this.STATUS_CODE = SSTATUS_CODE;
    }

}
