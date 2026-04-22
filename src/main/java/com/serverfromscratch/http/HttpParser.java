package com.serverfromscratch.http;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HttpParser {
    private final static Logger LOGGER = LoggerFactory.getLogger(HttpParser.class);
    public static final int SP = 0x20; // 32
    public static final int CR = 0x0D; // 13
    public static final int LF = 0x0A; // 10

    public HttpRequest parseHttpRequest(InputStream inputStream) throws HttpParsingException {
        InputStreamReader reader = new InputStreamReader(inputStream, StandardCharsets.US_ASCII);

        HttpRequest request = new HttpRequest();

        try {
            parseRequestLine(reader, request);
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        parseHeasders(reader, request);
        parseBody(reader, request);
        return request;
    }

    private void parseRequestLine(InputStreamReader reader, HttpRequest request) throws IOException, HttpParsingException {
        StringBuilder proccessingDataBuffer = new StringBuilder();
        boolean methodPass =false;
        boolean requestTargetPass = false;

        int _byte;
        while ((_byte = reader.read()) >= 0) {
            if (_byte == CR) {
                _byte = reader.read();
                if (_byte == LF) {
                    LOGGER.debug("request line VERSION to proccesss : {}", proccessingDataBuffer.toString());
                    if (!methodPass || !requestTargetPass) {
                        throw new HttpParsingException(HttpStatusCode.CLIENT_ERROR_400_BAD_REQUEST);
                    }
                    return;
                } else {
                    throw new HttpParsingException(HttpStatusCode.CLIENT_ERROR_400_BAD_REQUEST);
                }
            }
            if (_byte == SP) {
                if(!methodPass){
                    LOGGER.debug("request line METHOD to proccesss : {}", proccessingDataBuffer.toString());
                    request.setMethod(proccessingDataBuffer.toString());
                    methodPass = true;

                }else if(!requestTargetPass) {
                    LOGGER.debug("request line REQ_TARGET to proccesss : {}", proccessingDataBuffer.toString());
                    requestTargetPass =true;
                }else{
                    // LOGGER.debug("request line REQ_TARGET to proccesss : {}",proccessingDataBuffer);
                    throw new HttpParsingException(HttpStatusCode.CLIENT_ERROR_400_BAD_REQUEST);
                }
                proccessingDataBuffer.delete(0, proccessingDataBuffer.length());
            } else {
                proccessingDataBuffer.append((char) _byte);
                if(!methodPass){
                    if(proccessingDataBuffer.length() > HttpMethods.MAXLENGTH){
                        LOGGER.debug("request line REQ_TARGET to proccesss : {}", proccessingDataBuffer.toString());                        
                        throw new HttpParsingException(HttpStatusCode.CLIENT_ERROR_401_METHOD_NOT_ALLOWED);
                    }
                }
            }

        }

    }

    private void parseHeasders(InputStreamReader reader, HttpRequest request) {
    }

    private void parseBody(InputStreamReader reader, HttpRequest request) {

    }
}
