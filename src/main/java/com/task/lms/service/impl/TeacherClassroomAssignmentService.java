package com.task.lms.service.impl;

import com.task.lms.common.GeneralException;
import com.task.lms.model.dto.CreateTeacherClassroomRequest;
import com.task.lms.model.entity.*;
import com.task.lms.repository.IClassroomsRepository;
import com.task.lms.repository.ITeacherClassroomAssignmentRepository;
import com.task.lms.repository.IUserRepository;
import com.task.lms.service.ITeacherClassroomAssignmentService;
import com.task.lms.utils.Notification;
import com.task.lms.utils.enums.NotificationMessage;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

import static com.task.lms.utils.enums.EventType.CREATE;

@Service
public class TeacherClassroomAssignmentService implements ITeacherClassroomAssignmentService {
    private final ITeacherClassroomAssignmentRepository teacherClassroomAssignmentRepository;
    private final IClassroomsRepository classroomsRepository;
    private final IUserRepository userRepository;
    private final AuditEventService auditEventService;


    public TeacherClassroomAssignmentService(ITeacherClassroomAssignmentRepository teacherClassroomAssignmentRepository, IClassroomsRepository classroomsRepository, IUserRepository userRepository, AuditEventService auditEventService) {
        this.teacherClassroomAssignmentRepository = teacherClassroomAssignmentRepository;
        this.classroomsRepository = classroomsRepository;
        this.userRepository = userRepository;
        this.auditEventService = auditEventService;
    }

    @Override
    public TeacherClassroomAssignment save (TeacherClassroomAssignment teacherClassroomAssignment) {
        return teacherClassroomAssignmentRepository.save(teacherClassroomAssignment);
    }

    public TeacherClassroomAssignment create(CreateTeacherClassroomRequest createTeacherClassroomRequest) {
        TeacherClassroomAssignment teacherClassroomAssignment = new TeacherClassroomAssignment();
        teacherClassroomAssignment.setClassroom(getClassroom(createTeacherClassroomRequest.getClassroomId()));
        teacherClassroomAssignment.setTeacher(getUser(createTeacherClassroomRequest.getTeacherId()));
        auditEventService.create(CREATE, teacherClassroomAssignment);
        return save(teacherClassroomAssignment);
    }

    private Classrooms getClassroom(UUID id) {
        Classrooms classroom =  classroomsRepository.findById(id)
                .orElseThrow(() -> new GeneralException(new Notification(NotificationMessage.CLASSROOM_NOT_FOUND)));
        return classroom;
    }

    private Users getUser(UUID id) {
        Users user = userRepository.findById(id)
                .orElseThrow(() -> new GeneralException(new Notification(NotificationMessage.USER_NOT_FOUND)));
        return user;
    }

    public List<Courses> findTeacherCourses() {
        Users users = getAuthenticationUsers();
        return teacherClassroomAssignmentRepository.findCoursesByTeacherId(users.getId());
    }

    public List<Users> findTeacherStudents() {
        Users users = getAuthenticationUsers();
        return teacherClassroomAssignmentRepository.findStudentsByTeacherId(users.getId());
    }

    public List<Classrooms> findTeacherClasses() {
        Users users = getAuthenticationUsers();
        return teacherClassroomAssignmentRepository.findClassroomsByTeacherId(users.getId());
    }

    private Users getAuthenticationUsers() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email);
    }

}
