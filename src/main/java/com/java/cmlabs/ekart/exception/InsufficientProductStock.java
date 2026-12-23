package com.java.cmlabs.ekart.exception;

public class InsufficientProductStock extends RuntimeException{

    String details;

    public InsufficientProductStock(String details){
        super("Inventory not found because: "+details);
        this.details = details;
    }
}
