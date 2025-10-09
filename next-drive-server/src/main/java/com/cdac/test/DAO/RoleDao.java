/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cdac.test.DAO;

import com.cdac.test.Entities.RoleEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author hcdc
 */
@Repository
public interface RoleDao extends JpaRepository<RoleEntity, Long>{
    Optional<RoleEntity> findByName(String name);
}
