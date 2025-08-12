package com.task.lms.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.task.lms.service.impl.AuditEventService;
import com.task.lms.utils.GeneralUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/audit")
@Tag(name = "Audit Event", description = "Log işlemleri")
public class AuditEventController {

    private final AuditEventService auditEventService;

    public AuditEventController(AuditEventService auditEventService) {
        this.auditEventService = auditEventService;
    }

    @Operation(summary = "Tüm logları getir", description = "Sistemdeki tüm logları döner.")
    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity findAll() throws JsonProcessingException {
        return new ResponseEntity(GeneralUtils.convertToJSON(auditEventService.findAll()), HttpStatus.OK);
    }
}
