/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cdac.test.DAO;

import com.cdac.test.Entities.UserEntity;
import com.cdac.test.Entities.UserFile;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author hcdc
 */
public interface UserFileRepository extends JpaRepository<UserFile, Long> {
    List<UserFile> findByUser(UserEntity user);
}