package com.task.lms.utils.enums;

import lombok.Getter;

public enum EventType {
    CREATE("CREATE",null),
    UPDATE("UPDATE",null),
    DELETE("DELETE",null),
    PASSWORD_CHANGED("PASSWORD_CHANGED",null),
    AUTHENTICATION_SUCCESS("AUTHENTICATION_SUCCESS",null),
    AUTHENTICATION_FAILURE("AUTHENTICATION_FAILURE",null);


    @Getter
    private String name;
    @Getter
    private String description;

    EventType(String name, String description) {
        this.name = name;
        this.description = description;
    }

}
