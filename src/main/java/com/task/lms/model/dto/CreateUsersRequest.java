package com.task.lms.model.dto;


import jakarta.persistence.Column;
import lombok.Data;
import java.util.UUID;

@Data
public class CreateUsersRequest {

    @Column(length = 50)
    private String firstName;

    @Column(length = 50)
    private String lastName;

    @Column(length = 254, unique = true)
    private String email;

    @Column(length = 64)
    private String password;

    private Integer profileId;

    private UUID organizationId;

    private UUID classroomId;
}
