package com.serverfromscratch.http;

public enum HttpMethods {

    GET,HEAD;
    public static final int MAXLENGTH;
    static {
        int tempMaxLengnth= -1;
        for(HttpMethods method : values()){
            if (method.name().length() > tempMaxLengnth) {
                tempMaxLengnth = method.name().length();
            }
        }
        MAXLENGTH = tempMaxLengnth;
    }
}
