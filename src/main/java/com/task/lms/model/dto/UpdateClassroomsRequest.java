package com.task.lms.model.dto;

import jakarta.persistence.Column;
import lombok.Data;

import java.util.UUID;

@Data
public class UpdateClassroomsRequest {
    @Column(length = 100)
    private String name;

    private UUID organizationId;
}
