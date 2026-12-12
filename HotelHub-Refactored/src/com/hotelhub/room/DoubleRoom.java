package com.hotelhub.room;

import java.math.BigDecimal;

public final class DoubleRoom extends Room {
    private static final BigDecimal ROOM_RATE = new BigDecimal("80.00");
    private static final BigDecimal BREAKFAST_FOR_TWO = new BigDecimal("10.00");
    public DoubleRoom(String number, RoomStatus status) { super(number, status); }
    @Override public String getType() { return "DOUBLE"; }
    @Override public BigDecimal chargeForStay(int nights) {
        if (nights <= 0) throw new IllegalArgumentException("Nights must be positive");
        return ROOM_RATE.add(BREAKFAST_FOR_TWO).multiply(BigDecimal.valueOf(nights));
    }
}
