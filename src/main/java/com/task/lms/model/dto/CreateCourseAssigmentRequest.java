package com.task.lms.model.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class CreateCourseAssigmentRequest {
    private UUID courseId;
    private UUID classroomId;
}
