package com.copyright.work.controller;

import com.copyright.work.Dto.FileMetaDto;
import com.copyright.work.entity.FileMetadata;
import com.copyright.work.entity.Work;
import com.copyright.work.repository.FileRepository;
import com.copyright.work.repository.WorkRepository;
import com.copyright.work.service.SupabaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/copyright/registration/{registrationId}")
public class FileUploadController {

    @Autowired
    private SupabaseService supabaseService;

    @Autowired
    private FileRepository repository;
    @Autowired
    private WorkRepository workRepository;

    public FileUploadController(SupabaseService supabaseService) {
        this.supabaseService = supabaseService;
    }

    @PostMapping(value="/work/{workId}/files",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<FileMetaDto> uploadFile(@PathVariable UUID workId, @RequestParam("file") MultipartFile file) {
        try {

            Work work = (Work) workRepository.findById(workId)
                    .orElseThrow(() -> new IllegalArgumentException("Invalid work id: " + workId));

            // Upload to Supabase
            String url = supabaseService.uploadFile(file);
            // Save metadata
            FileMetadata meta = new FileMetadata();
            meta.setFileName(file.getOriginalFilename());
            meta.setFileUrl(url);
            meta.setFileSize(file.getSize());
            String contentType = file.getContentType() != null ? file.getContentType() : "application/octet-stream";
            meta.setContentType(contentType);
            meta.setUploadedAt(LocalDateTime.now());
            meta.setWork(work);

            repository.save(meta);
            // Convert entity → DTO
            FileMetaDto dto = FileMetaDto.builder()
                    .id(meta.getId())
                    .fileName(meta.getFileName())
                    .fileUrl(meta.getFileUrl())
                    .fileSize(meta.getFileSize())
                    .contentType(meta.getContentType())
                    .uploadedAt(meta.getUploadedAt())
                    .build();

            // Return JSON response
            return ResponseEntity.ok(dto);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}
