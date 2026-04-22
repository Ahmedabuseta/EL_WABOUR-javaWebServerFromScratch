package com.serverfromscratch.core;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HttpConnectionWorkerThread extends Thread {
    private static Logger LOGEER = LoggerFactory.getLogger(HttpConnectionWorkerThread.class);
    private Socket socket ; 
    public HttpConnectionWorkerThread(Socket socket){
        this.socket = socket;
    }

    @Override
    public void run() {
        InputStream inputStream= null;
        OutputStream outputStream= null;

     try {
         inputStream = socket.getInputStream();
         outputStream = socket.getOutputStream();
        
         int _byte ;
         while ((_byte = inputStream.read()) >= 0) {
            System.out.print((char) _byte);
         }
         String html = "<html><head><title> Java Http Server</title></head><body><h1> this html page served by my custom http server</h1></body></html>";

         final String CRLF = "\n\r";
        String response = 
            "HTTP1.1 200 OK" + CRLF +
            "Content-Length: " + html.getBytes().length + CRLF +
            CRLF +
            html +
            CRLF + CRLF ;

        outputStream.write(response.getBytes());

        LOGEER.info("socket proccessing finsished");
         
     } catch (IOException e) {
        LOGEER.error("errror withcommincations "+e);
     }
     finally{
        try {
            inputStream.close();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        try {
            outputStream.close();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        try {
            socket.close();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } 
     }    
    }

    

}
