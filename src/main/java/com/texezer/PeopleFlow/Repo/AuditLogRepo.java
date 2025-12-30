package com.texezer.PeopleFlow.Repo;

import com.texezer.PeopleFlow.Entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepo extends JpaRepository<AuditLog, Integer> {
}
