/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cdac.test.controller;
import org.springframework.http.HttpStatus;
import com.cdac.test.DTO.SignInDto;
import com.cdac.test.DTO.SignUpDtoReq;
import com.cdac.test.Entities.UserEntity;
import com.cdac.test.Services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author hcdc
 */
@RestController
@RequestMapping("api/v1")
@AllArgsConstructor
public class LoginController {
    
    private final UserService userService;
    
    @GetMapping("/login")
    public  String getlogin(){
            System.out.println("^^^^^^   Inside get login");
        return "Hello";
     }
    
    @PostMapping("/login")
    public ResponseEntity<?> signIn(@RequestBody SignInDto signInDto )
    {
        System.out.println("signIn:  ");
        return ResponseEntity.status(HttpStatus.OK).body(userService.getUser(signInDto.getEmail(), signInDto.getPassword()));
    }
    @PostMapping("/signup")
    public ResponseEntity<?> signUp(@RequestBody SignUpDtoReq signUpDto )
    {
        return ResponseEntity.status(HttpStatus.OK).body(userService.addUser(signUpDto));
    }
    @GetMapping("/users")
    public ResponseEntity<?> getAllUser()
    {
        return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUser());
    }
    @GetMapping("/users/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id)
    {
        return ResponseEntity.status(HttpStatus.OK).body(userService.getUserById(id));
    }
    
    @PutMapping("/users/{id}")
    public ResponseEntity<?> updateUserById(@PathVariable Long id,@RequestBody UserEntity user )
    {
        return ResponseEntity.status(HttpStatus.OK).body(userService.updateUser(id, user));
    }
    
    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deletUserById(@PathVariable Long id)
    {
        return ResponseEntity.status(HttpStatus.OK).body(userService.deleteUser(id));
    }
}
