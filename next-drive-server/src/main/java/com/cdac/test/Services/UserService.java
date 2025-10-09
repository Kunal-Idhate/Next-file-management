/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.cdac.test.Services;

import com.cdac.test.DTO.ApiResponse;
import com.cdac.test.DTO.SignUpDtoReq;
import com.cdac.test.DTO.UserDto;
import com.cdac.test.Entities.UserEntity;
import java.util.List;

/**
 *
 * @author hcdc
 */

public interface UserService {
    
    public UserDto getUser(String email, String password);
    
    public UserDto getUserById(Long id);
    
    public ApiResponse addUser(SignUpDtoReq user);
    
    public List<UserDto> getAllUser();
    
    public ApiResponse deleteUser(Long id);
    
    public ApiResponse updateUser(Long id, UserEntity user);
}
