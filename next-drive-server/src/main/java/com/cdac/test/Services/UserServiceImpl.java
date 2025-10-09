/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cdac.test.Services;

import com.cdac.test.DAO.RoleDao;
import com.cdac.test.DAO.UserDao;
import com.cdac.test.DTO.ApiResponse;
import com.cdac.test.DTO.SignUpDtoReq;
import com.cdac.test.DTO.UserDto;
import com.cdac.test.Entities.RoleEntity;
import com.cdac.test.Entities.UserEntity;
import com.cdac.test.ExceptionHandler.AlreadyExistException;
import com.cdac.test.ExceptionHandler.ResourceNotFoundException;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author hcdc
 */
@Service
@Transactional
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserDao userdao;

    private final RoleDao roledao;

    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDto getUser(String email, String password) {
        UserEntity user = userdao.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("Wrong email Id"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new ResourceNotFoundException("Wrong password");
        }
        return new UserDto(user.getId(), user.getUsername(), user.getEmail(), user.getRoles());
    }

    @Override
    public ApiResponse addUser(SignUpDtoReq user) {
        if (userdao.existsByEmail(user.getEmail())) {
            throw new AlreadyExistException("Email already exist");
        }

        RoleEntity role = roledao.findByName(user.getRole() == null ? "USER" : user.getRole())
                .orElseThrow(() -> new ResourceNotFoundException("role is not found in DB"));

        UserEntity newUser
                = new UserEntity(user.getUsername(), user.getEmail(), user.getPassword(),
                        Set.of(role));

        newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));
        userdao.save(newUser);

        return new ApiResponse("Signed Up successfully");
    }

    @Override
    public List<UserDto> getAllUser() {
        List<UserEntity> users = userdao.findAll();
        return users.stream()
                .map(user -> new UserDto(user.getId(), user.getUsername(), user.getEmail(), user.getRoles()))
                .collect(Collectors.toList());
    }

    @Override
    public ApiResponse deleteUser(Long id) {
        UserEntity user = userdao.findById(id).orElseThrow(() -> new ResourceNotFoundException("Wrong user Id"));
        userdao.delete(user);
        return new ApiResponse("Id - " + user.getId() + " User deleted");
    }

    @Override
    public UserDto getUserById(Long id) {
        UserEntity user = userdao.findById(id).orElseThrow(() -> new ResourceNotFoundException("Wrong user Id"));
        return new UserDto(user.getId(), user.getUsername(), user.getEmail(), user.getRoles());
    }

    @Override
    public ApiResponse updateUser(Long id, UserEntity user) {
        UserEntity dbuser = userdao.findById(id).orElseThrow(() -> new ResourceNotFoundException("Wrong user Id"));
        dbuser.setEmail(user.email);
        dbuser.setUsername(user.username);
        userdao.save(dbuser);
        return new ApiResponse("User updated successfully");
    }

}
