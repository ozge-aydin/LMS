package com.task.lms.model.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class EmailAndPasswordDTO {

    @NotNull
    private String email;
    @NotNull
    private String password;

}
