    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cdac.test.controller;

import com.cdac.test.DAO.UserDao;
import com.cdac.test.DAO.UserFileRepository;
import com.cdac.test.DTO.ApiResponse;
import com.cdac.test.Entities.UserEntity;
import com.cdac.test.Entities.UserFile;
import com.cdac.test.ExceptionHandler.ForbiddenUser;
import com.cdac.test.ExceptionHandler.ResourceNotFoundException;
import com.cdac.test.Services.FileStorageService;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.AllArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author hcdc
 */
@RestController
@RequestMapping("/api/v1/files")
@AllArgsConstructor
public class FilesController {

    private final FileStorageService fileStorageService;
    private final UserDao userRepository;
    private final UserFileRepository fileRepository;

    @PostMapping("/file")
    public ResponseEntity<?> uploadFile(
            @RequestParam("file") MultipartFile file,
            @AuthenticationPrincipal UserDetails userDetails
    ) throws IOException {

        UserEntity user = userRepository.findByEmail(userDetails.getUsername()).
                orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String mimeType = file.getContentType();
        if (file.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse("File size not allowed"));
        }
        if (!isAllowedType(mimeType)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse("File type not allowed: " + mimeType));
        }
        System.out.println("In uploads --1");
        if ( file.getSize() > 10_000_000) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse("File size must be less than 10MB"));
        }
        System.out.println("In uploads --2");

        String savedFileName = fileStorageService.saveFile(file, user);

        String fileUrl = savedFileName;

        UserFile userFile = UserFile.builder()
                .fileName(savedFileName)
                .fileUrl(fileUrl)
                .fileType(mimeType)
                .fileSize(file.getSize())
                .user(user)
                .build();

        fileRepository.save(userFile);

        return ResponseEntity.ok(Map.of("message", "File uploaded successfully",
                "fileUrl", fileUrl,
                "username", user.getUsername()));
//        return ResponseEntity.ok(savedFileName);
    }

    @GetMapping
    public ResponseEntity<?> getUserFiles(@AuthenticationPrincipal UserDetails userDetails) {
        UserEntity user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<UserFile> files = fileRepository.findByUser(user);

        if (files.isEmpty()) {
            return ResponseEntity.ok(Map.of("message", "No files uploaded yet"));
        }

        List<Map<String, Object>> response = files.stream()
                .map(file -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", file.getId());
                    map.put("fileName", file.getFileName());
                    map.put("fileUrl", file.getFileUrl());
                    map.put("fileType", file.getFileType());
                    map.put("fileSize", file.getFileSize());
                    return map;
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/{filname}")
    public ResponseEntity<?> getFileByIdAndfilename(@PathVariable Long id,
            @PathVariable String filname,
            @AuthenticationPrincipal UserDetails userDetails
    ) throws IOException {
        Resource resource = fileStorageService.getFilebyIdAndFilename(id, filname, userDetails);
        String contentType = Files.probeContentType(resource.getFile().toPath());
        if (contentType == null) {
            contentType = "application/octet-stream";
        }
        return ResponseEntity.ok()
                .header("Content-Type", contentType)
                .header("Content-Disposition", "inline; filename=\"" + resource.getFilename() + "\"")

                .body(resource);
        // return ResponseEntity.ok("Working");
    }

    @DeleteMapping("/{fileId}")
    public ResponseEntity<?> deleteFile(
            @PathVariable Long fileId,
            @AuthenticationPrincipal UserDetails userDetails
    ) throws IOException {

        UserFile userFile = fileRepository.findById(fileId)
                .orElseThrow(() -> new ResourceNotFoundException("File not found"));

        UserEntity user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!userFile.getUser().getId().equals(user.getId())) {
            throw new ForbiddenUser("You are not authorized to delete this file");
        }

        fileStorageService.deleteFileFromStorage(user.getId(), userFile.getFileName());

        // Delete from DB
        fileRepository.delete(userFile);

        return ResponseEntity.ok(new ApiResponse("File deleted successfully"));
    }

    private boolean isAllowedType(String mimeType) {
        return List.of(
                "image/png", "image/jpeg", "image/gif",
                "video/mp4", "audio/mpeg", "audio/mp3",
                "text/plain", "application/pdf",
                "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
        ).contains(mimeType);
    }
}
