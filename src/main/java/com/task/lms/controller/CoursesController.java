package com.task.lms.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.task.lms.model.dto.CreateCourseAssigmentRequest;
import com.task.lms.model.dto.CreateCoursesRequest;
import com.task.lms.model.dto.UpdateCoursesRequest;
import com.task.lms.model.entity.Courses;
import com.task.lms.service.impl.CourseAssignmentService;
import com.task.lms.service.impl.CoursesService;
import com.task.lms.utils.GeneralUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/courses")
@Tag(name = "Courses", description = "Kurs işlemleri")
public class CoursesController {

    private final CoursesService coursesService;
    private final CourseAssignmentService courseAssignmentService;

    public CoursesController(CoursesService coursesService, CourseAssignmentService courseAssignmentService) {
        this.coursesService = coursesService;
        this.courseAssignmentService = courseAssignmentService;
    }

    @Operation(summary = "Tüm kursları getir", description = "Sistemdeki tüm kursları döner.")
    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity findAll() throws JsonProcessingException {
        return new ResponseEntity(GeneralUtils.convertToJSON(coursesService.findAll()), HttpStatus.OK);
    }

    @Operation(summary = "Kursu ID ile getir")
    @GetMapping("/{id}")
    ResponseEntity<Courses> findById(@PathVariable UUID id) {
        return new ResponseEntity(coursesService.findById(id), HttpStatus.OK);
    }

    @Operation(summary = "Kursu kaydet")
    @RequestMapping(method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity save(@RequestBody CreateCoursesRequest createCoursesRequest) {
        return new ResponseEntity(coursesService.createCourse(createCoursesRequest), HttpStatus.OK);
    }

    @Operation(summary = "Kursu güncelle")
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity update( @PathVariable UUID id, @RequestBody UpdateCoursesRequest updateCoursesRequest) {
        return new ResponseEntity(coursesService.updateCourse(id, updateCoursesRequest), HttpStatus.OK);
    }

    @Operation(summary = "Kursu ID ile sil")
    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable UUID id) {
        coursesService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @Operation(summary = "Ders Atama Yap", description = "Ders Atama işlemleri")
    @RequestMapping(value = "/assign",method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity save(@RequestBody CreateCourseAssigmentRequest createCourseAssigmentRequest) {
        return new ResponseEntity(courseAssignmentService.create(createCourseAssigmentRequest), HttpStatus.OK);
    }
}
