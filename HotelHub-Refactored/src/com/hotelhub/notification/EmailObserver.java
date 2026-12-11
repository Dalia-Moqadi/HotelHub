package com.hotelhub.notification;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class BookingEventPublisher {
    private final CopyOnWriteArrayList<BookingObserver> observers = new CopyOnWriteArrayList<>();
    public void subscribe(BookingObserver observer) { observers.addIfAbsent(observer); }
    public void unsubscribe(BookingObserver observer) { observers.remove(observer); }
    public void publish(BookingEvent event) {
        for (BookingObserver observer : List.copyOf(observers)) observer.onBookingEvent(event);
    }
    public List<BookingObserver> getObservers() { return List.copyOf(observers); }
}
