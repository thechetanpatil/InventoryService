package com.java.cmlabs.ekart.exception;

import lombok.Getter;

@Getter
public class ProductNotFoundException extends RuntimeException{

    String details;

    public ProductNotFoundException(String details){
        super(details);
        this.details = details;
    }
}
