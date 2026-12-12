package com.hotelhub.notification;

import java.util.Objects;
import java.util.function.Consumer;

public final class HousekeepingObserver implements BookingObserver {
    private final Consumer<String> checkoutTaskCreator;
    public HousekeepingObserver(Consumer<String> checkoutTaskCreator) {
        this.checkoutTaskCreator = Objects.requireNonNull(checkoutTaskCreator);
    }
    @Override public void onBookingEvent(BookingEvent event) {
        if ("CHECKED_OUT".equals(event.eventType())) checkoutTaskCreator.accept(event.bookingId());
    }
}
