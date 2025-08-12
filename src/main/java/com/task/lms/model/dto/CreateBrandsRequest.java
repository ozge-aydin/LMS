package com.task.lms.model.dto;


import jakarta.persistence.Column;
import lombok.Data;

@Data
public class CreateBrandsRequest {

    @Column(length = 100)
    private String name;
}
