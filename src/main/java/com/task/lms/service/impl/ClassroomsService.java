package com.task.lms.service.impl;

import com.task.lms.common.GeneralException;
import com.task.lms.model.dto.*;
import com.task.lms.model.entity.Classrooms;
import com.task.lms.model.entity.Organizations;
import com.task.lms.repository.IClassroomsRepository;
import com.task.lms.repository.IOrganizationsRepository;
import com.task.lms.service.IClassroomsService;
import com.task.lms.utils.Notification;
import com.task.lms.utils.enums.NotificationMessage;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

import static com.task.lms.utils.enums.EventType.*;

@Service
public class ClassroomsService implements IClassroomsService {

    private final IClassroomsRepository classroomsRepository;
    private final IOrganizationsRepository organizationsRepository;
    private final AuditEventService auditEventService;


    public ClassroomsService(IClassroomsRepository classroomsRepository, AuditEventService auditEventService, IOrganizationsRepository organizationsRepository) {
        this.classroomsRepository = classroomsRepository;
        this.organizationsRepository = organizationsRepository;
        this.auditEventService = auditEventService;
    }

    @Override
    public Classrooms save(Classrooms classrooms) {
        return classroomsRepository.save(classrooms);
    }

    @Override
    public Classrooms findById(UUID id) {
        isClassroom(id);
        return classroomsRepository.findById(id).get();
    }

    @Override
    public List<Classrooms> findAll() {
        return classroomsRepository.findAll();
    }

    @Override
    public void deleteById(UUID id) {
        Classrooms classroom = isClassroom(id);
        auditEventService.create(DELETE, classroom);
        classroomsRepository.deleteById(id);
    }

    @Transactional
    public Classrooms createClassroom(CreateClassroomsRequest createClassroomsRequest) {
        Classrooms classroom = new Classrooms();
        classroom.setName(createClassroomsRequest.getName());
        classroom.setOrganization(getOrganization(createClassroomsRequest.getOrganizationId()));
        auditEventService.create(CREATE, classroom);
        return save(classroom);
    }

    @Transactional
    public Classrooms updateClassroom(UUID id, UpdateClassroomsRequest updateClassroomsRequest) {
        Classrooms classroom = isClassroom(id);
        classroom.setName(updateClassroomsRequest.getName());
        classroom.setOrganization(getOrganization(updateClassroomsRequest.getOrganizationId()));
        auditEventService.create(UPDATE, classroom);
        return save(classroom);
    }

    private Classrooms isClassroom(UUID id){
        Classrooms classroom = classroomsRepository.findById(id)
                .orElseThrow(() -> new GeneralException(new Notification(NotificationMessage.CLASSROOM_NOT_FOUND)));
        return  classroom;
    }

    private Organizations getOrganization(UUID id){
        Organizations organization = organizationsRepository.findById(id)
                .orElseThrow(() -> new GeneralException(new Notification(NotificationMessage.ORGANIZATION_NOT_FOUND)));
        return  organization;
    }
}
