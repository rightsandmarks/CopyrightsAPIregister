package com.copyright.work.controller;

import com.copyright.work.entity.FileMetadata;
import com.copyright.work.repository.FileRepository;
import com.copyright.work.service.SupabaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/registrations/{registrationId}/works/{workId}/files")
public class FileUploadController {


    @Autowired
     SupabaseService supabaseService;

    @Autowired
    FileRepository repository;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            // Upload to Supabase
            String url = supabaseService.uploadFile(file);

            // Save metadata
            FileMetadata meta = new FileMetadata();
            meta.setFileName(file.getOriginalFilename());
            meta.setFileUrl(url);
            meta.setFileSize(file.getSize());
            meta.setContentType(file.getContentType());
            meta.setUploadedAt(LocalDateTime.now());

            repository.save(meta);

            return ResponseEntity.ok(meta);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }
}