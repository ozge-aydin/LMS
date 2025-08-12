package com.task.lms.model.dto;

import jakarta.persistence.Column;
import lombok.Data;

import java.util.UUID;

@Data
public class UpdateOrganizationsRequest {

    @Column(length = 300)
    private String name;

    private UUID brandId;
}
