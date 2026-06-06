package com.example.demo.notification;

public class NotificationDTO {
    private String message;
    private String type; // "EXAM" or "MATERIAL"

    public NotificationDTO(String message, String type) {
        this.message = message;
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public String getType() {
        return type;
    }
}
