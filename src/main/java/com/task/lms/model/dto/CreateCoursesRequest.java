package com.task.lms.model.dto;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class CreateCoursesRequest {
    @Column(length = 100)
    private String name;

    @Column(name="image_url")
    private String imageURL;
}
