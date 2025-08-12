package com.task.lms.service.impl;

import com.task.lms.common.GeneralException;
import com.task.lms.model.dto.CreateCoursesRequest;
import com.task.lms.model.dto.UpdateCoursesRequest;
import com.task.lms.model.entity.Courses;
import com.task.lms.repository.ICoursesRepository;
import com.task.lms.service.ICoursesService;
import com.task.lms.utils.Notification;
import com.task.lms.utils.enums.NotificationMessage;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

import static com.task.lms.utils.enums.EventType.*;

@Service
public class CoursesService implements ICoursesService {

    private final ICoursesRepository coursesRepository;
    private final AuditEventService auditEventService;

    public CoursesService(ICoursesRepository coursesRepository, AuditEventService auditEventService) {
        this.coursesRepository = coursesRepository;
        this.auditEventService = auditEventService;
    }

    @Override
    public Courses save(Courses courses) {
        return coursesRepository.save(courses);
    }

    @Override
    public Courses findById(UUID id) {
        isCourse(id);
        return coursesRepository.findById(id).get();
    }

    @Override
    public List<Courses> findAll() {
        return coursesRepository.findAll();
    }

    @Override
    public void deleteById(UUID id) {
        Courses course = isCourse(id);
        auditEventService.create(DELETE, course);
        coursesRepository.deleteById(id);
    }

    @Transactional
    public Courses createCourse(CreateCoursesRequest createCoursesRequest) {
        Courses course = new Courses();
        course.setName(createCoursesRequest.getName());
        course.setImageURL(createCoursesRequest.getImageURL());
        auditEventService.create(CREATE, course);
        return save(course);
    }

    @Transactional
    public Courses updateCourse(UUID id, UpdateCoursesRequest updateCoursesRequest) {
        Courses course = isCourse(id);
        course.setName(updateCoursesRequest.getName());
        course.setImageURL(updateCoursesRequest.getImageURL());
        auditEventService.create(UPDATE, course);
        return save(course);
    }

    private Courses isCourse(UUID id){
        Courses course = coursesRepository.findById(id)
                .orElseThrow(() -> new GeneralException(new Notification(NotificationMessage.CLASSROOM_NOT_FOUND)));
        return  course;
    }
}
