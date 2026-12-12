package com.hotelhub.notification;

import java.util.Objects;

public final class EmailObserver implements BookingObserver {
    private final EmailSender sender;
    public EmailObserver(EmailSender sender) { this.sender = Objects.requireNonNull(sender); }
    @Override public void onBookingEvent(BookingEvent event) {
        sender.send(event.guestEmail(), "HotelHub booking update",
                "Booking " + event.bookingId() + " changed to " + event.eventType());
    }
}
