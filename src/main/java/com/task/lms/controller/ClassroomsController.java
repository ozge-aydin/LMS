package com.task.lms.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.task.lms.model.dto.CreateClassroomsRequest;
import com.task.lms.model.dto.UpdateClassroomsRequest;
import com.task.lms.model.entity.Classrooms;
import com.task.lms.service.impl.ClassroomsService;
import com.task.lms.utils.GeneralUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/classrooms")
@Tag(name = "Classrooms", description = "Sınıf işlemleri")
public class ClassroomsController {

    private final ClassroomsService classroomsService;

    public ClassroomsController(ClassroomsService classroomsService) {
        this.classroomsService = classroomsService;
    }

    @Operation(summary = "Tüm sınıfları getir", description = "Sistemdeki tüm sınıfları döner.")
    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity findAll() throws JsonProcessingException {
        return new ResponseEntity(GeneralUtils.convertToJSON(classroomsService.findAll()), HttpStatus.OK);
    }

    @Operation(summary = "Sınıfı ID ile getir")
    @GetMapping("/{id}")
    ResponseEntity<Classrooms> findById(@PathVariable UUID id) {
        return new ResponseEntity(classroomsService.findById(id), HttpStatus.OK);
    }

    @Operation(summary = "Sınıfı kaydet")
    @RequestMapping(method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity save(@RequestBody CreateClassroomsRequest createClassroomsRequest) {
        return new ResponseEntity(classroomsService.createClassroom(createClassroomsRequest), HttpStatus.OK);
    }

    @Operation(summary = "Sınıfı güncelle")
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity update( @PathVariable UUID id, @RequestBody UpdateClassroomsRequest updateClassroomsRequest) {
        return new ResponseEntity(classroomsService.updateClassroom(id, updateClassroomsRequest), HttpStatus.OK);
    }

    @Operation(summary = "Sınıfı ID ile sil")
    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable UUID id) {
        classroomsService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}

