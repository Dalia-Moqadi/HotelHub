package com.hotelhub.notification;

@FunctionalInterface
public interface EmailSender {
    void send(String email, String subject, String message);
}
