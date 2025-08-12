package com.task.lms.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.task.lms.service.impl.CourseAssignmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/students")
@Tag(name = "Student", description = "Öğrenci Sayfası")
public class StudentsController {

    private final CourseAssignmentService courseAssignmentService;

    public StudentsController(CourseAssignmentService courseAssignmentService) {
        this.courseAssignmentService = courseAssignmentService;
    }

    @Operation(summary = "Öğrencinin kurslarını getir", description = "Sistemdeki Öğrencinin kurslarını döner. Öğrenci ekranıdır")
    @RequestMapping(value = "my-courses",method = RequestMethod.GET)
    public ResponseEntity findStudentCourses() throws JsonProcessingException {
        return new ResponseEntity(courseAssignmentService.getCoursesForStudent(), HttpStatus.OK);
    }

}
