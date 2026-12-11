package com.hotelhub.booking;

public class HotelBookingService implements BookingService {

    private int nextBookingId = 1;

    @Override
    public int bookRoom(String guestName, String guestEmail,
                        String roomType, int nights) {

        int bookingId = nextBookingId++;

        System.out.println("Booking created successfully!");
        System.out.println("Guest: " + guestName);
        System.out.println("Email: " + guestEmail);
        System.out.println("Room: " + roomType);
        System.out.println("Nights: " + nights);
        System.out.println("Booking ID: " + bookingId);

        return bookingId;
    }

    @Override
    public void cancelBooking(int bookingId) {
        System.out.println("Booking " + bookingId + " cancelled.");
    }
}
