package com.serverfromscratch.config;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.serverfromscratch.utils.HttpConfigrationExpection;
import com.serverfromscratch.utils.Json;

public class ConfigrationManger {

    private static final ConfigrationManger myConfigrationManger = new ConfigrationManger();
    private static Configration myCurrentConfigration;

    private ConfigrationManger(){
    }

    public static ConfigrationManger getInstance (){
        return myConfigrationManger;
    }
    
    /**
     * use to load configration file by path provided 
     * @param filePath
     */
    public void loadConfigrationFile(String filePath){

        StringBuffer sb = new StringBuffer();
        try (FileReader fr = new FileReader(filePath)) {
            int i;
            while ( (i = fr.read()) != -1 ) {
                sb.append((char)i);
            }
        } catch (FileNotFoundException e) {
           throw new HttpConfigrationExpection(e);
        } catch(IOException e){
            throw new HttpConfigrationExpection(e);
        }
        JsonNode conf = null;
        
        try {
            conf = Json.parse(sb.toString());
        } catch (IOException e) {
            throw new HttpConfigrationExpection("Error parsing configration file",e);
        }
            
        try{
            myCurrentConfigration = Json.fromJson(conf, Configration.class);
        }catch(JsonProcessingException e){
            throw new HttpConfigrationExpection("Error parsing configration file, internal", e);
        }
    }

    public Configration getCurrentConfigration() {
        if (myCurrentConfigration == null) {
            throw new HttpConfigrationExpection("No Current Configuration Set.");
        }
        return myCurrentConfigration;
    }
}
