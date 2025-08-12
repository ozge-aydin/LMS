package com.task.lms.utils.enums;

import lombok.Getter;


public enum NotificationType {
    SUCCESS("SUCCESS"),
    INFO("INFO"),
    WARNING("WARNING"),
    ERROR("ERROR");

    @Getter
    private String type;

    private NotificationType(String type) {
        this.type = type;
    }
}
