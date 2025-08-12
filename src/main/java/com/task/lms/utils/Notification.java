package com.task.lms.utils;


import com.task.lms.utils.enums.NotificationMessage;
import com.task.lms.utils.enums.NotificationType;

public class Notification {

    private NotificationType type;
    private String message;

    public Notification(NotificationMessage notificationMessage) {
        this.type = notificationMessage.getType();
        this.message = notificationMessage.getMessage();
    }


    public NotificationType getType() {
        return type;
    }

    public void setType(NotificationType type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
