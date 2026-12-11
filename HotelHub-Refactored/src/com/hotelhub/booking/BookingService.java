

package com.hotelhub.booking;

public interface BookingService {

    int bookRoom(
        String guestName,
        String guestEmail,
        String roomType,
        int nights
    );

    void cancelBooking(int bookingId);
}
