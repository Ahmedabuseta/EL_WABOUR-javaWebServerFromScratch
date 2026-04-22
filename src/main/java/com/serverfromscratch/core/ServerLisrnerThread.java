package com.serverfromscratch.core;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ServerLisrnerThread extends Thread {
    private static final Logger LOGGER = LoggerFactory.getLogger(ServerLisrnerThread.class);

    private int port; 
    private String webroot;
    private ServerSocket serverSocket;

    public ServerLisrnerThread(int port , String webroot ) throws IOException{
        this.port = port;
        this.webroot = webroot;
        this.serverSocket = new ServerSocket(this.port);
    }

    @Override
    public void run() {
          try{ 
            while (serverSocket.isBound() && !serverSocket.isClosed()) {
                
           
            Socket socket  = serverSocket.accept();
            LOGGER.info("CONNECTION ACCEPTED:  " + socket.getInetAddress());
            HttpConnectionWorkerThread httpConnectionWorkerThread =  new HttpConnectionWorkerThread(socket);
            httpConnectionWorkerThread.start();
            
            }
            //  
        }catch(IOException e){
           LOGGER.error("errorwith setting SOCKET");
        }finally{
            try {
                serverSocket.close();
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }
    

}
