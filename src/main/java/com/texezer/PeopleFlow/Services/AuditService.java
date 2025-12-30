package com.texezer.PeopleFlow.Services;

import com.texezer.PeopleFlow.Entity.AuditLog;
import com.texezer.PeopleFlow.HelperClass.SecurityUtil;
import com.texezer.PeopleFlow.Repo.AuditLogRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditService {

    @Autowired
    private AuditLogRepo auditRepo;


    public void log(String entityName, Integer entityId, String operation) {

        AuditLog log = new AuditLog();
        log.setEntityName(entityName);
        log.setEntityId(entityId);
        log.setOperation(operation);
        log.setUsername(SecurityUtil.getCurrentUser());
        log.setDate(LocalDateTime.now());

        auditRepo.save(log);
    }
}
