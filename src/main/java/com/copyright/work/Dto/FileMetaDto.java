package com.copyright.work.Dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class FileMetaDto {

    private Long id;
    private String fileName;
    private String fileUrl;
    private long fileSize;
    private String contentType;
    private LocalDateTime uploadedAt;

    // Default constructor
    public FileMetaDto() {}

    // All-args constructor (used by builder)
    public FileMetaDto(Long id, String fileName, String fileUrl,
                       long fileSize, String contentType,
                       LocalDateTime uploadedAt) {
        this.id = id;
        this.fileName = fileName;
        this.fileUrl = fileUrl;
        this.fileSize = fileSize;
        this.contentType = contentType;
        this.uploadedAt = uploadedAt;
    }

    // Getters
    public Long getId() { return id; }
    public String getFileName() { return fileName; }
    public String getFileUrl() { return fileUrl; }
    public long getFileSize() { return fileSize; }
    public String getContentType() { return contentType; }
    public LocalDateTime getUploadedAt() { return uploadedAt; }

    // Builder implementation
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private String fileName;
        private String fileUrl;
        private long fileSize;
        private String contentType;
        private LocalDateTime uploadedAt;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        public Builder fileUrl(String fileUrl) {
            this.fileUrl = fileUrl;
            return this;
        }

        public Builder fileSize(long fileSize) {
            this.fileSize = fileSize;
            return this;
        }

        public Builder contentType(String contentType) {
            this.contentType = contentType;
            return this;
        }

        public Builder uploadedAt(LocalDateTime uploadedAt) {
            this.uploadedAt = uploadedAt;
            return this;
        }

        public FileMetaDto build() {
            return new FileMetaDto(id, fileName, fileUrl, fileSize, contentType, uploadedAt);
        }
    }
}