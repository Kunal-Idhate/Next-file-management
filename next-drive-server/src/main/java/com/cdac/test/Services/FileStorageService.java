/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cdac.test.Services;

import com.cdac.test.DAO.UserDao;
import com.cdac.test.Entities.UserEntity;
import com.cdac.test.ExceptionHandler.ForbiddenUser;
import com.cdac.test.ExceptionHandler.ResourceNotFoundException;
import java.io.File;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.Objects;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author hcdc
 */
@Service
@Transactional

public class FileStorageService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Autowired
    private UserDao userdao;

    public String saveFile(MultipartFile file, UserEntity user) throws IOException {
        String originalFilename
                = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));
        String newFilename = UUID.randomUUID().toString().substring(0, 20) + "_" + originalFilename;

        Path uploadPath = Paths.get(uploadDir , "uploads", String.valueOf(user.getId()));
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        Path filePath = uploadPath.resolve(newFilename);
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        return newFilename;
    }

    public Resource getFilebyIdAndFilename(Long id, String filename, UserDetails userDetails) throws IOException {
        UserEntity user = userdao.findById(id).
                orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!userDetails.getUsername().equals(user.getEmail())) {
            throw new ForbiddenUser("Not autherized person");
        }

        Path filePath = Paths.get(uploadDir, "uploads", String.valueOf(id), filename);

        if (!Files.exists(filePath)) {
            throw new ResourceNotFoundException("File not found - " + filename);
        }

        Resource resource = new UrlResource(filePath.toUri());
        if (!resource.exists() || !resource.isReadable()) {
            throw new IOException("Could not read file: " + filename);
        }

        return resource;

    }

    public void deleteFileFromStorage(Long userId, String fileName) throws IOException {
        Path filePath = Paths.get(uploadDir, "uploads", String.valueOf(userId), fileName);

        if (Files.exists(filePath)) {
            try {
                Files.delete(filePath);
            } catch (IOException e) {
                throw new IOException("Failed to delete file from storage: " + fileName, e);
            }
        } else {
            throw new ResourceNotFoundException("File not found on local storage: " + fileName);
        }
    }

}
