package com.serverfromscratch.http;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;

@TestInstance(Lifecycle.PER_CLASS)
public class HttpParserTest {
    private HttpParser httpParser;
    @BeforeAll
    public void beforeClass(){
        httpParser = new HttpParser();
    }

    @Test
    void testParseHttpRequest() {
         HttpRequest request = null;
        try {
            request =  httpParser.parseHttpRequest(
            generateValidTestCase() );
        } catch (HttpParsingException e) {
            fail(e);
        }
       
        assertEquals(request.getMethod(), HttpMethods.GET);
    }
    
    @Test
    void testParseHttpRequestBadMethod() {
        try {
            httpParser.parseHttpRequest(generateBADTestCaseMethodName());
            fail("Exception was not thrown for a bad method");
        } catch (HttpParsingException e) {
            assertEquals(HttpStatusCode.SERVER_ERROR_501_NOT_IMPLEMENTED_YET, e.getErrCode());
        }
    } 
        @Test
    void testParseHttpRequestBadMethod2() {
        try {
            httpParser.parseHttpRequest(generateBADTestCaseMethodName2());
            fail("Exception was not thrown for a bad method LENGTH");
        } catch (HttpParsingException e) {
            assertEquals(HttpStatusCode.CLIENT_ERROR_401_METHOD_NOT_ALLOWED, e.getErrCode());
        }
    } 
    @Test
    void testParseHttpRequestReaquestLineInvNumItems1() {
        try {
            httpParser.parseHttpRequest(generateBADTestCaseReaquestLineInvNumItems1());
            fail("Exception was not thrown for a Invalid reaquest line number of item");
        } catch (HttpParsingException e) {
            assertEquals(HttpStatusCode.CLIENT_ERROR_400_BAD_REQUEST, e.getErrCode());
        }
    } 
    @Test
    void testParseHttpRequestReaquestLineEmpty() {
        try {
            httpParser.parseHttpRequest(generateBADTestCaseReaquestLineEmpty());
            fail("Exception was not thrown for a empty request line");
        } catch (HttpParsingException e) {
            assertEquals(HttpStatusCode.CLIENT_ERROR_400_BAD_REQUEST, e.getErrCode());
        }
    } 
        @Test
    void testParseHttpRequestOnlyCrNoLf() {
        try {
            httpParser.parseHttpRequest(generateBADTestCaseOnlyCrNoLf());
            fail("Exception was not thrown for a  request line has Only Cr No Lf");
        } catch (HttpParsingException e) {
            assertEquals(HttpStatusCode.CLIENT_ERROR_400_BAD_REQUEST, e.getErrCode());
        }
    } 
    private InputStream generateValidTestCase(){
        String rowData = "GET /favicon.ico HTTP/1.1\r\n" + //
                        "Host: localhost:8080\r\n" + //
                        "Connection: keep-alive\r\n" + //
                        "sec-ch-ua-platform: \"Windows\"\r\n" + //
                        "User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/146.0.0.0 Safari/537.36\r\n" + //
                        "sec-ch-ua: \"Chromium\";v=\"146\", \"Not-A.Brand\";v=\"24\", \"Brave\";v=\"146\"\r\n" + //
                        "sec-ch-ua-mobile: ?0\r\n" + //
                        "Accept: image/avif,image/webp,image/apng,image/svg+xml,image/*,*/*;q=0.8\r\n" + //
                        "Sec-GPC: 1\r\n" + //
                        "Accept-Language: en-US,en;q=0.7\r\n" + //
                        "Sec-Fetch-Site: same-origin\r\n" + //
                        "Sec-Fetch-Mode: no-cors\r\n" + //
                        "Sec-Fetch-Dest: image\r\n" + //
                        "Referer: http://localhost:8080/\r\n" + //
                        "Accept-Encoding: gzip, deflate, br, zstd";

        InputStream inputStream = new ByteArrayInputStream(
            rowData.getBytes(
                StandardCharsets.US_ASCII
            )
        );
        return inputStream;
    }
    private InputStream generateBADTestCaseMethodName(){
        String rowData = "SET /favicon.ico HTTP/1.1\r\n" + //
                        "Host: localhost:8080\r\n" + //
                        "Accept-Encoding: gzip, deflate, br, zstd";

        InputStream inputStream = new ByteArrayInputStream(
            rowData.getBytes(
                StandardCharsets.US_ASCII
            )
        );
        return inputStream;
    }

    private InputStream generateBADTestCaseMethodName2(){
        String rowData = "GETTT /favicon.ico HTTP/1.1\r\n" + //
                        "Host: localhost:8080\r\n" + //
                        "Accept-Encoding: gzip, deflate, br, zstd";

        InputStream inputStream = new ByteArrayInputStream(
            rowData.getBytes(
                StandardCharsets.US_ASCII
            )
        );
        return inputStream;
    }
    private InputStream generateBADTestCaseReaquestLineInvNumItems1(){
        String rowData = "GET /favicon.ico hooms HTTP/1.1\r\n" + //
                        "Host: localhost:8080\r\n" + //
                        "Accept-Encoding: gzip, deflate, br, zstd";

        InputStream inputStream = new ByteArrayInputStream(
            rowData.getBytes(
                StandardCharsets.US_ASCII
            )
        );
        return inputStream;
    }
    private InputStream generateBADTestCaseReaquestLineEmpty(){
        String rowData = "\r\n" + //
                        "Host: localhost:8080\r\n" + //
                        "Accept-Encoding: gzip, deflate, br, zstd";

        InputStream inputStream = new ByteArrayInputStream(
            rowData.getBytes(
                StandardCharsets.US_ASCII
            )
        );
        return inputStream;
    }
        private InputStream generateBADTestCaseOnlyCrNoLf(){
        String rowData = "GET /favicon.ico HTTP/1.1\r" + //
                        "Host: localhost:8080\r\n" + //
                        "Accept-Encoding: gzip, deflate, br, zstd";

        InputStream inputStream = new ByteArrayInputStream(
            rowData.getBytes(
                StandardCharsets.US_ASCII
            )
        );
        return inputStream;
    }


}

