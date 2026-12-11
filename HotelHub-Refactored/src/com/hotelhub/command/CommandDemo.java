package com.hotelhub.command;

import com.hotelhub.booking.BookingService;
import com.hotelhub.booking.HotelBookingService;

public class CommandDemo {

    public static void main(String[] args) {

        BookingService service = new HotelBookingService();

        CommandHistory history = new CommandHistory();

        Command booking = new CreateBookingCommand(
                service,
                "Dalia",
                "dalia@gmail.com",
                "SINGLE",
                3
        );

        // Execute booking
        history.executeCommand(booking);

        // Undo booking
        history.undoLastCommand();
    }
}
