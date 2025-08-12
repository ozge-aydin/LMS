package com.task.lms.model.dto;


import lombok.Data;

import java.util.UUID;

@Data
public class CreateTeacherClassroomRequest {
    private UUID teacherId;
    private UUID classroomId;
}
