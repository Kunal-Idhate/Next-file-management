/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cdac.test.ExceptionHandler;

/**
 *
 * @author hcdc
 */
public class ResourceNotFoundException extends RuntimeException{
    String msg;

    public ResourceNotFoundException(String msg) {
        super(msg);
    }
    
    
}
