package com.task.lms.service.impl;

import com.task.lms.common.GeneralException;
import com.task.lms.model.dto.CreateCourseAssigmentRequest;
import com.task.lms.model.entity.*;
import com.task.lms.repository.IClassroomsRepository;
import com.task.lms.repository.ICoursesAssignmentRepository;
import com.task.lms.repository.ICoursesRepository;
import com.task.lms.service.ICoursesAssignmentService;
import com.task.lms.utils.Notification;
import com.task.lms.utils.enums.NotificationMessage;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static com.task.lms.utils.enums.EventType.CREATE;


@Service
public class CourseAssignmentService implements ICoursesAssignmentService {

    private final ICoursesAssignmentRepository coursesAssignmentRepository;
    private final ICoursesRepository coursesRepository;
    private final IClassroomsRepository classroomsRepository;
    private final UserService userService;
    private final AuditEventService auditEventService;

    public CourseAssignmentService(ICoursesAssignmentRepository coursesAssignmentRepository, ICoursesRepository coursesRepository, IClassroomsRepository classroomsRepository, UserService userService, AuditEventService auditEventService) {
        this.coursesAssignmentRepository = coursesAssignmentRepository;
        this.coursesRepository = coursesRepository;
        this.classroomsRepository = classroomsRepository;
        this.userService = userService;
        this.auditEventService = auditEventService;
    }

    @Override
    public CourseAssignment save(CourseAssignment courseAssignment) {
        return coursesAssignmentRepository.save(courseAssignment);
    }

    public CourseAssignment create(CreateCourseAssigmentRequest createCourseAssigmentRequest) {
        CourseAssignment courseAssignment = new CourseAssignment();
        courseAssignment.setClassroom(getClassroom(createCourseAssigmentRequest.getClassroomId()));
        courseAssignment.setCourse(getCourse(createCourseAssigmentRequest.getCourseId()));
        auditEventService.create(CREATE, courseAssignment);
        return save(courseAssignment);
    }

    private Classrooms getClassroom(UUID id) {
        Classrooms classroom =  classroomsRepository.findById(id)
                .orElseThrow(() -> new GeneralException(new Notification(NotificationMessage.CLASSROOM_NOT_FOUND)));
        return classroom;
    }

    private Courses getCourse(UUID id) {
        Courses courses = coursesRepository.findById(id)
                .orElseThrow(() -> new GeneralException(new Notification(NotificationMessage.COURSE_NOT_FOUND)));
        return courses;
    }

    public List<Courses> getCoursesForStudent() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Users student = userService.findByEmail(email);
        if (student.getClassroom() == null) {
            return Collections.emptyList();
        }
        return coursesAssignmentRepository.findCoursesByClassroomId(student.getClassroom().getId());
    }

}
