package com.task.lms.model.dto;


import jakarta.persistence.Column;
import lombok.Data;

@Data
public class UpdateBrandsRequest {

    @Column(length = 100)
    private String name;
}
