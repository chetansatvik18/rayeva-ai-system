package com.rayeva.aisystem.repository;

import com.rayeva.aisystem.model.AILog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AILogRepository extends JpaRepository<AILog, Long> {
}