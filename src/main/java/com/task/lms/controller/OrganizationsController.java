package com.task.lms.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.task.lms.model.dto.CreateOrganizationsRequest;
import com.task.lms.model.dto.UpdateOrganizationsRequest;
import com.task.lms.model.entity.Organizations;
import com.task.lms.service.impl.OrganizationsService;
import com.task.lms.utils.GeneralUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/organizations")
@Tag(name = "Organizations", description = "Organizasyon işlemleri")
public class OrganizationsController {

    private final OrganizationsService organizationsService;

    public OrganizationsController(OrganizationsService organizationsService) {
        this.organizationsService = organizationsService;
    }

    @Operation(summary = "Tüm Organizasyonları getir", description = "Sistemdeki tüm organizasyonları döner.")
    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity findAll() throws JsonProcessingException {
        return new ResponseEntity(GeneralUtils.convertToJSON(organizationsService.findAll()), HttpStatus.OK);
    }

    @Operation(summary = "Organizasyonu ID ile getir")
    @GetMapping("/{id}")
    ResponseEntity<Organizations> findById(@PathVariable UUID id) {
        return new ResponseEntity(organizationsService.findById(id), HttpStatus.OK);
    }

    @Operation(summary = "Organizasyonu kaydet")
    @RequestMapping(method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity save(@RequestBody CreateOrganizationsRequest createOrganizationsRequest) {
        return new ResponseEntity(organizationsService.createOrganization(createOrganizationsRequest), HttpStatus.OK);
    }

    @Operation(summary = "Organizasyonu güncelle")
    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity update( @PathVariable UUID id, @RequestBody UpdateOrganizationsRequest updateOrganizationsRequest) {
        return new ResponseEntity(organizationsService.updateOrganization(id, updateOrganizationsRequest), HttpStatus.OK);
    }

    @Operation(summary = "Organizasyonu ID ile sil")
    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable UUID id) {
        organizationsService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
