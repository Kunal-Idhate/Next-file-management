/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cdac.test.DTO;

import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author hcdc
 */
@Getter
@Setter
public class SignUpDtoReq {
    private String username;
    private String email;
    private String password;
    private String role;
}
