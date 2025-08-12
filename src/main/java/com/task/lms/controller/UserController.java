package com.task.lms.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.task.lms.model.dto.CreateUsersRequest;
import com.task.lms.model.dto.UpdateUsersRequest;
import com.task.lms.model.entity.Users;
import com.task.lms.service.impl.UserService;
import com.task.lms.utils.GeneralUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "Users", description = "Kullanıcı işlemleri")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "Tüm kullanıcıları getir", description = "Sistemdeki tüm kullanıcıları döner.")
    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity findAll() throws JsonProcessingException {
        return new ResponseEntity(GeneralUtils.convertToJSON(userService.findAll()), HttpStatus.OK);
    }

    @Operation(summary = "Kullanıcıyı ID ile getir")
    @GetMapping("/{id}")
    ResponseEntity<Users> findById(@PathVariable UUID id) {
        return new ResponseEntity(userService.findById(id), HttpStatus.OK);
    }

    @Operation(summary = "Kullanıcıyı kaydet")
    @RequestMapping(method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity save(@RequestBody CreateUsersRequest createUsersRequest) {
        return new ResponseEntity(userService.createUser(createUsersRequest), HttpStatus.OK);
    }

    @Operation(summary = "Kullanıcıyı güncelle")
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity update( @PathVariable UUID id, @RequestBody UpdateUsersRequest updateUsersRequest) {
        return new ResponseEntity(userService.updateUser(id, updateUsersRequest), HttpStatus.OK);
    }

    @Operation(summary = "Kullanıcıyı ID ile sil")
    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable UUID id) {
        userService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
