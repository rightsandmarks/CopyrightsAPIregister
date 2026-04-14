package com.copyright.work.entity;

import com.copyright.registration.entity.Registration;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@Entity
@Table(name = "works") // lowercase to match DB convention
public class Work {

    @Id
    @GeneratedValue
    private UUID workId;

    public UUID getWorkId() {
        return workId;
    }

    public void setWorkId(UUID workId) {
        this.workId = workId;
    }

    @NotBlank
    @Size(min = 3, max = 255)
    @Column(name = "copyright_owner", nullable = false, length = 255)
    private String copyrightOwner;

    @NotBlank
    @Size(min = 2, max = 255)
    @Column(name = "title_of_work", nullable = false, length = 255)
    private String titleOfWork;

    @Size(max = 2000)
    @Column(name = "additional_information", length = 2000)
    private String additionalInformation;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "duration_years", nullable = false, length = 20)
    private DurationEnum durationYears;

    @Column(name = "status", nullable = false, length = 20)
    private String status = "DRAFT";

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "registration_id", nullable = false)
    private Registration registration;

    @OneToMany(mappedBy = "work", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FileMetadata> files = new ArrayList<>();

    // Helper methods
    public void addFile(FileMetadata file) {
        files.add(file);
        file.setWork(this);
    }

    public void removeFile(FileMetadata file) {
        files.remove(file);
        file.setWork(null);
    }

    // Proper setters
    public void setRegistration(Registration reg) {
        this.registration = reg;
    }

    public void setCopyrightOwner(String copyrightOwner) {
        this.copyrightOwner = copyrightOwner;
    }

    public void setTitleOfWork(String titleOfWork) {
        this.titleOfWork = titleOfWork;
    }

    public void setAdditionalInformation(String additionalInformation) {
        this.additionalInformation = additionalInformation;
    }

    public void setDurationYears(DurationEnum durationEnum) {
        this.durationYears = durationEnum;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    // ✅ Proper getters (if you want explicit ones)
    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }


}