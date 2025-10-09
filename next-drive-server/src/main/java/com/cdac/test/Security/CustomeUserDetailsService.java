/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cdac.test.Security;

import com.cdac.test.DAO.UserDao;
import com.cdac.test.Entities.RoleEntity;
import com.cdac.test.Entities.UserEntity;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.AllArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 *
 * @author hcdc
 */
@Service
@AllArgsConstructor
public class CustomeUserDetailsService implements UserDetailsService{

    private final UserDao userdao;
    
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UserEntity user = userdao.findByEmail(email).orElseThrow(()-> new UsernameNotFoundException("User Not found"));
        return new User(user.getEmail(),user.getPassword(),getAuthorities(user.getRoles()));
    }
    private Set<GrantedAuthority> getAuthorities(Set<RoleEntity> roles) {
        return roles.stream()
            .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName()))
            .collect(Collectors.toSet());
    }
    
}
