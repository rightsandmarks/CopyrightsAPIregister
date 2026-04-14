package com.copyright.work.repository;

import com.copyright.work.entity.Work;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;


@Repository
public interface WorkRepository extends JpaRepository<Work, UUID> {

    Optional<Work> findById(UUID workId);
}
