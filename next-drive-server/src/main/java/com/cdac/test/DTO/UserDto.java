/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cdac.test.DTO;

import com.cdac.test.Entities.RoleEntity;
import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author hcdc
 */
@Getter
@Setter
@AllArgsConstructor
public class UserDto {
    public Long id;
    public String username;
    public String email;
    public Set<RoleEntity> role;
}
