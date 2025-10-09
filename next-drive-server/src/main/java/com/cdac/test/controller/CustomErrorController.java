/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cdac.test.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author hcdc
 */
@Controller
public class CustomErrorController implements ErrorController{
    
    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {
//        Integer status = (Integer) request.getAttribute("javax.servlet.error.status_code");
//        String message = (String) request.getAttribute("javax.servlet.error.message");
//        String error = (String) request.getAttribute("javax.servlet.error.exception");
//
//        model.addAttribute("status", status != null ? status : "Error");
//        model.addAttribute("error", error != null ? error : "Unexpected Error");
//        model.addAttribute("message", message != null ? message : "Something went wrong!");

        return "error"; 
    }
}
