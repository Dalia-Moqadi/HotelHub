package com.hotelhub.room;

import java.math.BigDecimal;

public final class SingleRoom extends Room {
    private static final BigDecimal NIGHTLY_RATE = new BigDecimal("50.00");
    public SingleRoom(String number, RoomStatus status) { super(number, status); }
    @Override public String getType() { return "SINGLE"; }
    @Override public BigDecimal chargeForStay(int nights) {
        requirePositiveNights(nights);
        return NIGHTLY_RATE.multiply(BigDecimal.valueOf(nights));
    }
    private static void requirePositiveNights(int nights) {
        if (nights <= 0) throw new IllegalArgumentException("Nights must be positive");
    }
}
