/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.cdac.test.DAO;

import com.cdac.test.Entities.UserEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author hcdc
 */
public interface UserDao extends JpaRepository<UserEntity, Long>{
    boolean existsByEmail(String email);
    
    Optional<UserEntity> findByEmail(String email);
}
