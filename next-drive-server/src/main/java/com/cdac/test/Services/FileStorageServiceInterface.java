/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.cdac.test.Services;

import java.util.Map;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author hcdc
 */
public interface FileStorageServiceInterface {
    
    Map<String, String> saveFile (MultipartFile file,UserDetails user);
}
