package com.olivertech.urlshortener.exception;

public class UrlNotFoundException extends RuntimeException{
    public UrlNotFoundException(){
        super("URL not found");
    }
}
