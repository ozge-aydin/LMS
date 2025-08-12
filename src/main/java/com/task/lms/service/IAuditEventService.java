package com.task.lms.service;

import com.task.lms.model.entity.AuditEvent;

import java.util.List;

public interface IAuditEventService{
    AuditEvent save(AuditEvent auditEvent);
    List<AuditEvent> findAll();
}
