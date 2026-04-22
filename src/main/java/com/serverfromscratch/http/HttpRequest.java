package com.serverfromscratch.http;

public class HttpRequest extends HttpMessage {
    private HttpMethods method;
    private String requestTarget;
    private String httpVersion;

    HttpRequest(){};

    void setMethod(String methodName) throws HttpParsingException{
        for( HttpMethods method: HttpMethods.values()){
            if(methodName.equals(method.name())){
                this.method = method;
                return;
            }
        }
        throw new HttpParsingException(HttpStatusCode.SERVER_ERROR_501_NOT_IMPLEMENTED_YET);
        

    }

    public HttpMethods getMethod(){
        return this.method;
    } 

}
