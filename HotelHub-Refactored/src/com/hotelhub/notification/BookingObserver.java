package com.hotelhub.notification;

@FunctionalInterface
public interface SmsSender {
    void send(String phone, String message);
}
