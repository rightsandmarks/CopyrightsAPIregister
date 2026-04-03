/*
package com.copyright.work.controller;

import com.copyright.work.entity.FileMetadata;
import com.copyright.work.entity.Work;
import com.copyright.work.repository.FileRepository;
import com.copyright.work.repository.WorkRepository;
import com.copyright.work.service.S3Service;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/copyright/registration")
public class WorkFileUploadController {

    private final WorkRepository workRepository;
    private final FileRepository fileRepository;
    private final S3Service s3Service;

    public WorkFileUploadController(WorkRepository workRepository, FileRepository fileRepository, S3Service s3Service) {
        this.workRepository = workRepository;
        this.fileRepository = fileRepository;
        this.s3Service = s3Service;
    }
//S3 Upload
    @PostMapping("/{registrationId}/works/{workId}/files")
    public ResponseEntity<FileMetadata> uploadFile(
            @PathVariable Long workId,
            @RequestParam("file") MultipartFile file) throws IOException {

        Work work = workRepository.findById(workId)
                .orElseThrow(() -> new RuntimeException("Work not found"));

        String fileUrl = s3Service.uploadFile(file);

        FileMetadata metadata = new FileMetadata();
        metadata.setFileUrl(fileUrl);
        metadata.setFileType(file.getContentType());
        metadata.setFileName(file.getOriginalFilename());
        metadata.setWork(work);

        fileRepository.save(metadata);

        return ResponseEntity.ok(metadata);
    }
}*/
