package com.task.lms.common;

import com.task.lms.utils.Notification;

public class GeneralException extends RuntimeException {
    public GeneralException(Notification notification) {
        super(notification.getMessage());
    }
}
