/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cdac.test.DTO;

import java.time.LocalDate;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 *
 * @author hcdc
 */
@Getter
@Setter
@NoArgsConstructor
public class ApiResponse {
    private String msg;
    private LocalDate date;

    public ApiResponse(String msg) {
        this.msg = msg;
        this.date = LocalDate.now();
    }
    
    
}
