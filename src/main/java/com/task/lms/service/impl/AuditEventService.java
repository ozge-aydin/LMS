package com.task.lms.service.impl;

import com.task.lms.model.entity.AuditEvent;
import com.task.lms.model.entity.Users;
import com.task.lms.repository.IAuditEventRepository;
import com.task.lms.repository.IUserRepository;
import com.task.lms.service.IAuditEventService;
import com.task.lms.utils.GeneralUtils;
import com.task.lms.utils.enums.EventType;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Method;
import java.util.List;


@Service
public class AuditEventService implements IAuditEventService {

    private static final Logger logger = LogManager.getLogger("AuditEventService");

    private final IUserRepository userRepository;
    private final IAuditEventRepository auditEventRepository;

    public AuditEventService(IUserRepository userRepository, IAuditEventRepository auditEventRepository) {
        this.userRepository = userRepository;
        this.auditEventRepository = auditEventRepository;
    }

    @Override
    public AuditEvent save(AuditEvent auditEvent) {
        return auditEventRepository.save(auditEvent);
    }

    @Override
    public List<AuditEvent> findAll() {
        return auditEventRepository.findAll();
    }

    @Transactional
    public AuditEvent create(EventType eventType, Object entityData) {
        try {
            AuditEvent auditEvent = new AuditEvent();
            auditEvent.setEventAuthor(getCurrentHsmUser());
            auditEvent.setEventType(eventType.getName());
            Class<?> entityClasss = entityData.getClass();
            String entityName = entityClasss.getSimpleName();
            auditEvent.setEntityName(entityName);
            Method getId = entityClasss.getMethod("getId");
            auditEvent.setEntityId(getId.invoke(entityData) instanceof String ? (String) getId.invoke(entityData) : String.valueOf(getId.invoke(entityData)));
            return save(auditEvent);
        } catch (Exception e) {
            logger.log(Level.ERROR, e);
            return null;
        }
    }

    public Users getCurrentHsmUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email);
    }

}
