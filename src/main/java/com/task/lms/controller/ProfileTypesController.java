package com.task.lms.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.task.lms.model.dto.CreateBrandsRequest;
import com.task.lms.model.entity.Brands;
import com.task.lms.model.entity.ProfileTypes;
import com.task.lms.service.impl.ProfileTypeService;
import com.task.lms.utils.GeneralUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/profile")
@Tag(name = "ProfileTypes", description = "Profil işlemleri")
public class ProfileTypesController {
    private final ProfileTypeService profileTypeService;

    public ProfileTypesController(ProfileTypeService profileTypeService) {
        this.profileTypeService = profileTypeService;
    }

    @Operation(summary = "Tüm Profilleri getir", description = "Sistemdeki tüm Profilleri döner.")
    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity findAll() throws JsonProcessingException {
        return new ResponseEntity(GeneralUtils.convertToJSON(profileTypeService.findAll()), HttpStatus.OK);
    }

    @Operation(summary = "Profili ID ile getir")
    @GetMapping("/{id}")
    ResponseEntity<Brands> findById(@PathVariable Integer id) {
        return new ResponseEntity(profileTypeService.findById(id), HttpStatus.OK);
    }

    @Operation(summary = "Profili kaydet")
    @RequestMapping(method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity save(@RequestBody ProfileTypes profileTypes) {
        return new ResponseEntity(profileTypeService.save(profileTypes), HttpStatus.OK);
    }

    @Operation(summary = "Profili ID ile sil")
    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable Integer id) {
        profileTypeService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
