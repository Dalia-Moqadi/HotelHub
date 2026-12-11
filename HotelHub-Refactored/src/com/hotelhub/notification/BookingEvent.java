package com.hotelhub.notification;

/** Simple demo transports. Replace with real email/SMS infrastructure at the composition root. */
public final class ConsoleNotificationSenders {
    private ConsoleNotificationSenders() {}
    public static EmailSender email() {
        return (email, subject, message) -> System.out.println("[EMAIL to " + email + "] " + subject + ": " + message);
    }
    public static SmsSender sms() {
        return (phone, message) -> System.out.println("[SMS to " + phone + "] " + message);
    }
}
