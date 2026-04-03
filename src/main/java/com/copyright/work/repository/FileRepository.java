package com.copyright.work.repository;

import com.copyright.work.entity.FileMetadata;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FileRepository extends JpaRepository<FileMetadata, UUID> {


}
