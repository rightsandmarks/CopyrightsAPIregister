package com.copyright.work.entity;

import com.copyright.registration.entity.Registration;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "works") // use lowercase to match DB convention
@Getter
@Setter
public class Work {

    @Id
    @GeneratedValue
    @Column(name = "work_id", updatable = false, nullable = false)
    private Long workId;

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


   /* @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;*/

    // Define DurationEnum if not already defined elsewhere
    public enum DurationEnum {
        FIVE_YEARS, TEN_YEARS, LIFETIME, CUSTOM
    }
}