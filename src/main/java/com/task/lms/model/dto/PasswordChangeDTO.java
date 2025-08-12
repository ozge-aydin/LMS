package com.task.lms.model.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class PasswordChangeDTO {
    @NotNull
    private String email;
    @NotNull
    private String currentPassword;
    @NotNull
    private String newPassword;

    public PasswordChangeDTO() {
    }

    public PasswordChangeDTO(String currentPassword, String newPassword) {
        this.currentPassword = currentPassword;
        this.newPassword = newPassword;
    }
}
