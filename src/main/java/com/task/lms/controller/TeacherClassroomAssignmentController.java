package com.task.lms.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.task.lms.model.dto.CreateTeacherClassroomRequest;
import com.task.lms.service.impl.TeacherClassroomAssignmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/teachers")
@Tag(name = "TeacherClassroomAssignment", description = "Öğretmen- Sınıf Atama işlemleri")
public class TeacherClassroomAssignmentController {

    private final TeacherClassroomAssignmentService teacherClassroomAssignmentService;

    public TeacherClassroomAssignmentController(TeacherClassroomAssignmentService teacherClassroomAssignmentService) {
        this.teacherClassroomAssignmentService = teacherClassroomAssignmentService;
    }

    @Operation(summary = "Öğretmenin sınıflarını getir", description = "Sistemdeki Öğretmenin kurslarını döner. Öğretmen ekranıdır")
    @RequestMapping(value = "my-classes",method = RequestMethod.GET)
    public ResponseEntity findTeacherClasses() throws JsonProcessingException {
        return new ResponseEntity(teacherClassroomAssignmentService.findTeacherClasses(), HttpStatus.OK);
    }

    @Operation(summary = "Öğretmenin öğencilerini getir", description = "Sistemdeki Öğretmenin kurslarını döner. Öğretmen ekranıdır")
    @RequestMapping(value = "my-students",method = RequestMethod.GET)
    public ResponseEntity findTeacherStudents() throws JsonProcessingException {
        return new ResponseEntity(teacherClassroomAssignmentService.findTeacherStudents(), HttpStatus.OK);
    }

    @Operation(summary = "Öğretmenin kurslarını getir", description = "Sistemdeki Öğretmenin kurslarını döner. Öğretmen ekranıdır")
    @RequestMapping(value = "my-courses",method = RequestMethod.GET)
    public ResponseEntity findTeacherCourses() throws JsonProcessingException {
        return new ResponseEntity(teacherClassroomAssignmentService.findTeacherCourses(), HttpStatus.OK);
    }

    @Operation(summary = "Öğretmene Sınıf atama", description = "Öğretmen Sınıf işlemleri  - Öğretmene Sınıf atama")
    @RequestMapping(value = "/assign-classroom",method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity save(@RequestBody CreateTeacherClassroomRequest createTeacherClassroomRequest) {
        return new ResponseEntity(teacherClassroomAssignmentService.create(createTeacherClassroomRequest), HttpStatus.OK);
    }

}
