/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cdac.test.ExceptionHandler;

/**
 *
 * @author hcdc
 */
public class AlreadyExistException extends RuntimeException{

    public AlreadyExistException(String msg) {
        super(msg);
    }
    
}
