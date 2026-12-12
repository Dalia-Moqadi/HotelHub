package com.hotelhub.notification;

import java.util.Objects;

public final class SMSObserver implements BookingObserver {
    private final SmsSender sender;
    public SMSObserver(SmsSender sender) { this.sender = Objects.requireNonNull(sender); }
    @Override public void onBookingEvent(BookingEvent event) {
        event.optionalPhone().ifPresent(phone -> sender.send(phone,
                "HotelHub: booking " + event.bookingId() + " is now " + event.eventType()));
    }
}
