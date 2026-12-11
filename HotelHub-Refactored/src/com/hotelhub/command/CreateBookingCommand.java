package com.hotelhub.command;

import com.hotelhub.booking.BookingService;

public class CreateBookingCommand implements Command {

    private BookingService bookingService;
    private String guestName;
    private String guestEmail;
    private String roomType;
    private int nights;
    private int bookingId = -1;

    public CreateBookingCommand(
            BookingService bookingService,
            String guestName,
            String guestEmail,
            String roomType,
            int nights) {

        this.bookingService = bookingService;
        this.guestName = guestName;
        this.guestEmail = guestEmail;
        this.roomType = roomType;
        this.nights = nights;
    }

    @Override
    public void execute() {
        bookingId = bookingService.bookRoom(
                guestName, guestEmail, roomType, nights);
    }

    @Override
    public void undo() {
        if (bookingId != -1) {
            bookingService.cancelBooking(bookingId);
            bookingId = -1;
        }
    }
}

