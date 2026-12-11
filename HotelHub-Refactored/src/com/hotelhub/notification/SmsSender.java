package com.hotelhub.notification;

import java.time.Instant;
import java.util.Optional;

public record BookingEvent(String bookingId, String eventType, String guestEmail,
                           String guestPhone, Instant occurredAt) {
    public BookingEvent {
        if (bookingId == null || bookingId.isBlank()) throw new IllegalArgumentException("bookingId is required");
        if (eventType == null || eventType.isBlank()) throw new IllegalArgumentException("eventType is required");
        if (guestEmail == null || guestEmail.isBlank()) throw new IllegalArgumentException("guestEmail is required");
        if (occurredAt == null) occurredAt = Instant.now();
    }
    public Optional<String> optionalPhone() { return Optional.ofNullable(guestPhone).filter(p -> !p.isBlank()); }
}
