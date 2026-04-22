package com.serverfromscratch;

import java.io.IOException;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.serverfromscratch.config.Configration;
import com.serverfromscratch.config.ConfigrationManger;
import com.serverfromscratch.core.ServerLisrnerThread;

public class Main {
    private final static Logger LOGGER = LoggerFactory.getLogger(Main.class);
    public static void main(String[] args) {
        LOGGER.info("Hello world!");
        ConfigrationManger.getInstance().loadConfigrationFile("simplehttpserver\\src\\main\\resources\\config.json");

        Configration conf = ConfigrationManger.getInstance().getCurrentConfigration();

        LOGGER.info("usong port " +conf.getPort());
        LOGGER.info("using webroot " + conf.getWebroot());
        try{

      ServerLisrnerThread serverLisrnerThread = new ServerLisrnerThread(conf.getPort(), conf.getWebroot());
      serverLisrnerThread.start();

        }catch(IOException e){
            e.getStackTrace();
        }
    }
}